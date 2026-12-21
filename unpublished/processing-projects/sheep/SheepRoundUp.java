import processing.core.*; 
import processing.xml.*; 

import java.applet.*; 
import java.awt.*; 
import java.awt.image.*; 
import java.awt.event.*; 
import java.io.*; 
import java.net.*; 
import java.text.*; 
import java.util.*; 
import java.util.zip.*; 
import java.util.regex.*; 

public class SheepRoundUp extends PApplet {


//import ddf.minim.*;

/***************************************************************************
 * GLOBAL VARIABLES
 ***************************************************************************/

//Minim minim;
//AudioPlayer player;

// Window and drawing rate setup
int windowW = 700;
int windowH = 590;
int backgroundColor = color(184, 219, 124);
int frameRate = 30;

PImage imgTitle;

// Fonts
PFont fontBig, fontSmall;

// Images for showing stats
PImage imgSheep, imgDeadSheep;

// Boundaries for sheep wandering
int wallWidth = 20;
int wallLengthBottom = 300;//160;
int spaceBelowSheep = 150;
int sheepBoundaryX1 = wallWidth;
int sheepBoundaryY1 = wallWidth;
int sheepBoundaryX2 = windowW - wallWidth;
int sheepBoundaryY2 = windowH - spaceBelowSheep - wallWidth;

// List of all sheep on the screen
int numSheep = 10;
ArrayList listOfSheep;
ArrayList listOfInactiveSheep;
int numDeadSheep = 0;
int numSavedSheep = 0;

// The herding dog
Dog dog;

// The wolf, if there is one.
Wolf wolf = null;
static final int TIME_BEFORE_WOLF_ARRIVES = 1000;
int timeWithoutWolf;

// Game mode info
boolean choosingSheep;
boolean firstStart;
boolean onTitleScreen;


/***************************************************************************
 * Setup
 ***************************************************************************/
public void setup()
{
  //minim = new Minim(this);
  //player = minim.loadFile("BarkSingle.wav", 2048);
  
  // Window and drawing rate
  size(windowW, windowH);
  frameRate(frameRate);

  // Fonts
  fontBig = loadFont("BrowalliaUPC-Bold-48.vlw");
  fontSmall = loadFont("BrowalliaUPC-Bold-24.vlw");

  // Images for stats
  imgSheep = loadImage("RoundUp-Sheep.png");
  imgDeadSheep = loadImage("RoundUp-SheepDead.png");

  imgTitle = loadImage("RoundUp-Title.png");

  firstStart = true;
  onTitleScreen = true;

  setupGame();
}

/***************************************************************************
 * Game setup
 ***************************************************************************/
public void setupGame()
{
  listOfSheep = new ArrayList();
  listOfInactiveSheep = new ArrayList();

  dog = new Dog("RoundUp-Dog.png", "RoundUp-DogBark.png", 0.7f, width/2, height-(spaceBelowSheep/2), listOfSheep, numSheep);
  dog.setMaxSpeed(5);

  for (int i=0; i < numSheep; i++)
  {
    Sheep sheep = new Sheep("RoundUp-Sheep.png", "RoundUp-SheepDead.png", 0.4f, (int)random(windowW), (int)random(windowH), listOfSheep, dog);
    sheep.setMaxSpeed(3);
    sheep.setDirection((int)random(0,360));
    listOfSheep.add(sheep);
  }

  numDeadSheep = numSavedSheep = 0;

  timeWithoutWolf = 0;
  wolf = null;

  choosingSheep = false;
  onTitleScreen = true;
}


/***************************************************************************
 * Draw
 ***************************************************************************/
public void draw()
{
  if (firstStart || onTitleScreen)
  {
    drawTitle();
    return;
  }

  // Game world
  background(backgroundColor);
  drawSheepBoundaries();


  // Keyboard shortcuts

  int instructionSize = 24;
  textFont(fontSmall);
  fill(131, 77, 37);
  textAlign(LEFT, TOP);

 

  if (dog.isCircling() && dog.timeLeftForCircling() >= 0)
  {
    text("B : Bark",   30, height - spaceBelowSheep + 50 + 0*instructionSize);
    text("C : Cancel", 30, height - spaceBelowSheep + 50 + 1*instructionSize);
  }
  else if (!dog.isWaiting())
  {
    text("C : Cancel", 30, height - spaceBelowSheep + 50);
  }
  else if (dog.isWaiting())
  {
    text("H : Herd all sheep", 30, height - spaceBelowSheep + 50 +  0*instructionSize);
    text("G : Grab one sheep",  30, height - spaceBelowSheep + 50 + 1*instructionSize);
  }
  

  // Stats

  imageMode(CORNER);
  image(imgSheep,     550, height - spaceBelowSheep + 40,      25, 25);
  image(imgDeadSheep, 550, height - spaceBelowSheep + 40 + 35, 25, 25);

  text("x " + numSavedSheep, 550 + 35, height - spaceBelowSheep + 50);
  text("x " + numDeadSheep, 550 + 35, height - spaceBelowSheep + 50 + 35);


  // Time left circling
  int tCircling = dog.timeLeftForCircling();
  if (tCircling >= 0)
  {
    fill(240,250,100);
    textAlign(LEFT, TOP);
    textFont(fontBig);
    text(tCircling, wallWidth + 10, wallWidth + 10);
    fill(255);
  }

  // Sheep
  for (int s=0; s < listOfSheep.size(); s++)
  {
    Sheep sheep = (Sheep)listOfSheep.get(s);
    sheep.move();

    if (choosingSheep)
    {
      sheep.draw((char)('0'+s));
    }
    else
    {
      sheep.draw();
    }
  }

  // Dog
  dog.move();
  dog.draw();

  // Wolf
  if (wolf != null)
  {
    wolf.move();
    wolf.draw();
  }


  doGameMaintenance();
}


/***************************************************************************
 * Draw game title
 ***************************************************************************/
public void drawTitle()
{
  background(backgroundColor);
  drawSheepBoundaries();
  imageMode(CENTER);
  image(imgTitle, width/2, (height - spaceBelowSheep)/2);

  textFont(fontBig);
  fill(131, 77, 37);
  textAlign(CENTER);

  if (firstStart)
    text("Press any key to begin", width/2, height - (spaceBelowSheep/2));
  else
  {
    text("You saved " + numSavedSheep + " sheep and let " + numDeadSheep + " die.", width/2, height - (spaceBelowSheep/2) - 25);
    text ("Press any key to play again.", width/2, height - (spaceBelowSheep/2) + 25);
  }

}


/***************************************************************************
 * Draw sheep boundaries
 ***************************************************************************/
public void drawSheepBoundaries()
{  
  fill(140);
  noStroke();

  rectMode(CORNER);
  rect(0, 0, wallWidth, height - spaceBelowSheep);
  rect(0, 0, width, wallWidth);
  rect(width-wallWidth, 0, wallWidth, height - spaceBelowSheep);

  rect(0, height - spaceBelowSheep - wallWidth, wallLengthBottom, wallWidth);
  rect(width - wallWidth - wallLengthBottom, height - spaceBelowSheep - wallWidth, wallLengthBottom, wallWidth);
}


/***************************************************************************
 * Take care of managing the game - is it over, etc
 ***************************************************************************/
public void doGameMaintenance()
{
  if (wolf == null)
  {
    timeWithoutWolf++;
    if (timeWithoutWolf > TIME_BEFORE_WOLF_ARRIVES)
    {
      int x = 0, y = 0;
      wolf = new Wolf("RoundUp-Wolf.png", 0.7f, x, y, listOfSheep, dog);

      boolean badSpot = false;      
      do
      {
        badSpot = false;
        
        x = (int)random(sheepBoundaryX1, sheepBoundaryX2 - wolf.getW());
        y = (int)random(sheepBoundaryY1, sheepBoundaryY2 - wolf.getH());
       
        wolf.setLocation(x,y);    

        for (int s=0; s < listOfSheep.size(); s++)
        {
          if (wolf.collides((Sheep)listOfSheep.get(s)))
          {
            badSpot = true;
            break;
          }
        }

      } 
      while (badSpot);
  
      wolf.setSpeed(7);
    }
  }

  // Remove dead sheep or sheep that are done the game
  if (!choosingSheep)
  {
    Iterator sheepIter = listOfSheep.iterator();
    while (sheepIter.hasNext())
    {
      Sheep sheep = (Sheep)sheepIter.next();

      // Dead sheep
      if (sheep.isDead() && !listOfInactiveSheep.contains(sheep))
      {
        //sheepIter.remove();
        listOfInactiveSheep.add(sheep);
        dog.oneLessActiveSheep();
        numDeadSheep++;
      }

      // Sheep that are done
      if (sheep.isDone() && !listOfInactiveSheep.contains(sheep))
      {
        //sheepIter.remove();
        listOfInactiveSheep.add(sheep);
        dog.oneLessActiveSheep();
        numSavedSheep++;
      }
    }
  }

  // Check if the game is over
  if (numSavedSheep + numDeadSheep == numSheep)
  {
    onTitleScreen = true;
  }
}


/***************************************************************************
 * Key released to control the dog
 ***************************************************************************/
public void keyReleased()
{

  if (onTitleScreen)
  {
    setupGame();
    onTitleScreen = false;
    firstStart = false;
  }
  else
  {

    // Sheep choosing mode
    if (choosingSheep)
    {
      if (key >= '0' && key <= '9')
      {
        int sheepNum = key - '0';
        choosingSheep = false;
        dog.goGetSheep((Sheep)listOfSheep.get(sheepNum));
      }
      choosingSheep = false;
    }

    // Regular mode
    {
      if (key == 'b' || key == 'B')
      {
//        if (dog.isCircling() && dog.timeLeftForCircling() >= 0)
//        {
//          player.rewind();
//          player.play();
//        }
        dog.barkButtonPressed();
      }

      if (key == 'c' || key == 'C')
      {
        dog.callDogBack();
      }

      if (key == 'g' || key == 'G')
      {
        if (dog.isWaiting())
          choosingSheep = true;
      }

      if (key == 'h' || key == 'H')
      {
        dog.startHerding();
      }
    }
  }
}

/***************************************************************************
* Dog: The dude that can herd the sheep. You give commands to him.
***************************************************************************/

/***************************************************************************
* Dog: That bad guy that chases after and eats sheep.
***************************************************************************/
class Dog
{
  /***************************************************************************
  * Variables
  ***************************************************************************/
  
  // List of states
  private static final int STATE_WAITING          = 0;
  private static final int STATE_START_HERDING    = 1;
  private static final int STATE_CIRCLING         = 2;
  private static final int STATE_BARK_CIRCLING    = 3;
  private static final int STATE_BACK_TO_WAITING  = 4;
  private static final int STATE_GO_GET_SHEEP     = 5;
  private static final int STATE_BRING_BACK_SHEEP = 6;
  
  // Info about icon
  private PImage m_img, m_barkImg;
  private float m_scale;
  
  // Location and movement
  private int m_x, m_y, m_direction;
  private int m_rotation;
  private float m_speed, m_maxSpeed;
  
  // List of all the sheep
  private ArrayList m_sheepList;
  int m_numActiveSheep;
  
  // Herding variables
  private int m_numSheepReadyToCircle;
  private int m_circleStart_x, m_circleStart_y;
  private int m_circleStart_radius;
  
  // Circling variables
  private int m_circlingPos;
  private int m_timeSpentBarking;
  private float m_dogSpace;
  private int m_timeSpentCircling;

  private static final int TIME_ALLOWED_CIRCLING = 240;
  private static final int MAX_TIME_SPENT_BARKING = 10;
  
  private Wolf m_wolf;
  
  // Bringing back individual sheep
  private Sheep m_bringBackSheep;
  
  // Current state
  private int m_currentState;
  
  
  /***************************************************************************
  * Constructor
  ***************************************************************************/
  public Dog(String imgLoc, String imgBarkLoc, float scale, int x, int y, ArrayList sheepList, int numSheep)
  {
    // Load and save the image
    m_img = loadImage(imgLoc);
    m_barkImg = loadImage(imgBarkLoc);
    m_scale = scale;
    
    // Starting position
    m_x = x;
    m_y = y;
    m_direction = 0;
    m_rotation = 0;
    m_speed = 0;
    
    // List of all the sheep
    m_sheepList = sheepList;
    m_numActiveSheep = numSheep;
    
    m_numSheepReadyToCircle = 0;
    m_circleStart_x = m_circleStart_y = m_circleStart_radius = -1;
    
    m_circlingPos = -1;
    m_timeSpentBarking = -1;
    m_timeSpentCircling = -1;
    
    m_wolf = null;
    
    m_dogSpace = m_img.height*m_scale/ 1; //1.5;
    
    m_bringBackSheep = null;
    
    // state
    m_currentState = STATE_WAITING;
  }
  
  
  /***************************************************************************
  * Getters/setters
  ***************************************************************************/
  
  public void setMaxSpeed(float s) { m_maxSpeed = s; }
  public void setDirection(int d) { m_direction = d; }
  
  public int getX() { return m_x; }
  public int getY() { return m_y; }
  
  public boolean isWaiting() { return m_currentState == STATE_WAITING; }
  public boolean isCircling() { return m_currentState == STATE_CIRCLING || m_currentState == STATE_BARK_CIRCLING; }
  
  public void oneLessActiveSheep() { m_numActiveSheep--; }
  
  
  /***************************************************************************
  * Drawing function
  ***************************************************************************/
  public void draw()
  {
    // Special drawing when circling
    if (m_currentState == STATE_CIRCLING || m_currentState == STATE_BARK_CIRCLING)
    { 
      PImage img = m_currentState == STATE_CIRCLING ? m_img : m_barkImg;
        
      imageMode(CENTER);
      
      // Rotate the image according to the current position on circle
      float rotation = radians(m_circlingPos - 270);
      
      translate(m_x, m_y);
      rotate(rotation);
      image(img, 0, 0, (m_img.width*m_scale), (m_img.height*m_scale));
      rotate(-rotation);
      translate(-m_x, -m_y);
    }
    else
    {
      imageMode(CORNER);
      image(m_img, m_x, m_y, (m_img.width*m_scale), (m_img.height*m_scale));
    }
    
    //TEMP
    if (false)
    {
      noFill();
      stroke(255,0,0);
      ellipse(m_circleStart_x, m_circleStart_y, 2*m_circleStart_radius, 2*m_circleStart_radius);
    }
  }
  
  
  /***************************************************************************
  * Moving function
  ***************************************************************************/
  public void move()
  {
    //println("Current state: " + m_currentState);
    
    if (m_currentState == STATE_WAITING)
    {
      m_x = windowW/2 - (int)(m_img.width * m_scale/2);
      m_y = windowH - (spaceBelowSheep/2);
    }
    else if (m_currentState == STATE_BACK_TO_WAITING)
    {
      moveBackToWaiting();
    }
    else if (m_currentState == STATE_START_HERDING)
    {
      moveToHerdingStart();
    }
    else if (m_currentState == STATE_CIRCLING)
    {
      moveCircling();
    }
    else if (m_currentState == STATE_BARK_CIRCLING)
    {
      moveBarking();
    }
    else if (m_currentState == STATE_GO_GET_SHEEP)
    {
      moveToBringBackSheep();
    }
    else if (m_currentState == STATE_BRING_BACK_SHEEP)
    {
      moveBringBackSheep();
    }
  }
  
  
  /***************************************************************************
  * Head back to waiting position
  ***************************************************************************/
  private void moveBackToWaiting()
  {
    int finalX = windowW/2 - (int)(m_img.width * m_scale/2);
    int finalY = windowH - (spaceBelowSheep/2);
    
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
    
    int direction = (int)(degrees(atan2(finalY - m_y, finalX - m_x)));
   
    // If within a certain distance of the final destination, just go
    // straight for it
    float distance = dist(finalX, finalY, m_x, m_y);
    if ((direction - m_direction > 45) || distance <= 5)
    {
      m_x = finalX;
      m_y = finalY;
      
      startWaiting();
      
      return;
    }
    
    // Make the x/y changes needed
    
    m_x += (int)changeInX;
    m_y += (int)changeInY;
    
    m_direction = direction;
  }
  
  
  /***************************************************************************
  * Head toward to the top of the herding circle
  ***************************************************************************/
  private void moveToHerdingStart()
  {
    int finalX = m_circleStart_x - (int)(m_img.width/2 * m_scale);
    int finalY = m_circleStart_y-m_circleStart_radius - (int)(m_img.height/2 * m_scale);
    
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
    
    float direction = (int)(degrees(atan2(finalY - m_y, finalX - m_x)));
   
    // If within a certain distance of the final destination, just go
    // straight for it
    float distance = dist(finalX, finalY, m_x, m_y);
    if ((direction - m_direction > 45) || distance <= 5)
    {
      m_x = finalX + (int)(m_img.width/2*m_scale);
      m_y = finalY + (int)(m_img.height/2*m_scale);
      startCircling();
      return;
    }
    

    // Make the x/y changes needed
    
    m_x += (int)changeInX;
    m_y += (int)changeInY;
  }
  
  /***************************************************************************
  * Run around the circle
  ***************************************************************************/
  private void moveCircling()
  {
    if (m_numSheepReadyToCircle >=  m_numActiveSheep)
      m_timeSpentCircling++;
    
    if (m_timeSpentCircling > TIME_ALLOWED_CIRCLING)
    {
      callDogBack();
      return;
    }
       
    // Go around the circle some more
    m_circlingPos = (int)(m_circlingPos - m_speed/2) % 360;
    
    // Figure out the x/y coordinates and the orientation at this position
    
    m_x = (int)(cos(radians(m_circlingPos)) * m_circleStart_radius + m_circleStart_x);
    m_y = (int)(sin(radians(m_circlingPos)) * m_circleStart_radius + m_circleStart_y);
    
    
    // Randomly adjust the speed every once in a while
    if (random(1.0f) < 0.05f)
    {
      m_speed = random(m_maxSpeed-0.5f, m_maxSpeed);
    }
  }
  
  /***************************************************************************
  * Push the circle in bark  mode
  ***************************************************************************/
  private void moveBarking()
  {
    
    if (m_numSheepReadyToCircle >=  m_numActiveSheep)
      m_timeSpentCircling++;
    
    if (m_timeSpentCircling > TIME_ALLOWED_CIRCLING)
    {
      callDogBack();
      return;
    }
    
    m_timeSpentBarking++;
    if (m_timeSpentBarking >= MAX_TIME_SPENT_BARKING)
    {
      stopBarking(); return;
    }
    
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
    
    // Check if the move would put the circle past one of the boundaries
    
    float x1 = m_circleStart_x + changeInX - (m_circleStart_radius-m_dogSpace);
    float x2 = m_circleStart_x + changeInX + (m_circleStart_radius-m_dogSpace);
    float y1 = m_circleStart_y + changeInY - (m_circleStart_radius-m_dogSpace);
    float y2 = m_circleStart_y + changeInY + (m_circleStart_radius-m_dogSpace);
    
    if (x1 >= sheepBoundaryX1 && x2 <= sheepBoundaryX2 &&
        y1 >= sheepBoundaryY1 && y2 <= sheepBoundaryY2)
    {
      m_x += changeInX;
      m_y += changeInY;
      
      m_circleStart_x += changeInX;
      m_circleStart_y += changeInY;
    }
    else
    {
      stopBarking();
      return;
    }
  }
  
  
  /***************************************************************************
  * Head toward the sheep that we need to retrieve
  ***************************************************************************/
  private void moveToBringBackSheep()
  {
    if (m_bringBackSheep.isDeadOrDying())
    {
      callDogBack();
      return;
    }
    
    int finalX = m_bringBackSheep.getX();
    int finalY = m_bringBackSheep.getY();
    
    m_direction = (int)(degrees(atan2(finalY - m_y, finalX - m_x)));
    
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
   
    // If within a certain distance of the final destination, just go
    // straight for it
    float distance = dist(finalX, finalY, m_x, m_y);
    if (distance <= 5)
    {
      m_x = finalX;
      m_y = finalY;
      doneGettingSheep();
      return;
    }
    

    // Make the x/y changes needed
    
    m_x += (int)changeInX;
    m_y += (int)changeInY;
  }
  
  
  /***************************************************************************
  * Head toward the sheep that we need to retrieve
  ***************************************************************************/
  private void moveBringBackSheep()
  {
    int w = (int)(m_img.width * m_scale);
    int h = (int)(m_img.height * m_scale);
    
    int finalX = width/2 - m_bringBackSheep.getSize()/2;
    int finalY = height - spaceBelowSheep - wallWidth;
    
    m_direction = (int)(degrees(atan2(finalY - m_y, finalX - m_x)));
    
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
   
    // If within a certain distance of the final destination, just go
    // straight for it
    float distance = dist(finalX, finalY, m_x, m_y);
    if (distance <= m_speed)
    {
      m_x = finalX;
      m_y = finalY;
      doneBringingBackSheep();
      return;
    }
    
   
    // Check that we don't walk over the walls with the sheep
    if (abs(m_y + changeInY + m_bringBackSheep.getSize() - (height - spaceBelowSheep - wallWidth)) < 5)
    {
      if (m_x < wallLengthBottom || m_x + m_bringBackSheep.getSize() > width-wallLengthBottom)
      {
        m_direction = (m_x > width/2) ? 180 : 0;
    
        changeInX = m_speed * cos(radians(m_direction));
        changeInY = m_speed * sin(radians(m_direction));
      }
    }
    

    // Make the x/y changes needed
    m_x += (int)changeInX;
    m_y += (int)changeInY;
  }
  
  
  /***************************************************************************
  * Start waiting for commands.
  ***************************************************************************/
  public void startWaiting()
  {
    if (m_currentState != STATE_BACK_TO_WAITING)
    {
      println("Can't go straight to waiting - go through BACK_TO_WAITING first.");
      return;
    }
    
    m_currentState = STATE_WAITING;
  }
  
  
  /***************************************************************************
  * Start herding sheep.
  ***************************************************************************/
  public void startHerding()
  {
    
    if (m_currentState != STATE_WAITING)
      return;
    
    // Tell each sheep to get into start herding mode. This will get them
    // to bunch together into a circle.  They will tell the dog when they
    // are ready for circling.
    
    m_speed = m_maxSpeed * 3;
    
    m_numSheepReadyToCircle = 0;
    m_currentState = STATE_START_HERDING;
    m_timeSpentCircling = -1;
    
    // The center of the herding circle can be chosen randomly, and the radius 
    // depends on how many sheep there are
    
    int sheepSize = ((Sheep)(m_sheepList.get(0))).getSize();
    int sheepArea = sheepSize * sheepSize;
    
    m_circleStart_radius = (int)(sqrt(sheepArea * m_sheepList.size() / PI) + m_dogSpace);
    
    m_circleStart_x = (int)random(sheepBoundaryX1+m_circleStart_radius, sheepBoundaryX2-m_circleStart_radius);
    m_circleStart_y = (int)random(sheepBoundaryY1+m_circleStart_radius, sheepBoundaryY2-m_circleStart_radius);
    
    int finalX = m_circleStart_x - (int)(m_img.width/2 * m_scale);
    int finalY = m_circleStart_y-m_circleStart_radius - (int)(m_img.height/2 * m_scale);
    
    m_direction = (int)(degrees(atan2(finalY - m_y, finalX - m_x)));
    
    for (int s=0; s < m_sheepList.size(); s++)
    {
      Sheep sheep = (Sheep)m_sheepList.get(s);
      if (!sheep.isDeadOrDying() && !sheep.isDoneOrGettingDone())
      {
        sheep.startHerding(m_circleStart_x, m_circleStart_y, m_circleStart_radius - (int)(m_dogSpace));
      }
    }
  }
  
  /***************************************************************************
  * A new sheep is ready to circle.
  ***************************************************************************/
  public void sheepReadyToCircle(Sheep sheep)
  {
    m_numSheepReadyToCircle++;
    
    if (m_numSheepReadyToCircle >= m_numActiveSheep)
      m_timeSpentCircling = 0;
  }
  
  
  /***************************************************************************
  * Start circling.
  ***************************************************************************/
  private void startCircling()
  {
    m_currentState = STATE_CIRCLING;
    m_circlingPos = 270;
    m_speed = m_maxSpeed;
    
    if (m_wolf != null)
    {
      m_wolf.startHerding();
    }
  }
  
  
  /***************************************************************************
  * How much time left for circling?
  ***************************************************************************/
  public int timeLeftForCircling()
  {
    if ((m_currentState == STATE_CIRCLING || m_currentState == STATE_BARK_CIRCLING)
        && m_numSheepReadyToCircle >=  m_numActiveSheep)
    {
      return (TIME_ALLOWED_CIRCLING - m_timeSpentCircling) / frameRate;
    }
    else
    {
      return -1;
    }
  }
  
  
  /***************************************************************************
  * Is the given location within the bounds of the dog's circling radius?
  ***************************************************************************/
  public boolean withinCirclingRadius(int x, int y)
  {
    return (dist(x,y, m_circleStart_x, m_circleStart_y) < m_circleStart_radius + 10);
  }
  
  
  /***************************************************************************
  * Does the given line cross the circling radius?
  ***************************************************************************/
  public boolean crossingCirclingRadius(int x1, int y1, int x2, int y2)
  {
    return false;
  }
  
  
  /***************************************************************************
  * Bark button pressed
  ***************************************************************************/
  public void barkButtonPressed()
  {
    if (m_currentState == STATE_CIRCLING)
    {
      startBarking();
    }
  }
  
  /***************************************************************************
  * Start bark
  ***************************************************************************/
  private void startBarking()
  {
    if (m_currentState != STATE_CIRCLING ||
        m_numSheepReadyToCircle < m_numActiveSheep)
    {
      return;
    }
    
    m_currentState = STATE_BARK_CIRCLING;
    m_timeSpentBarking = 0;
    
    // Move the circle in the direction between the dog's current location
    // and the circle's current center
    m_direction = (int)(degrees(atan2(m_circleStart_y - m_y, m_circleStart_x - m_x)));
    
    // Tell the sheep we started barking
    for (int s=0; s < m_sheepList.size(); s++)
    {
      Sheep sheep = (Sheep)m_sheepList.get(s);
      sheep.startBark(m_direction, m_speed);
    }
  }
  
  
  /***************************************************************************
  * Stop bark
  ***************************************************************************/
  private void stopBarking()
  {
    m_currentState = STATE_CIRCLING;
    
    // Tell the sheep we stopped barking
    for (int s=0; s < m_sheepList.size(); s++)
    {
      Sheep sheep = (Sheep)m_sheepList.get(s);
      sheep.stopBark(m_circleStart_x, m_circleStart_y, m_circleStart_radius - (int)m_dogSpace);
    }
  }
  
  
  /***************************************************************************
  * Stop dog from going whatever he is doing and bring him back to waiting
  ***************************************************************************/
  public void callDogBack()
  {
    if (m_currentState == STATE_START_HERDING)
    {
      for (int s=0; s < m_sheepList.size(); s++)
      {
        Sheep sheep = (Sheep)m_sheepList.get(s);
        sheep.stopHerding();
      }

      if (m_wolf != null)
      {
        m_wolf.stopHerding();
      }
    }
    else if (m_currentState == STATE_CIRCLING)
    {
      for (int s=0; s < m_sheepList.size(); s++)
      {
        Sheep sheep = (Sheep)m_sheepList.get(s);
        sheep.stopCircling();
      }

      if (m_wolf != null)
      {
        m_wolf.stopHerding();
      }
    }
    else if (m_currentState == STATE_BARK_CIRCLING)
    {
      for (int s=0; s < m_sheepList.size(); s++)
      {
        Sheep sheep = (Sheep)m_sheepList.get(s);
        sheep.stopCircling();
      }
    }
    else if (m_currentState == STATE_BRING_BACK_SHEEP && m_bringBackSheep != null)
    {
      // This means the dog was called back in the middle of bringing back the sheep
      m_bringBackSheep.cancelBringingBack();
      m_bringBackSheep = null;
    }
    
    
    m_speed = m_maxSpeed * 2;
    
    m_timeSpentCircling = 0;
    
    int finalX = windowW/2 - (int)(m_img.width * m_scale/2);
    int finalY = windowH - (spaceBelowSheep/2);
    m_direction = (int)(degrees(atan2(finalY - m_y, finalX - m_x)));
    
    m_currentState = STATE_BACK_TO_WAITING;
  }
  
  /***************************************************************************
  * A wolf has arrived!
  ***************************************************************************/
  public void wolfArrived(Wolf theWolf)
  {
    m_wolf = theWolf;
  }
  
  /***************************************************************************
  * Wolf is gone again.
  ***************************************************************************/
  public void wolfLeft()
  {
    m_wolf = null;
  }
  
  /***************************************************************************
  * Retrieve the specified sheep
  ***************************************************************************/
  public void goGetSheep(Sheep s)
  {
    if (m_currentState != STATE_WAITING)
      return;
      
    m_currentState = STATE_GO_GET_SHEEP;
    m_speed = m_maxSpeed;
    m_bringBackSheep = s;
  }
  
  /***************************************************************************
  * Done getting the sheep - now what?
  ***************************************************************************/
  private void doneGettingSheep()
  {
    bringBackSheep();
  }
  
  /***************************************************************************
  * Bring back the sheep
  ***************************************************************************/
  private void bringBackSheep()
  {
    m_currentState = STATE_BRING_BACK_SHEEP;
    m_speed = m_maxSpeed;
    m_bringBackSheep.startBringingBack();
  }
  
  /***************************************************************************
  * Done getting the sheep - now what?
  ***************************************************************************/
  private void doneBringingBackSheep()
  {
    m_bringBackSheep.doneBringingBack();
    m_bringBackSheep = null;
    callDogBack();
  }
  
  
}// end class Dog
/***************************************************************************
* Sheep : Those cute little white guys that you have to round up.
***************************************************************************/
class Sheep
{
  /***************************************************************************
  * Variables
  ***************************************************************************/
  
  // List of states
  private static final int STATE_RANDOM_WALK   = 0;
  private static final int STATE_DIE           = 1;
  private static final int STATE_RUN_FROM_WOLF = 2;
  private static final int STATE_DEAD          = 3;
  private static final int STATE_START_HERDING = 4;
  private static final int STATE_CIRCLING      = 5;
  private static final int STATE_BARK_CIRCLING = 6;
  private static final int STATE_BRING_BACK    = 7;
  private static final int STATE_GETTING_DONE  = 8;
  private static final int STATE_DONE          = 9;
  
  // Info about icon
  private PImage m_img;
  private PImage m_deadImg;
  private float m_scale;
  
  // Location and movement
  private int m_x, m_y, m_direction;
  private float m_speed, m_maxSpeed;
  
  // List of all the sheep and other important things
  private ArrayList m_sheepList;
  private Dog m_dog;
  private Wolf m_wolf;
  
  // Current state
  private int m_currentState;
  
  // Time before dying or being saved
  private int m_timeBeforeDead;
  private int m_timeBeforeDone;
  
  // Herding and circling variables
  private int m_herdTo_x, m_herdTo_y;
  private int m_circlingX, m_circlingY, m_circlingR;
  
  private int m_timeEscapingWolf;
  private boolean m_escapingWolf;
  private static final int MAX_TIME_ESCAPING_WOLF = 25;
  
  
  /***************************************************************************
  * Constructor
  ***************************************************************************/
  public Sheep(String imgLoc, String deadImgLoc, float scale, int x, int y, ArrayList sheepList, Dog dog)
  {
    // Load and save the images
    m_img = loadImage(imgLoc);
    m_deadImg = loadImage(deadImgLoc);
    m_scale = scale;
    
    // Starting position
    m_x = x;
    m_y = y;
    m_direction = 0;
    m_speed = 0;
    
    m_sheepList = sheepList;
    m_dog = dog;
    m_wolf = null;
    
    m_currentState = STATE_RANDOM_WALK;
    m_timeBeforeDead = -1;
    m_timeBeforeDone = -1;
    
    m_herdTo_x = m_herdTo_y = -1;
    m_circlingX = m_circlingY = m_circlingR = -1;
    
    m_timeEscapingWolf = 0;
    m_escapingWolf = false;
    
    move();
    
  }
  
  
  /***************************************************************************
  * Getters/setters
  ***************************************************************************/
  
  public void setMaxSpeed(float s) { m_maxSpeed = s; }
  public void setDirection(int d) { m_direction = d; }
  
  public int getSize() { return (int)(max(m_img.width, m_img.height) * m_scale); }
  public int getX() { return m_x; }
  public int getY() { return m_y; }
  public int getHerdToX() { return m_herdTo_x; }
  public int getHerdToY() { return m_herdTo_y; }
  
  
  /***************************************************************************
  * Drawing function
  ***************************************************************************/
  public void draw()
  {
    if (m_currentState == STATE_DIE)
    {
      imageMode(CORNER);
      tint(255, max(m_timeBeforeDead,0));
      image(m_deadImg, m_x, m_y, (m_deadImg.width*m_scale), (m_deadImg.height*m_scale));
      tint(255,255);
      
      m_timeBeforeDead -= 10;
      if (m_timeBeforeDead <= 0)
      {
        m_currentState = STATE_DEAD;
      }
    }
    else if (m_currentState == STATE_GETTING_DONE)
    {
      
      imageMode(CORNER);
      tint(255, m_timeBeforeDone);
      image(m_img, m_x, m_y, (m_img.width*m_scale), (m_img.height*m_scale));
      tint(255,255);
      
      m_timeBeforeDone -= 10;
      if (m_timeBeforeDone <= 0)
      {
        m_currentState = STATE_DONE;
      }
    }
    else if (m_currentState != STATE_DONE && m_currentState != STATE_DEAD)
    {
      imageMode(CORNER);
      image(m_img, m_x, m_y, (m_img.width*m_scale), (m_img.height*m_scale));
    }
  } 
  
  
  /***************************************************************************
  * Drawing function that includes a letter on top of the sheep
  ***************************************************************************/
  public void draw(char letter)
  {
    draw();
    if (!isDeadOrDying() && !isDoneOrGettingDone())
    {
      fill(180,100,37);
      textSize(24);
      text(letter, m_x - 5, m_y - 5);
    }
  }
  
  
  /***************************************************************************
  * Check the state of the sheep and move it accordingly.
  ***************************************************************************/
  public void move()
  {
    if (m_currentState == STATE_RANDOM_WALK)
    {
      moveRandom();
    }
    else if (m_currentState == STATE_RUN_FROM_WOLF)
    {
      moveAwayFromWolf();
    }
    else if (m_currentState == STATE_START_HERDING)
    {
      moveToHerdPosition();
    }
    else if (m_currentState == STATE_CIRCLING)
    {
      moveCircling();
    }
    else if (m_currentState == STATE_BARK_CIRCLING)
    {
      moveBarking();
    }
    else if (m_currentState == STATE_BRING_BACK)
    {
      moveBringBack();
    }
    else if (m_currentState == STATE_GETTING_DONE)
    {
      moveGettingDone();
    }
  }
  
  
  /***************************************************************************
  * Move the sheep in its current direction at its speed. Check for hitting
  * boundaries, and change direction randomly.
  ***************************************************************************/
  private void moveRandom()
  {
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
    
    m_x += (int)changeInX;
    m_y += (int)changeInY;
    
    // Adjust direction for any boundary hitting
    if (!checkBoundaries())
    {
      // Otherwise, we will want to randomly decide to change direction some small random amount.
      if (random(1.0f) < 0.05f)
      {
        m_direction = (int)(m_direction + random(30,50)) % 360;
      }
    }
    
    // Randomly adjust the speed every once in a while
    if (random(1.0f) < 0.05f)
    {
      m_speed = random(0, m_maxSpeed);
    }
  }
  
  /***************************************************************************
  * Try to move away from the wolf in general
  ***************************************************************************/
  private void moveAwayFromWolf()
  {
   
    float distance = 
      m_wolf.getDistanceFromCenter(m_x + (int)(m_img.width*m_scale/2),
                                   m_y + (int)(m_img.height*m_scale/2));
                                   
    float angle = 
      m_wolf.getAngleFromCenter(m_x + (int)(m_img.width*m_scale/2),
                                m_y + (int)(m_img.height*m_scale/2));

    // Currently escaping wolf          
    if (m_escapingWolf)
    {      
      m_timeEscapingWolf++;
      
      float changeInX = m_speed * cos(radians(m_direction));
      float changeInY = m_speed * sin(radians(m_direction));
      m_x += (int)changeInX;
      m_y += (int)changeInY;
      
      if (checkBoundaries() || m_timeEscapingWolf > MAX_TIME_ESCAPING_WOLF)
      {
        m_escapingWolf = false;
        m_timeEscapingWolf = 0;
      }
    }  
    
    // Close
    if (distance < 150 && !m_escapingWolf)
    {
      m_escapingWolf = true;
      
      m_speed = m_maxSpeed;
      
      float changeInX = 0;
      float changeInY = 0;
      
      int numTries = 0;
      int maxNumTries = 50;
      
      do
      {
        numTries++;
        
        m_direction = (int)random(angle-45, angle+45) % 360;
        
        changeInX = m_speed * cos(radians(m_direction));
        changeInY = m_speed * sin(radians(m_direction));
        
      } while (checkBoundaries((int)changeInX, (int)changeInY) && numTries < maxNumTries);
      
      
      // If can't get out, probably stuck on a wall/corner
      
      if (numTries >= maxNumTries)
      { 
        // Left hand side
        if (abs(m_x - sheepBoundaryX1) < 10)
        {
          // Top corner
          if (abs(m_y - sheepBoundaryY1) < 10)
          {
            m_direction = 0;
          }
          // Bottom Corner
          else if (abs(sheepBoundaryY2 - getSize() - m_y) < 10)
          {
            m_direction = 0;
          }
          // Along wall
          else
          {
            m_direction = random(1) < 0.5f ? 90 : 270;
          }
        }
         
        // Right hand side
        else if (abs(m_x + getSize() - sheepBoundaryX1) < 10)
        {
          // Top corner
          if (abs(m_y - sheepBoundaryY1) < 10)
          {
            m_direction = 90;
          }
          // Bottom corner
          else if (abs(m_y + getSize() - sheepBoundaryY2) < 10)
          {
              m_direction = 180;
          }
          // Along wall
          else
          {
            m_direction = random(1) < 0.5f ? 90 : 270;
          }
        }
        // top/bottom walls
        else
        {
          m_direction = random(1) < 0.5f ? 0 : 180;
        }
        
        changeInX = m_speed * cos(radians(m_direction));
        changeInY = m_speed * sin(radians(m_direction));
      }
      
      m_x += (int)changeInX;
      m_y += (int)changeInY;
      
      checkBoundaries();
    }
   
    // Not close
    else
    {
      moveRandom();
    }
  }
  
  
  /***************************************************************************
  * Move the sheep towards its herding position.
  ***************************************************************************/
  private void moveToHerdPosition()
  {
    m_direction = (int)(degrees(atan2(m_herdTo_y - m_y, m_herdTo_x - m_x)));
    
   
    float distance = dist(m_herdTo_x, m_herdTo_y, m_x, m_y);
    if (distance <= m_circlingR /*- getSize()*/)
    {
      startCircling();
      return;
    }
        

    // Make the x/y changes needed
    
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
    
    m_x += (int)changeInX;
    m_y += (int)changeInY;
  }
  
  
  /***************************************************************************
  * As they are circling, the sheep should move around a bit randomly. Also,
  * the circle may move.
  ***************************************************************************/
  private void moveCircling()
  {
    float distance = dist(m_herdTo_x, m_herdTo_y, m_x, m_y);
    
    if (distance > m_circlingR/2)
    {
      // Head back
      m_direction = (int)(degrees(atan2(m_herdTo_y - m_y, m_herdTo_x - m_x)));
    }
    
    else if (random(1.0f) < 0.08f)
    {
      m_direction = (int)(m_direction + random(-10,10)) % 360;
    }
    
    // Randomly adjust the speed every once in a while
    if (random(1.0f) < 0.05f)
    {
      m_speed = random(0, m_maxSpeed);
    }
    
    // Make the x/y changes needed
    
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
    
    m_x += (int)changeInX;
    m_y += (int)changeInY;
    
    checkBoundaries();
  }
  
  
  /***************************************************************************
  * In this state, it's just a slide in the right direction.  No random
  * movements.
  ***************************************************************************/
  private void moveBarking()
  {
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
    
    m_x += (int)changeInX;
    m_y += (int)changeInY;
    
    // Are we near the opening of the pen? If so, we should be herded
    if (m_x-getSize()/3 >= wallLengthBottom && m_x + getSize() + getSize()/3 <= width - wallLengthBottom)
    {
      if ((height - spaceBelowSheep - wallWidth) - (m_y + getSize()) <= 30)
      {
        doneBringingBack();
        return;
      }
    }
    
    checkBoundaries();
  }
  
  
  /***************************************************************************
  * Dog is bringing back the sheep, so just follow it
  ***************************************************************************/
  private void moveBringBack()
  {
    m_x = m_dog.getX();
    m_y = m_dog.getY();
  }
  
  
  /***************************************************************************
  * Last bit of fading animation to show sheep being saved
  ***************************************************************************/
  private void moveGettingDone()
  {
    m_direction = 90;
    
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
    
    m_x += (int)changeInX;
    m_y += (int)changeInY;
  }
  
  
  /***************************************************************************
  * Just check whether the given x,y coords hit a boundary
  ***************************************************************************/
  private boolean checkBoundaries(int dx, int dy)
  {
    boolean hitBoundary = false;
    
    // Left boundary
    if (m_x + dx < sheepBoundaryX1)
    {
      hitBoundary = true;
    }
    
    // Right boundary
    if (m_x + dx + m_scale*m_img.width > sheepBoundaryX2)
    {
      hitBoundary = true;
    }
    
    // Top boundary
    if (m_y + dy < sheepBoundaryY1) 
    {
      hitBoundary = true;
    }

    // Bottom boundary
    if (m_y + dy + m_scale*m_img.height > sheepBoundaryY2)
    {
      hitBoundary = true;
    }
   
    return hitBoundary; 
  }
  
  
  /***************************************************************************
  * Check the boundaries, and adjust the direction accordingly
  ***************************************************************************/
  private boolean checkBoundaries()
  {
    boolean hitBoundary = false;
    
    // Left boundary
    if (m_x < sheepBoundaryX1)
    {
      m_x = sheepBoundaryX1;
      hitBoundary = true;
    }
    
    // Right boundary
    if (m_x + m_scale*m_img.width > sheepBoundaryX2)
    {
      m_x = sheepBoundaryX2 - (int)(m_scale*m_img.width);
      hitBoundary = true;
    }
    
    // Top boundary
    if (m_y < sheepBoundaryY1) 
    {
      m_y = sheepBoundaryY1;
      hitBoundary = true;
    }

    // Bottom boundary
    if (m_y + m_scale*m_img.height > sheepBoundaryY2)
    {
      m_y = sheepBoundaryY2 - (int)(m_scale*m_img.height);
      hitBoundary = true;
    }
    
    // Change direction if the sheep hit the boundary
    if (hitBoundary)
    {
      m_direction += 45;
      
      // Add some noise
      m_direction += (int)(random(10));
      
      // Keep in range
      m_direction = m_direction % 360;
    }
    
    return hitBoundary; 
  }
  
  
  /***************************************************************************
  * Does the sheep collide with a given set of boundaries?
  ***************************************************************************/
  public boolean collides(int x1, int x2, int y1, int y2)
  {
//    int x1Me = m_x;
//    int x2Me = m_x + (int)(m_img.width * m_scale);
//    
//    int y1Me = m_y;
//    int y2Me = m_y + (int)(m_img.height * m_scale);
//    
//    if ((x1Me >= x1 && x1Me <= x2 && y1Me >= y1 && y1Me <= y2) ||
//        (x2Me >= x1 && x2Me <= x2 && y2Me >= y1 && y2Me <= y2))
//    {
//      return true;
//    }
//    else
//    {
//      return false;
//    }

      int xMe = m_x + (int)(0.5f * m_img.width * m_scale);
      int yMe = m_y + (int)(0.5f * m_img.height * m_scale);
      
      return (xMe > x1 && xMe < x2 && yMe > y1 && yMe < y2);
  }
  
  
  /***************************************************************************
  * Get the angle from the location to the sheep
  ***************************************************************************/
  public int getAngle(int x, int y)
  {
    float rads = atan2(m_y - y, m_x - x);
    return (int)(degrees(rads));
  }
  
 
  /***************************************************************************
  * A wolf has entered the scene!
  ***************************************************************************/
  public void wolfArrived(Wolf wolf)
  {
    if (!isDeadOrDying() && !isDoneOrGettingDone())
    {
      if (m_currentState == STATE_RANDOM_WALK)
      {
        m_currentState = STATE_RUN_FROM_WOLF;
      }
      m_timeEscapingWolf = 0;
      m_escapingWolf = false;
      m_wolf = wolf;
    }
  }
  
  
  /***************************************************************************
  * Wolf is gone.
  ***************************************************************************/
  public void wolfLeft(Wolf wolf)
  {
    if (m_currentState == STATE_RUN_FROM_WOLF)
    {
      m_currentState = STATE_RANDOM_WALK;
    }
    m_wolf = null;
  }
  
  
  /***************************************************************************
  * Time to die
  ***************************************************************************/
  public void die()
  {
    // Can't die when with the dog, or if already dead ;)
    if (m_currentState != STATE_DIE && m_currentState != STATE_DEAD
        && m_currentState != STATE_BRING_BACK
        && m_currentState != STATE_GETTING_DONE
        && m_currentState != STATE_DONE)
    {
      // Go into die state
      m_currentState = STATE_DIE;
      m_timeBeforeDead = 270;
      draw(); 
    }
  }
  
  /***************************************************************************
  * Check if dead
  ***************************************************************************/
  public boolean isDead()
  {
    return (m_currentState == STATE_DEAD);
  }
  public boolean isDeadOrDying()
  {
    return (m_currentState == STATE_DEAD || m_currentState == STATE_DIE);
  }


  /***************************************************************************
  * Start the herding behaviour by heading to (x,y). Inform the dog when done.
  ***************************************************************************/
  public void startHerding(int x, int y, int r)
  {
    if (!isDeadOrDying() && !isDoneOrGettingDone())
    {
      m_currentState = STATE_START_HERDING;
      setHerdToLocation(x,y,r);
      m_speed = m_maxSpeed + 1.0f;
    }
  }


  /***************************************************************************
  * Stop herding.
  ***************************************************************************/
  public void stopHerding()
  {
    if (!isDeadOrDying() && !isDoneOrGettingDone())
    {
      if (m_wolf != null)
        m_currentState = STATE_RUN_FROM_WOLF;
      else
        m_currentState = STATE_RANDOM_WALK;
             
      m_timeEscapingWolf = 0;
      m_escapingWolf = false;
    }
  }

  /***************************************************************************
  * Start the circling behaviour after herding is done.
  ***************************************************************************/
  public void startCircling()
  {
    if (!isDeadOrDying() && !isDoneOrGettingDone())
    {
      m_currentState = STATE_CIRCLING;
      m_dog.sheepReadyToCircle(this);
    }
  }


  /***************************************************************************
  * No longer circling. Go back to random walk (unless there's a wolf?)
  ***************************************************************************/
  public void stopCircling()
  {
    if (!isDeadOrDying() && !isDoneOrGettingDone())
    {  
      if (m_wolf != null)
        m_currentState = STATE_RUN_FROM_WOLF;
      else
        m_currentState = STATE_RANDOM_WALK;
        
      m_timeEscapingWolf = 0;
      m_escapingWolf = false;
    }
  }
  
  
  /***************************************************************************
  * Find good herd to locations.
  ***************************************************************************/
  public void setHerdToLocation(int circleX, int circleY, int circleR)
  {
    if (isDeadOrDying() || isDoneOrGettingDone())
    {
      return;
    }
    
    int newX, newY;
    boolean foundGoodCoords;
    
    m_circlingX = circleX;
    m_circlingY = circleY;
    m_circlingR = circleR;
    
    int bounds_x1 = circleX - circleR;
    int bounds_x2 = circleX + circleR - getSize();
    
    int bounds_y1 = circleY - circleR;
    int bounds_y2 = circleY + circleR - getSize();
    
    do
    {
      newX = (int)random(bounds_x1, bounds_x2);
      newY = (int)random(bounds_y1, bounds_y2);
      
      foundGoodCoords = false;
      
      // Check if in the circle
      if (dist(newX + getSize()/2, newY + getSize()/2, circleX, circleY) <= circleR - getSize()/2)
      {
        foundGoodCoords = true;
      }
      
      // Check if too close to other sheep
      if (foundGoodCoords)
      {
        for (int ss=0; ss < m_sheepList.size(); ss++)
        {
          Sheep innerSheep = (Sheep)m_sheepList.get(ss);
          if (!innerSheep.isDeadOrDying() && !innerSheep.isDoneOrGettingDone())
          {
            if (innerSheep.getHerdToX() >= 0 && innerSheep.getHerdToY() >= 0 &&
                dist(newX, newY, innerSheep.getHerdToX(), innerSheep.getHerdToY()) < getSize()/2)
            {
              foundGoodCoords = false;
              break;
            }
          }
        }
      }
      
    } while(!foundGoodCoords);

    m_herdTo_x = newX;
    m_herdTo_y = newY;
    
    // Adjust the direction to suit the new go-to location
    m_direction = (int)(degrees(atan2(m_herdTo_y - m_y, m_herdTo_x - m_x)));
  }
  
  /***************************************************************************
  * When the dog barks, the sheep will just do a slide movement in the given
  * direction.
  ***************************************************************************/
  public void startBark(int dir, float speed)
  {
    if (!isDeadOrDying() && !isDoneOrGettingDone())
    {
      m_direction = dir;
      m_speed = speed;
      m_currentState = STATE_BARK_CIRCLING;
    }
  }
  
  /***************************************************************************
  * The dog's done barking, so reset the circling behaviour
  ***************************************************************************/
  public void stopBark(int circleX, int circleY, int circleR)
  {
    if (!isDeadOrDying() && !isDoneOrGettingDone())
    {
      setHerdToLocation(circleX, circleY, circleR);
      m_currentState = STATE_CIRCLING;
      
      m_timeEscapingWolf = 0;
      m_escapingWolf = false;
    }
  }
  
  /***************************************************************************
  * The dog is bringing back the sheep
  ***************************************************************************/
  public void startBringingBack()
  {
    if (isDeadOrDying() || isDoneOrGettingDone())
    {
      return;
    }
    
    m_currentState = STATE_BRING_BACK;
  }
  
  /***************************************************************************
  * No longer bringing back the sheep - back to roaming or wolf running
  ***************************************************************************/
  public void cancelBringingBack()
  {
    if (isDeadOrDying() || isDoneOrGettingDone())
    {
      return;
    }
    
    if (m_wolf == null)
      m_currentState = STATE_RANDOM_WALK;
    else
      m_currentState = STATE_RUN_FROM_WOLF;
  }
  
  /***************************************************************************
  * The dog's done bringing the sheep back. This sheep is now done and
  * will no longer be affected by the goings on of the game.
  ***************************************************************************/
  public void doneBringingBack()
  {   
    if (isDeadOrDying() || isDoneOrGettingDone())
    {
      return;
    }
    
    //if (m_currentState != STATE_GETTING_DONE)
    {
      m_timeBeforeDone= 330;
      draw(); 
    }
    
    m_currentState = STATE_GETTING_DONE;    
  }
  
  /***************************************************************************
  * Is the sheep done because it was brought back?
  ***************************************************************************/
  public boolean isDone()
  {
    return m_currentState == STATE_DONE;
  }
  public boolean isDoneOrGettingDone()
  {
    return m_currentState == STATE_DONE || m_currentState == STATE_GETTING_DONE;
  }
  
  
}// end class Sheep
/***************************************************************************
* Wolf: That bad guy that chases after and eats sheep.
***************************************************************************/
class Wolf
{
  /***************************************************************************
  * Variables
  ***************************************************************************/
  
  // Possible states
  private static final int STATE_WAITING       = 0;
  private static final int STATE_DARTING       = 1;
  private static final int STATE_HERDING       = 2;
  
  // Info about icon
  private PImage m_img;
  private float m_scale;
  
  // Location and movement
  private int m_x, m_y, m_direction;
  private float m_speed;
  private int m_timeDarting;
  private int m_timeStopped;
  
  private int m_currentState;
  
  private static final int MAX_TIME_STOPPED = 50;
  private static final int MAX_TIME_DARTING = 20;
  
  // List of all the sheep and other stuff
  private ArrayList m_sheepList;
  private Dog m_dog;
  
  private int m_runAwayCornerX, m_runAwayCornerY;
  
  
  /***************************************************************************
  * Constructor
  ***************************************************************************/
  public Wolf(String imgLoc, float scale, int x, int y, ArrayList sheepList, Dog dog)
  {
    // Load and save the image
    m_img = loadImage(imgLoc);
    m_scale = scale;
    
    // Starting position
    m_x = x;
    m_y = y;
    m_direction = 0;
    m_speed = 0;
    m_timeDarting = 0;
    m_timeStopped = 0;
    
    // List of all the sheep
    m_sheepList = sheepList;
    
    m_dog = dog;
    
    m_currentState = STATE_WAITING;
    
    m_dog.wolfArrived(this);
    for (int s=0; s < m_sheepList.size(); s++)
    {
      ((Sheep)(m_sheepList.get(s))).wolfArrived(this);
    }
    
    m_runAwayCornerX = m_runAwayCornerY = 0;
    
    if (m_dog.isCircling())
    {
      startHerding();
    }
  }
  
  
  /***************************************************************************
  * Getters/setters
  ***************************************************************************/
  
  public void setSpeed(float s) { m_speed = s; }
  //public void setDirection(int d) { m_direction = d; }
  
  public int getW() { return (int)(m_img.width * m_scale); }
  public int getH() { return (int)(m_img.height * m_scale); }
  
  public void setLocation(int x, int y) { m_x = x; m_y = y; }
  
  
  /***************************************************************************
  * Drawing function
  ***************************************************************************/
  public void draw()
  {
    imageMode(CORNER);
    image(m_img, m_x, m_y, (m_img.width*m_scale), (m_img.height*m_scale));
  }
  
  
  /***************************************************************************
  * Check the state of the wolf and move it accordingly.
  ***************************************************************************/
  public void move()
  { 
    if (m_currentState == STATE_WAITING)
    {
      m_timeStopped++;
  
      if (m_timeStopped > MAX_TIME_STOPPED)
      {
        m_currentState = STATE_DARTING;
        m_timeDarting = 0;
        orientToSheep();
      }
    }
    
    if (m_currentState == STATE_DARTING)
    {
      moveDart();
      
      m_timeDarting++;
      
      if (m_timeDarting > MAX_TIME_DARTING)
      {
        m_currentState = STATE_WAITING;
        m_timeStopped = 0;
      }
    }
    
    if (m_currentState == STATE_HERDING)
    {
      moveHerding();
    }
    
    checkSheepCollisions();
  }
  
  
  /***************************************************************************
  * Dart
  ***************************************************************************/
  private void moveDart()
  {
    float changeInX = m_speed * cos(radians(m_direction));
    float changeInY = m_speed * sin(radians(m_direction));
    
    if (!checkBoundaries((int)changeInX, (int)changeInY))
    {
      m_x += (int)changeInX;
      m_y += (int)changeInY;
    }
  }
  
  
  /***************************************************************************
  * Run away from the herd into a corner
  ***************************************************************************/
  private void moveHerding()
  {
    
    if (dist(m_x, m_y, m_runAwayCornerX, m_runAwayCornerY) < 5)
    {
      return;
    }
   
    m_direction = (int)(degrees(atan2(m_runAwayCornerY - m_y, m_runAwayCornerX - m_x)));
    
    float changeInX = m_speed * 2 * cos(radians(m_direction));
    float changeInY = m_speed * 2 * sin(radians(m_direction));
    
    if (!checkBoundaries((int)changeInX, (int)changeInY))
    {
      m_x += (int)changeInX;
      m_y += (int)changeInY;
    }
  }
  
  
  /***************************************************************************
  * Orient towards a sheep
  ***************************************************************************/
  private void orientToSheep()
  {
    if (m_sheepList.size() > 0)
    {
      Sheep s;
      do
      {
        // Pick a random sheep
        s = (Sheep)m_sheepList.get((int)random(1,m_sheepList.size())-1);
        
        // Figure out the angle towards it
        m_direction = s.getAngle(m_x, m_y);

      } while (s.isDeadOrDying() || s.isDoneOrGettingDone());
    }
  }
  
  
  /***************************************************************************
  * Orient to corner
  ***************************************************************************/
  private void orientToCorner()
  {
    int w = (int)(m_img.width * m_scale);
    int h = (int)(m_img.height * m_scale);
    
    int finalX, finalY;
    
    float d[] = new float[4];
    d[0] = d[1] = d[2] = d[3] = -1;
    
    int x[] = new int[4];
    int y[] = new int[4];

    if (!m_dog.withinCirclingRadius(sheepBoundaryX1, sheepBoundaryY1) &&
        !m_dog.crossingCirclingRadius(m_x, m_y, sheepBoundaryX1, sheepBoundaryY1))
    {
      finalX = x[0] = sheepBoundaryX1;
      finalY = y[0] = sheepBoundaryY1;
      
      d[0] = dist(m_x, m_y, finalX, finalY);
    }
    if (!m_dog.withinCirclingRadius(sheepBoundaryX2-w, sheepBoundaryY1) &&
        !m_dog.crossingCirclingRadius(m_x, m_y, sheepBoundaryX2-w, sheepBoundaryY1))
    {
      finalX = x[1] = sheepBoundaryX2-w;
      finalY = y[1] = sheepBoundaryY1;
      
      d[1] = dist(m_x, m_y, finalX, finalY);
    }
    if (!m_dog.withinCirclingRadius(sheepBoundaryX1, sheepBoundaryY2-h) &&
        !m_dog.crossingCirclingRadius(m_x, m_y, sheepBoundaryX1, sheepBoundaryY2-h))
    {
      finalX = x[2] = sheepBoundaryX1;
      finalY = y[2] = sheepBoundaryY2-h;
      
      d[2] = dist(m_x, m_y, finalX, finalY);
    }
    if (!m_dog.withinCirclingRadius(sheepBoundaryX2-w, sheepBoundaryY2-h) &&
        !m_dog.crossingCirclingRadius(m_x, m_y, sheepBoundaryX2-w, sheepBoundaryY2-h))
    {
      finalX = x[3] = sheepBoundaryX2-w;
      finalY = y[3] = sheepBoundaryY2-h;
      
      d[3] = dist(m_x, m_y, finalX, finalY);
    }
    
    float minD = d[0];
    int minIdx = 0;
    for (int i=1; i < 4; i++)
    {
      if (minD > d[i])
      {
        minD = d[i];
        minIdx = i;
      }
    }
    
    m_runAwayCornerX = x[minIdx];
    m_runAwayCornerY = y[minIdx];
    
    m_direction = (int)(degrees(atan2(m_runAwayCornerY-m_y, m_runAwayCornerX-m_x)));
  }
  
  /***************************************************************************
  * Check the boundaries, and adjust the direction accordingly
  ***************************************************************************/
  private boolean checkBoundaries(int dx, int dy)
  {
    boolean hitBoundary = false;
    
    // Left boundary
    if (m_x + dx < sheepBoundaryX1)
    {
      //m_x = sheepBoundaryX1;
      hitBoundary = true;
    }
    
    // Right boundary
    if (m_x + dx + m_scale*m_img.width > sheepBoundaryX2)
    {
      //m_x = sheepBoundaryX2 - (int)(m_scale*m_img.width);
      hitBoundary = true;
    }
    
    // Top boundary
    if (m_y + dy < sheepBoundaryY1) 
    {
      //m_y = sheepBoundaryY1;
      hitBoundary = true;
    }

    // Bottom boundary
    if (m_y + dy + m_scale*m_img.height > sheepBoundaryY2)
    {
      //m_y = sheepBoundaryY2 - (int)(m_scale*m_img.height);
      hitBoundary = true;
    }
   
    return hitBoundary; 
  }
  
  
  /***************************************************************************
  * Check whether we are touching a sheep (unless we are in escape mode)
  ***************************************************************************/
  public void checkSheepCollisions()
  {
    if (m_currentState != STATE_HERDING)
    {
      int w = (int)(m_img.width * m_scale);
      int h = (int)(m_img.height * m_scale);
    
      for (int s=0; s < m_sheepList.size(); s++)
      {
        Sheep sheep = (Sheep)(m_sheepList.get(s));
        if (!sheep.isDeadOrDying() && !sheep.isDoneOrGettingDone())
        {
          if (sheep.collides(m_x, m_x+w, m_y, m_y+h))
          {
            killSheep(sheep);
          }
        }
      }
    }
  }
  
  
  /***************************************************************************
  * Does the wolf collide with the given sheep?
  ***************************************************************************/
  public boolean collides(Sheep s)
  {
    return s.collides(m_x, m_x+getW(), m_y, m_y+getH());
  }
  
  
  /***************************************************************************
  * The wolf collided with a sheep - eat it! :D
  ***************************************************************************/
  public void killSheep(Sheep sheep)
  {
    // Get the sheep to go into kill mode
    sheep.die();
  }
  
  
  /***************************************************************************
  * Does the wolf collide with a given set of boundaries?
  ***************************************************************************/
  public boolean collides(int x1, int x2, int y1, int y2)
  {
//    int x1Me = m_x;
//    int x2Me = m_x + (int)(m_img.width * m_scale);
//    
//    int y1Me = m_y;
//    int y2Me = m_y + (int)(m_img.height * m_scale);
//    
//    if ((x1Me >= x1 && x1Me <= x2 && y1Me >= y1 && y1Me <= y2) ||
//        (x2Me >= x1 && x2Me <= x2 && y2Me >= y1 && y2Me <= y2))
//    {
//      return true;
//    }
//    else
//    {
//      return false;
//    }
    
    int xMe = m_x + (int)(0.5f * m_img.width * m_scale);
    int yMe = m_y + (int)(0.5f * m_img.height * m_scale);
    
    return (xMe > x1 && xMe < x2 && yMe > y1 && yMe < y2);
  }
  
  /***************************************************************************
  * Get the angle from the location to the wolf
  ***************************************************************************/
  public int getAngleTo(int x, int y)
  {
    float rads = atan2(m_y - y, m_x - x);
    return (int)(degrees(rads));
  }
  
  /***************************************************************************
  * Get the angle to the location from the wolf
  ***************************************************************************/
  public int getAngleFromCenter(int x, int y)
  {
    int xWolf = (int)(m_x + m_img.width/2);
    int yWolf = (int)(m_y + m_img.height/2);
    
    float rads = atan2(y - yWolf, x - xWolf);
    return (int)(degrees(rads));
  }
  
  /***************************************************************************
  * Get the distance to the location from the wolf
  ***************************************************************************/
  public int getDistanceFromCenter(int x, int y)
  {
    int xWolf = (int)(m_x + m_img.width/2);
    int yWolf = (int)(m_y + m_img.height/2);
    return (int)dist(x,y,xWolf,yWolf);
  }
  
  /***************************************************************************
  * Start or stop herding behaviour
  ***************************************************************************/
  public void startHerding()
  {
    m_currentState = STATE_HERDING;
    orientToCorner();
  }
  public void stopHerding()
  {
    m_currentState = STATE_DARTING;
    m_timeDarting = 0;
    orientToSheep();
  }
  
}// end class Wolf

  static public void main(String args[]) {
    PApplet.main(new String[] { "--bgcolor=#F0F0F0", "SheepRoundUp" });
  }
}
