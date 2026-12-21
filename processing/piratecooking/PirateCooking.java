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

public class PirateCooking extends PApplet {


/***************************************************************************
 * GLOBAL VARIABLES
 ***************************************************************************/

// Window and drawing rate setup
static final int windowW = 700;
static final int windowH = 533;
static final int frameRate = 30;

// Fonts
static PFont dialogFont;
static PFont instructionsFont;

// Scenes
static ArrayList sceneList;



/***************************************************************************
 * Setup
 ***************************************************************************/
public void setup()
{
  // Window and drawing rate
  size(windowW, windowH);
  frameRate(frameRate);

  // Fonts
  dialogFont = loadFont("AngsanaNew-Bold-60.vlw");
  instructionsFont = loadFont("Andalus-48.vlw");

  // Scenes
  sceneList = new ArrayList(); 

  setupGame();
}


/***************************************************************************
 * Game setup
 ***************************************************************************/
public void setupGame()
{
  // SETUP SCENES
  
  PImage staticImg = loadImage("StaticSceneBackground.jpg");
  PImage cookingImg = loadImage("CookingScene1-Background.jpg");
  
  //addDialog(String text, int x, int y, int time, color c)
  
  StaticScene staticScene1 = new StaticScene(staticImg);
  staticScene1.addDialog("", 0, 0, frameRate*1, color(0));
  staticScene1.addDialog("Avast! The boys are hungry!", 20, 500, frameRate*3, color(255));
  staticScene1.addDialog("(Yarr! Fetch us some meat!)", 20, 500, frameRate*3, color(255));
  staticScene1.addDialog("Don't give us reason to throw y'over.", 20, 500, frameRate*3, color(255));
  staticScene1.addDialog("(As I be sayin' - women are bad luck!)", 20, 500, frameRate*3, color(255));
  sceneList.add(staticScene1);

  CookingScene cooking1 = new CookingScene(cookingImg);
  cooking1.addCookingTask(new CookingTaskSaltedPork());
  cooking1.addCookingTask(new CookingTaskBiscuit());
  sceneList.add(cooking1);
  
  FadeScene fadeScene1 = new FadeScene(staticScene1, cooking1);
  fadeScene1.addDialog("Oh dear. The only meat left\nis all but spoiled...", windowW/2,100, frameRate*4, color(255));
  sceneList.add(fadeScene1);
  
  StaticScene staticScene2 = new StaticScene(staticImg);
  staticScene2.addDialog("Ye have a new job as it were, Bilge Rat!", 15, 500, frameRate*3, color(255));
  staticScene2.addDialog("One-Eyed Pete caught a fancy fish.", 15, 500, frameRate*3, color(255));
  staticScene2.addDialog("Smartly me lass; prepare the feast.", 15, 500, frameRate*3, color(255));
  sceneList.add(staticScene2);
  
  FadeScene fadeScene2 = new FadeScene(cooking1, staticScene2);
  fadeScene2.addDialog("(munch, crunch, sluuuurp...)", windowW/2,100, frameRate*4, color(255));
  sceneList.add(fadeScene2);
  
  CookingScene cooking2 = new CookingScene(cookingImg);
  cooking2.addCookingTask(new CookingTaskBlowfish());
  sceneList.add(cooking2);
  
  FadeScene fadeScene3 = new FadeScene(staticScene2, cooking2);
  fadeScene3.addDialog("Hmm, haven't I seen this kind\nof fish before?", windowW/2,100, frameRate*4, color(255));
  fadeScene3.addDialog("Hmm, haven't I seen this kind\nof fish before?\n\nI seem to recall it being poisonous...", windowW/2,100, frameRate*4, color(255));
  sceneList.add(fadeScene3);
  
  StaticScene staticScene3 = new StaticScene(staticImg);
  staticScene3.addDialog("", 0, 0, frameRate*1, color(255));
  staticScene3.addDialog("Fresh fish! 'Tis something noteworthy.", 20, 500, frameRate*3, color(255));
  staticScene3.addDialog("Guess you have a use after all.", 20, 500, frameRate*3, color(255));
  staticScene3.addDialog("Here me beauty, have this blanket \nto rest ye head upon.", 20, 450, frameRate*3, color(255));
  sceneList.add(staticScene3);
  
  FadeScene fadeScene4 = new FadeScene(cooking2, staticScene3);
  fadeScene4.addDialog("", windowW/2,100, frameRate*1, color(255));
  sceneList.add(fadeScene4);
  
  StaticScene staticScene3Alternate = new StaticScene(staticImg);
  staticScene3Alternate.addDialog("", 0, 0, frameRate*1, color(255));
  staticScene3Alternate.addDialog("Paulie tells me you just serv'd\npufferfish.", 20, 450, frameRate*3, color(255));
  staticScene3Alternate.addDialog("He says it's cursed!", 20, 500, frameRate*3, color(255));
  staticScene3Alternate.addDialog("No wonder Jack be limp and groggy.", 20,500, frameRate*3, color(255));
  staticScene3Alternate.addDialog("It's to the plank with ye, \nwretched sea wench!", 20, 450, frameRate*3, color(255));
  sceneList.add(staticScene3Alternate);
  
  FadeScene fadeSceneWin = new FadeScene(staticScene3, null);
  fadeSceneWin.addDialog("Game Over\n(you win)", windowW/2,100, frameRate*4, color(255));
  sceneList.add(fadeSceneWin);
  
  FadeScene fadeSceneLose = new FadeScene(staticScene3Alternate, null);
  fadeSceneLose.addDialog("Game Over\n(you lose)", windowW/2,100, frameRate*4, color(255));
  sceneList.add(fadeSceneLose);



  staticScene1.setNextScene(fadeScene1);
  fadeScene1.setNextScene(cooking1);
  cooking1.setNextScene(fadeScene2);
  fadeScene2.setNextScene(staticScene2);
  staticScene2.setNextScene(fadeScene3);
  fadeScene3.setNextScene(cooking2);
  cooking2.setNextScene(fadeScene4);
  fadeScene4.setNextScene(staticScene3);
  staticScene3.setNextScene(fadeSceneWin);
  
  cooking2.setAlternativeScene(staticScene3Alternate);
  staticScene3Alternate.setNextScene(fadeSceneLose);
  
  
  staticScene1.activate();
}


/***************************************************************************
 * Draw
 ***************************************************************************/
public void draw()
{
  doGameMaintenance();

  // Draw active scenes
  for (int i=0; i < sceneList.size(); i++)
  {
    Scene s = (Scene)sceneList.get(i);
    if (s.isActive())
    {
      s.draw();
    }
  }

}


/***************************************************************************
 * Mouse pressed
 ***************************************************************************/
public void mousePressed()
{
  for (int i=0; i < sceneList.size(); i++)
  {
    Scene s = (Scene)sceneList.get(i);
    if (s.isActive())
    {
      s.handleMousePress(mouseX, mouseY);
    }
  }
}


/***************************************************************************
 * Mouse dragged
 ***************************************************************************/
public void mouseDragged()
{
  for (int i=0; i < sceneList.size(); i++)
  {
    Scene s = (Scene)sceneList.get(i);
    if (s.isActive())
    {
      s.handleMouseDrag(mouseX, mouseY);
    }
  }
}

/***************************************************************************
 * Mouse released
 ***************************************************************************/
public void mouseReleased()
{
  for (int i=0; i < sceneList.size(); i++)
  {
    Scene s = (Scene)sceneList.get(i);
    if (s.isActive())
    {
      s.handleMouseRelease(mouseX, mouseY);
    }
  }
}


/***************************************************************************
 * Take care of managing the game - is it over, what state is it in, etc
 ***************************************************************************/
public void doGameMaintenance()
{
}


/***************************************************************************
 * CookingScene : A set of cooking tasks to completed sequentially
 ***************************************************************************/
  class CookingScene extends StaticScene
  {
    protected ArrayList m_tasks;
    protected int m_currTaskIdx;
    
    protected boolean m_showingFailure;
    protected int m_timeLeftShowFailure;
    
    protected Scene m_alternativeScene; // if there is failure
    
    protected static final int TIME_TO_SHOW_FAILURE = frameRate * 3;
   
   protected static final int FAILURE_X = windowW/2;
   protected static final int FAILURE_Y = 400;
    
    /*************************************************************************
    * CookingScene constructor
    *************************************************************************/
    public CookingScene(PImage img)
    {
      super(img);
      m_tasks = new ArrayList();
      m_currTaskIdx = 0;
    }
        
    
    /*************************************************************************
    * Add a new cooking task in the order it should appear
    *************************************************************************/
    public void addCookingTask(CookingTask task)
    {
      m_tasks.add(task);
      task.setCompletedCallback(this);
    }
        
    
    /*************************************************************************
    * Add a new cooking task in the order it should appear
    *************************************************************************/
    public void setAlternativeScene(Scene s)
    {
      m_alternativeScene = s;
    }
    
    
    /*************************************************************************
    * Activating the scene will cause it to start drawing
    *************************************************************************/
    public void activate()
    {
      super.activate();
      m_showingFailure = false;
      m_currTaskIdx = 0;
      
      if (!m_tasks.isEmpty())
      {
        ((CookingTask)m_tasks.get(0)).activate();
      }
    }


    /*************************************************************************
    * Custom deactivate
    *************************************************************************/
    protected void deactivate()
    {
      m_currTaskIdx = 0;
      super.deactivate();
    }


    /*************************************************************************
    * Custom deactivate for alt scene
    *************************************************************************/
    protected void deactivateForAltScene()
    {
      m_currTaskIdx = 0;
      super.deactivate(false);
      
      println(m_alternativeScene);
      
      if (m_alternativeScene != null)
      {
        m_alternativeScene.activate();
      }
    }
    
    
    /*************************************************************************
    * Notify that 'doneTask' is finished (whether successful or not)
    *************************************************************************/
    public void taskIsOver(CookingTask doneTask)
    {
      if (doneTask.wasDoneSuccessfully())
      {
        // Go on to the next task, if there is one
        m_currTaskIdx++;
        if (m_currTaskIdx < m_tasks.size())
        {
          ((CookingTask)m_tasks.get(m_currTaskIdx)).activate();
        }
        
        // Otherwise, the whole task was done successfully! Go to the next scene
        else
        {
          deactivate();
        }
      }
      else
      {
        // Show they failed, allow to try again (or, show alt scene if applicable)
        if (doneTask.showAlternativeScene())
        {
          deactivateForAltScene();
        }
        else
        {
          //m_currTaskIdx = 0;
          m_showingFailure = true;
          m_timeLeftShowFailure = TIME_TO_SHOW_FAILURE;
        }
      }
    }
      
    /*************************************************************************
    * Handle mouse ups and downs
    *************************************************************************/
    public void handleMousePress(int x, int y)
    {
      if (m_showingFailure)
      {
        return;
      }
      
      if (m_currTaskIdx < m_tasks.size())
      {
        ((CookingTask)m_tasks.get(m_currTaskIdx)).handleMousePress(x,y);
      }
    }
    
    public void handleMouseDrag(int x, int y)
    {
      if (m_showingFailure)
      {
        return;
      }
      
      if (m_currTaskIdx < m_tasks.size())
      {
        ((CookingTask)m_tasks.get(m_currTaskIdx)).handleMouseDrag(x,y);
      }
    }
    
    public void handleMouseRelease(int x, int y)
    { 
      if (m_showingFailure)
      {
        return;
      }
      
      if (m_currTaskIdx < m_tasks.size())
      {
        ((CookingTask)m_tasks.get(m_currTaskIdx)).handleMouseRelease(x,y);
      }
    }
    
    
    /*************************************************************************
    * Draw
    *************************************************************************/
    public void draw()
    {
      if (!isActive())
      {
        return;
      }
          
      image(m_backgroundImg,0,0);

      if (m_showingFailure)
      {
        textFont(instructionsFont);
        textAlign(CENTER);
        fill(255);
        text("Arrr! Try Again!", FAILURE_X, FAILURE_Y);
        textAlign(LEFT);
        
        m_timeLeftShowFailure--;
        
        if (m_timeLeftShowFailure <= 0)
        {
          // Restart the cooking task
          m_showingFailure = false;
          if (m_currTaskIdx < m_tasks.size())
          {
            ((CookingTask)m_tasks.get(m_currTaskIdx)).activate();
          }
        }
        
      } 
      else if (m_currTaskIdx < m_tasks.size())
      {
        CookingTask task = (CookingTask)m_tasks.get(m_currTaskIdx);
        task.draw();
      }
      else
      {
        deactivate();
      }
    }
  }
/***************************************************************************
 * CookingTask : represents one timed section of an overall cooking scene
 ***************************************************************************/
 class CookingTask
 {
   protected String       m_instructions;
   protected int          m_timeLeftForInstructions;
   protected int          m_timeAllowedForInstructions;
   protected int          m_timeLeft;
   protected int          m_timeAllowed;
   protected boolean      m_successful;
   protected boolean      m_showAltScene;
   protected boolean      m_active;
   protected CookingScene m_completedCallback;
   
   protected static final int TIME_BAR_FILL = 255;   
   protected static final int TIME_BAR_X = 20;
   protected static final int TIME_BAR_Y = 20;
   protected static final int TIME_BAR_WIDTH = windowW - (2*TIME_BAR_X);
   protected static final int TIME_BAR_HEIGHT = 20;
   
   protected static final int INSTRUCTIONS_X = windowW/2;
   protected static final int INSTRUCTIONS_Y = 400;
   
   
   /*************************************************************************
    * CookingScenePart constructor
    *************************************************************************/
    public CookingTask(String instructions, int timeForInstructions, int timeAllowed)
    {
      m_instructions = instructions;
      m_timeLeftForInstructions = m_timeAllowedForInstructions = timeForInstructions;
      m_timeLeft = m_timeAllowed = timeAllowed;
      m_successful = false;
      m_completedCallback = null;
    }
    
    
    /*************************************************************************
    * The cooking scene to notify when the task is done (successful or not)
    *************************************************************************/
    public void setCompletedCallback(CookingScene scene)
    {
      m_completedCallback = scene;
    }
    
    
    /*************************************************************************
    * Activating the scene will cause it to start drawing and the timer to
    * start counting down
    *************************************************************************/
    public void activate()
    {
      m_active = true;
      m_successful = false;
      m_showAltScene = false;
      
      m_timeLeftForInstructions = m_timeAllowedForInstructions;
      m_timeLeft = m_timeAllowed;
    }
    
    
    /*************************************************************************
    * Scene will stop drawing when deactivated
    *************************************************************************/
    public void deactivate()
    {
      m_active = false;
      
      if (m_completedCallback != null)
      {
        m_completedCallback.taskIsOver(this);
      }
    }
    
    
    /*************************************************************************
    * Is the scene currently active? It won't be after the time runs out.
    *************************************************************************/
    public boolean isActive()
    {
      return m_active;
    }
    
    
    /*************************************************************************
    * Was the task completed successfully?
    *************************************************************************/
    public boolean wasDoneSuccessfully()
    {
      return m_successful;
    }
    
    
    /*************************************************************************
    * Should the alternative scene be shown rather than the standard one?
    *************************************************************************/
    public boolean showAlternativeScene()
    {
      return m_showAltScene;
    }
    
    
    /*************************************************************************
    * Time ran out! (Can also be used for simply failing a task)
    *************************************************************************/
    protected void timeIsUp()
    {
      m_successful = false;
      deactivate();
    }
    
    
    /*************************************************************************
    * This task was completed before time ran out
    *************************************************************************/
    protected void doneTask()
    {
      m_successful = true;
      deactivate();
    }
    
    
    /*************************************************************************
    * This task was failed at somehow (this will cause the alternative scene
    * to be activated instead of the usual one)
    *************************************************************************/
    protected void failedTask()
    {
      m_successful = false;
      m_showAltScene = true;
      deactivate();
    }
    
    
    /*************************************************************************
    * Override if scenes need to capture these.
    *************************************************************************/    
    public void handleMousePress(int x, int y) {}
    public void handleMouseDrag(int x, int y) {}
    public void handleMouseRelease(int x, int y) {}
    
    
    /*************************************************************************
    * Draw
    *************************************************************************/
    public void draw()
    {
      if (!isActive())
      {
        return;
      }
      
      
      if (m_timeLeftForInstructions >= 0)
      {
        textFont(instructionsFont);
        textAlign(CENTER);
        fill(255);
        text(m_instructions, INSTRUCTIONS_X, INSTRUCTIONS_Y);
        textAlign(LEFT);
        
        m_timeLeftForInstructions--;
      }
      
      else // do task
      {     
        m_timeLeft--;
        
        if (m_timeLeft <= 0)
        {
          timeIsUp();
          return;
        }
        
        // Don't draw a background - the scene that owns this task will do it
        
        // Draw task-specific stuff
        drawTask();
        
        // Draw the time left bar at the bottom
        noStroke();
        fill(TIME_BAR_FILL);
        float fact = m_timeLeft / (float)m_timeAllowed;
        rect(TIME_BAR_X, TIME_BAR_Y, (int)(fact * TIME_BAR_WIDTH), TIME_BAR_HEIGHT);
      }
    }
    
    /*************************************************************************
    * Draw task-specific stuff (override in specific task sub-classes)
    *************************************************************************/
    protected void drawTask()
    {
    }
    
 }
/////
// First set of cooking tasks for the game (namely, the salted meat etc)
////


/***************************************************************************
 * CookingTaskSaltedPork : remove maggots from preserved pork
 ***************************************************************************/
class CookingTaskSaltedPork extends CookingTask
{
  /*************************************************************************
   * Maggot : thing to be pulled from pork
   *************************************************************************/
  class Maggot
  {
    PImage img = loadImage("maggot.png");
    int firstX, firstY;
    int mouseDownX, mouseDownY;
    int currMouseX, currMouseY;
    
    public Maggot(int initx, int inity)
    {
      firstX = initx;
      firstY = inity;
      
      mouseDownX = mouseDownY = currMouseX = currMouseY = 0;
    }
    
    public void move(int x, int y)
    {
      currMouseX = x;
      currMouseY = y;
    }
    
    public boolean hitTest(int testX, int testY)
    {
      int x = firstX + (currMouseX - mouseDownX);
      int y = firstY + (currMouseY - mouseDownY);
      
      if (testX >= x && testX <= (x + img.width))
      {
        if (testY >= y && testY <= (y + img.height))
        {
          return true;
        }
      }
      
      return false;
    }
    
    public void draw()
    {
      int x = firstX + (currMouseX - mouseDownX);
      int y = firstY + (currMouseY - mouseDownY);
      
      image(img, x, y);
    }
  }
  
  
  protected PImage    m_pork;
  protected ArrayList m_maggotsInPlay;
  protected int       m_numMaggotsShown;
  protected int       m_numMaggotsThrown;
  
  protected int    m_mouseDownX;
  protected int    m_mouseDownY;
  protected int    m_timeMouseDown;
  protected Maggot m_currMaggot;

  protected static final int TIME_ALLOWED = 25;
  protected static final int NUM_MAGGOTS_TOTAL = 20;
  
  protected static final int PORK_X = 100;
  protected static final int PORK_Y = 300;
  
  
  /*************************************************************************
   * CookingTaskSaltedPork constructor
   *************************************************************************/
  public CookingTaskSaltedPork()
  {
    super("Throw the maggots away.", frameRate * 3, frameRate * TIME_ALLOWED);
    m_pork = loadImage("saltedPork.png");
  }
  
  
  /*************************************************************************
  * Activating the scene will cause it to start drawing and the timer to
  * start counting down
  *************************************************************************/
  public void activate()
  {
    m_maggotsInPlay = new ArrayList();
    m_numMaggotsShown = m_numMaggotsThrown = 0;
    super.activate();
    m_currMaggot = null;
  }
  
  
  /*************************************************************************
  * Handle mouse ups and downs
  *************************************************************************/
  public void handleMousePress(int x, int y)
  {
    m_mouseDownX = x;
    m_mouseDownY = y;
    m_timeMouseDown = m_timeLeft;

    m_currMaggot = null;
    for (int i=m_maggotsInPlay.size()-1; i >= 0 ; i--)
    {
      Maggot m = (Maggot)m_maggotsInPlay.get(i);
      if (m.hitTest(x,y))
      {
        m_currMaggot = m;
        m_currMaggot.mouseDownX = m_currMaggot.currMouseX = x;
        m_currMaggot.mouseDownY = m_currMaggot.currMouseY = y;
        break;
      }
    }
  }
  
  /*************************************************************************
  * Handle mouse ups and downs
  *************************************************************************/
  public void handleMouseDrag(int x, int y)
  {
    if (m_currMaggot != null)
    {
      m_currMaggot.move(x, y);
    }
  }
  
  /*************************************************************************
  * Handle mouse ups and downs
  *************************************************************************/
  public void handleMouseRelease(int x, int y)
  {
    if (m_currMaggot != null)
    {
      int howClose = 40;
      int imgW = m_currMaggot.img.width;
      int imgH = m_currMaggot.img.height;
      
      if (((x < howClose || (x) > windowW - howClose)
            || (y < howClose || (y) > windowH - howClose))
          && (abs(m_timeMouseDown-m_timeLeft) < frameRate))
      {
        // if they were thrown fast enough, they are done
        m_maggotsInPlay.remove(m_currMaggot);
        m_currMaggot = null;
        
        m_numMaggotsThrown++;
        if (m_numMaggotsThrown >= NUM_MAGGOTS_TOTAL)
        {
          doneTask();
        }
      }
      else
      {    
        m_currMaggot.mouseDownX = 0;
        m_currMaggot.mouseDownY = 0;
        m_currMaggot.currMouseX = 0;
        m_currMaggot.currMouseY = 0;
      }
    }
  }
    
  
  
  /*************************************************************************
  * Custom drawing for task
  *************************************************************************/
  protected void drawTask()
  {
    if (m_numMaggotsShown < NUM_MAGGOTS_TOTAL && 
          (random(0,1) < 0.1f))
    {
      // Spawn a new maggot somewhere in the meat area
      int xoffset = 40;
      int x = PApplet.parseInt(random(PORK_X + xoffset, PORK_X + m_pork.width - xoffset));
      int y = PApplet.parseInt(random(PORK_Y, PORK_Y + m_pork.height));
      
      m_maggotsInPlay.add(new Maggot(x,y));
      m_numMaggotsShown++;
    }
    
    image(m_pork,PORK_X,PORK_Y);
    
    for (int i=0; i < m_maggotsInPlay.size(); i++)
    {
      Maggot m = (Maggot)m_maggotsInPlay.get(i);
      m.draw();
    }
  }
}

//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////


/***************************************************************************
 * CookingTaskBiscuit : Shake weevils out and then stomp them
 ***************************************************************************/
class CookingTaskBiscuit extends CookingTask
{
  /*************************************************************************
   * Weevil : those pesky bugs in the biscuits
   *************************************************************************/
   class Weevil
   {
     protected int m_x, m_y;
     protected PImage m_img, m_imgFlip;
     protected boolean m_falling;
     protected boolean m_flip;
     protected boolean m_dead;
     
     protected static final int FALL_RATE = 4;
     protected static final int WALK_RATE = 3;
     
     public Weevil(int x, int y)
     {
       m_x = x;
       m_y = y;
       m_img = loadImage("weevil.png");
       m_imgFlip = loadImage("weevil-flip.png");
       m_falling = true;
       m_flip = random(0,1) < 0.5f ? true : false;
       m_dead = false;
     }
     
     public int getX() { return m_x; }
     public int getY() { return m_y; }
     public boolean falling() { return m_falling; }
     public void kill() { m_dead = true; }
     public boolean dead() { return m_dead; }
     
     public boolean hitTest(int x, int y)
     {
       return (x >= m_x && x <= m_x + m_img.width &&
               y >= m_y && y <= m_y + m_img.height);
     }
     
     public void draw()
     {
       if (m_dead) return;
       
       // Move first
       
       if (m_falling)
       {
         m_y += FALL_RATE;
         if (m_y >= 380)
         {
           m_y = 380;
           m_falling = false;
         }
       }
       else // walking back and forth
       {
         m_x += m_flip ? WALK_RATE : -WALK_RATE;
         if (m_x < 60)
        {
          m_x = 60;
          m_flip = !m_flip;
        } 
        else if (m_x > 570)
        {
          m_x = 570;
          m_flip = !m_flip;
        }
       }
       
       // Then draw
       if (m_flip)
       {
         image(m_imgFlip, m_x, m_y);
       }
       else
       {
         image(m_img, m_x, m_y);
       }
     }
     
   }
   
   /*************************************************************************
   * Biscuit : Shake it baby!
   *************************************************************************/
   class Biscuit
   {
     protected int m_x, m_y;
     protected int m_mouseDownDX, m_mouseDownDY;
     protected boolean m_dragging;
     protected PImage m_img;
     
     protected static final int LIMITS = 30;
     
     public Biscuit(int x, int y)
     {
       m_x = x;
       m_y = y;
       m_dragging = false;
       m_img = loadImage("crackers.png");
     }
     
     public int getX() { return m_x; }
     public int getY() { return m_y; }
     public boolean dragging() { return m_dragging; }
     
     public boolean hitTest(int x, int y)
     {
       return (x >= m_x && x <= m_x + m_img.width &&
               y >= m_y && y <= m_y + m_img.height);
     }
     
     public void handleMousePress(int x, int y)
     {
       if (!hitTest(x,y)) return;
       
       m_dragging = true;
       
       m_mouseDownDX = m_x - x;
       m_mouseDownDY = m_y - y;
     }
     
     public void handleMouseDrag(int x, int y)
     {
       if (!m_dragging) return;
       
       // don't change y
       
       m_x = x + m_mouseDownDX;
       m_x = max(LIMITS, m_x);
       m_x = min(m_x, windowW - LIMITS - m_img.width);
     }
     
     public void handleMouseRelease(int x, int y)
     {
       //if (!hitTest(x,y)) return;
       
       m_dragging = false;
     }
     
     public void draw()
     {
       image(m_img, m_x, m_y);
     }
   }
  
  ////////////////////////////////////////////
  
  protected Biscuit m_biscuit;
  protected ArrayList m_weevils;
  
  protected int m_numWeevilsMade;
  protected int m_numWeevilsKilled;
  
  protected static final int TIME_ALLOWED = 25;
  protected static final int NUM_WEEVILS  = 45;
  protected static final int BISCUIT_X    = windowW/2;
  protected static final int BISCUIT_Y    = 100;
  
  
  /*************************************************************************
   * CookingTaskBiscuit constructor
   *************************************************************************/
  public CookingTaskBiscuit()
  {
    super("Shake out the weevils from the\nsea tack and then stomp 'em out.", frameRate * 4, frameRate * TIME_ALLOWED);
  }
  
  
  /*************************************************************************
  * Handle mouse ups and downs
  *************************************************************************/
  public void handleMousePress(int x, int y)
  {
    if (m_biscuit != null)
    {
      m_biscuit.handleMousePress(x,y);
    }
  }
  
  
  /*************************************************************************
  * Handle mouse ups and downs
  *************************************************************************/
  public void handleMouseDrag(int x, int y)
  {
    if (m_biscuit != null)
    {
      m_biscuit.handleMouseDrag(x,y);
      
      // Sometimes shake out some weevils
      if (m_numWeevilsMade < NUM_WEEVILS && m_biscuit.dragging() && random(0,1) < 0.1f)
      {
        m_weevils.add(new Weevil(m_biscuit.getX() + 20, m_biscuit.getY()+30));
        
        m_numWeevilsMade++;
        if (m_numWeevilsMade >= NUM_WEEVILS)
        {
          m_biscuit = null;
        }
      }
    }
  }
  
  
  /*************************************************************************
  * Handle mouse ups and downs
  *************************************************************************/
  public void handleMouseRelease(int x, int y)
  {
    if (m_biscuit != null)
    {
      m_biscuit.handleMouseRelease(x,y);
    }
    
    // See if we hit any weevils and stomp 'em if we do!
    for (int i= m_weevils.size()-1; i >= 0; i--)
    {
      Weevil w = (Weevil)m_weevils.get(i);
      if (!w.dead() && !w.falling() && w.hitTest(x,y))
      {
        w.kill();
        m_numWeevilsKilled++;
        
        if (m_numWeevilsKilled >= NUM_WEEVILS)
        {
          doneTask();
        }
        
        // One kill per click
        break;
      }
    }
  }
  
  
  /*************************************************************************
  * Activating the scene will cause it to start drawing and the timer to
  * start counting down
  *************************************************************************/
  public void activate()
  {
    m_biscuit = new Biscuit(BISCUIT_X, BISCUIT_Y);
    m_weevils = new ArrayList();
    m_numWeevilsMade = 0;
    m_numWeevilsKilled = 0;
    
    super.activate();
  }
  
  
  /*************************************************************************
  * Custom drawing for task
  *************************************************************************/
  protected void drawTask()
  {
    if (m_biscuit != null)
    {
      m_biscuit.draw();
    }
    
    for (int i=0; i < m_weevils.size(); i++)
    {
      Weevil w = (Weevil)m_weevils.get(i);
      w.draw();
    }
    
  }
}





/////
// Second set of cooking tasks for the game (namely, the blowfish)
////



/***************************************************************************
 * CookingTaskBlowfish : choose where to cut blowfish open
 ***************************************************************************/
class CookingTaskBlowfish extends CookingTask
{
  
  /*************************************************************************
   * CutArea : one of a few choices of where to cut the fish first
   *************************************************************************/
  class CutArea
  {
    protected int m_x, m_y;
    protected int m_radius;
    protected boolean m_poisonous;
    
    public CutArea(int x, int y, int r, boolean poison)
    {
      m_x = x;
      m_y = y;
      m_radius = r;
      m_poisonous = poison;
    }
    
    public boolean poisonous() { return m_poisonous; }
    
    public boolean hitTest(int x, int y)
    {
      return dist(x,y, m_x, m_y) < m_radius;
    }
    
    public void draw()
    {
      stroke(255,0,0);
      noFill();
      
      ellipse(m_x, m_y, 2*m_radius, 2*m_radius);
      
      noStroke();
      fill(0);
    }
  }
  
  
  protected ArrayList m_cutAreas;
  protected PImage m_blowfish;
  
  protected static final int TIME_ALLOWED = 3;
  protected static final int BLOWFISH_X = 240;
  protected static final int BLOWFISH_Y = 230;
  
  
  /*************************************************************************
   * CookingTaskBlowfish constructor
   *************************************************************************/
  public CookingTaskBlowfish()
  {
    super("Choose where to cut the blowfish.", frameRate * 2, frameRate * TIME_ALLOWED);
    m_blowfish = loadImage("blowfish.png");
  }
  
  
  /*************************************************************************
  * Handle mouse down by choosing a certain area...
  *************************************************************************/
  public void handleMousePress(int x, int y)
  {
    for (int i=0; i < m_cutAreas.size(); i++)
    {
      CutArea ca = (CutArea)m_cutAreas.get(i);
      if (ca.hitTest(x,y))
      {
        if (ca.poisonous())
        {
          failedTask();
        }
        else
        {
          doneTask();
        }
        break;
      }
    }
  }
  
  
  /*************************************************************************
  * Activating the scene will cause it to start drawing and the timer to
  * start counting down
  *************************************************************************/
  public void activate()
  {
    m_cutAreas = new ArrayList();
    
    m_cutAreas.add(new CutArea(BLOWFISH_X + 290, BLOWFISH_Y + 110, 25, false));
    m_cutAreas.add(new CutArea(BLOWFISH_X + 225, BLOWFISH_Y + 35, 15, false));
    m_cutAreas.add(new CutArea(BLOWFISH_X + 230, BLOWFISH_Y + 120, 15, false));
    m_cutAreas.add(new CutArea(BLOWFISH_X + 170, BLOWFISH_Y + 100, 35, true));
    m_cutAreas.add(new CutArea(BLOWFISH_X + 100, BLOWFISH_Y + 100, 20, true));
    
    super.activate();
  }
  
  
  /*************************************************************************
  * Custom drawing for task
  *************************************************************************/
  protected void drawTask()
  {
    image(m_blowfish, BLOWFISH_X, BLOWFISH_Y);
    
    for (int i=0; i < m_cutAreas.size(); i++)
    {
      CutArea ca = (CutArea)m_cutAreas.get(i);
      ca.draw();
    }
  }
}
/***************************************************************************
 * FadeScene : type of scene that is just a fade to black, dialog on black,
 *             and fade back to the next scene
 ***************************************************************************/
  class FadeScene extends StaticScene
  {
    protected StaticScene m_sceneFrom;
    protected StaticScene m_sceneTo;
    protected boolean     m_fadingIn;
    protected boolean     m_fadingOut;
    protected int         m_fadeCounter;
    
    protected static final int TIME_TO_FADE = 60;
    
    
    /*************************************************************************
    * FadeScene constructor
    *************************************************************************/
    public FadeScene(StaticScene sceneFrom, StaticScene sceneTo)
    {
      super(null);
      
      m_sceneFrom = sceneFrom;
      m_sceneTo = sceneTo;

      m_fadingIn = m_fadingOut = false;
      
      m_backgroundImg = createImage(windowW, windowH, RGB);
      m_backgroundImg.loadPixels();
      for (int i = 0; i < m_backgroundImg.pixels.length; i++)
      {
        m_backgroundImg.pixels[i] = color(0) ;
      }
      m_backgroundImg.updatePixels();
    }
    
    
    /*************************************************************************
    * Activating the scene will cause it to start drawing
    *************************************************************************/
    public void activate()
    {
      m_fadingIn = true;      
      super.activate();
    }
    
    
    /*************************************************************************
    * Override so that if the dialog has been finished, we just fade back into
    * the second scene before totally deactivating this scene
    *************************************************************************/
    protected void deactivate()
    {
      // In this case, we are actually just done dialog
      if (!m_fadingIn && !m_fadingOut && m_finishedDialog)
      {
        m_fadingOut = true;
        if (m_sceneTo == null)
        {
          deactivate();
        }
      }
      
      // But in this case we are really, really done
      else if (m_fadingOut)
      {
        m_fadingIn = m_fadingOut = false;
        super.deactivate();
      }
    }
    
    
    /*************************************************************************
    * Draw
    *************************************************************************/
    public void draw()
    {
      // Don't draw if not active
      if (!isActive())
      {
        return;
      }
      
      
      if (m_fadingIn)
      {
        float alphaForThem = ((float)m_fadeCounter / TIME_TO_FADE) * 255;
        
        tint(255,(int)(255-alphaForThem));
        image(m_sceneFrom.m_backgroundImg,0,0);
        
        tint(255,(int)(alphaForThem));
        image(m_backgroundImg,0,0);
        
        tint(255,255);
        
        m_fadeCounter++;
        if (m_fadeCounter >= TIME_TO_FADE)
        {
          m_fadeCounter = 0;
          m_fadingIn = false;
        }
      }
      
      else if (m_fadingOut)
      {
        float alphaForMe = ((float)m_fadeCounter / TIME_TO_FADE) * 255;
        
        tint(255,(int)(alphaForMe));
        image(m_sceneTo.m_backgroundImg,0,0);
        
        tint(255,(int)(255-alphaForMe));
        image(m_backgroundImg,0,0);
        
        tint(255,255);
        
        m_fadeCounter++;
        if (m_fadeCounter >= TIME_TO_FADE)
        {
          m_fadeCounter = 0;
          deactivate();
        }
        
      }
      
      else // showing dialog
      {
        textAlign(CENTER);
        super.draw();
        textAlign(LEFT);
      }
    }
  }
/***************************************************************************
 * Scene : interface for all scene types
 ***************************************************************************/
 interface Scene
 {
   public void     activate();
   public boolean  isActive();
   public void     draw();
   public void     handleMousePress(int x, int y);
   public void     handleMouseDrag(int x, int y);
   public void     handleMouseRelease(int x, int y);
 }



/***************************************************************************
 * StaticScene : class for scenes that have a static background image
 *               with dialog; use "" as dialog to time how long to show
 *               just the background
 ***************************************************************************/
  class StaticScene implements Scene
  {

   /*************************************************************************
    * Dialog : stores text to show, where to show it, and for how long
    *************************************************************************/
    class Dialog
    {
      String m_text;
      int m_x, m_y;
      int m_time;
      int m_color;
      
      public Dialog(String text, int x, int y, int time, int c)
      {
        m_text = text;
        m_x = x;
        m_y = y;
        m_time = time;
        m_color = c;
      }
    }
    
    
    protected PImage m_backgroundImg;
    protected ArrayList m_dialogs;
    
    protected int m_counter;
    protected int m_currDialogIdx;
    
    protected boolean m_active;
    protected boolean m_finishedDialog;
    
    protected Scene m_nextScene;
    
    
    /*************************************************************************
    * StaticScene constructor
    *************************************************************************/
    public StaticScene(PImage img)
    {
      m_backgroundImg = img;
      m_dialogs = new ArrayList();
      m_counter = m_currDialogIdx = 0;
      m_active = false;
      m_nextScene = null;
      m_finishedDialog = false;
    }
    
    
    /*************************************************************************
    * Add new dialog to appear in the scene
    *************************************************************************/
    public void addDialog(String text, int x, int y, int time, int c)
    {
      m_dialogs.add(new Dialog(text, x, y, time, c));
    }
    
    
    /*************************************************************************
    * What scene should be activated next?
    *************************************************************************/
    public void setNextScene(Scene s)
    {
      m_nextScene = s;
    }
    
    
    /*************************************************************************
    * If we know what the next scene is, activate it now
    *************************************************************************/
    public void activateNextScene()
    {
      if (m_active)
      {
        deactivate();
      }
      
      if (m_nextScene != null)
      {
        m_nextScene.activate();
      }
    }
    
    
    /*************************************************************************
    * Activating the scene will cause it to start drawing
    *************************************************************************/
    public void activate()
    {
      //println("activate: " + this);
      
      m_active = true;
    }
    
    
    /*************************************************************************
    * Scene will stop drawing when deactivated
    *************************************************************************/
    protected void deactivate()
    {
      deactivate(true);
    }
    
    
    /*************************************************************************
    * Scene will stop drawing when deactivated
    *************************************************************************/
    protected void deactivate(boolean activateNextScene)
    {
      //println("deactivate: " + this);
      
      m_active = false;
      
      m_counter = m_currDialogIdx = 0;
      m_finishedDialog = false;
      
      if (activateNextScene)
      {
        activateNextScene();
      }
    }
    
    
    /*************************************************************************
    * Is the scene currently active? It will stop being active once the
    * dialog has finished.
    *************************************************************************/
    public boolean isActive()
    {
      return m_active;
    }
    
    
    /*************************************************************************
    * Override if scenes need to capture these.
    *************************************************************************/    
    public void handleMousePress(int x, int y) {}
    public void handleMouseDrag(int x, int y) {}
    public void handleMouseRelease(int x, int y) {}
    
    
    /*************************************************************************
    * Draw the scene and advance the dialog as necessary
    *************************************************************************/
    public void draw()
    {
      // Don't draw if not active
      if (!isActive() || m_finishedDialog || m_dialogs.isEmpty())
      {
        return;
      }
      
      
      // Draw the background 
      image(m_backgroundImg,0,0);
      
      
      // Handle dialog
      Dialog currDialog = (Dialog)m_dialogs.get(m_currDialogIdx);
      
      if (currDialog.m_time >= 0 && m_counter >= currDialog.m_time) // dialog done
      {
        m_counter = 0;
        m_currDialogIdx++;
        
        if (m_currDialogIdx >= m_dialogs.size())
        {
          m_finishedDialog = true;
          deactivate();
          return;
        }
      }
      
      textFont(dialogFont);
      fill(currDialog.m_color);
      noStroke();
      text(currDialog.m_text, currDialog.m_x, currDialog.m_y);      
      
      m_counter++;
    } 
  }

  static public void main(String args[]) {
    PApplet.main(new String[] { "--bgcolor=#F0F0F0", "PirateCooking" });
  }
}
