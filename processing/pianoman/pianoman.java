import processing.core.*; 
import processing.xml.*; 

import java.util.ArrayList; 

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

public class pianoman extends PApplet {



//////////////////////////////////////////////////////////
// Instructions for Extension:
// - If you just want to add new elements to the existing game (the current elements being
//   the notes and the speed changes), just extend ScrollElement to create your new one,
//   and add it to the Staff's generateElement function.
// - You could also start completely changing the colour of the game by extending Staff
//   and using completely new scrolling elements.  You will probably be able to keep some
//   of the current Staff functions and override just a few, like generateElement and draw.
// - Look for "HOOK" in the code.  These aren't the only places you can override and change,
//   but will give you a good start.

// NOTE: We're actually hoping you guys get really creative and completely change the game
//       using the same mechanics, just by changing the look and the elements.  We're really
//       curious to see what you'll come up with!
//////////////////////////////////////////////////////////


// HOOK: You can extend Staff and rename the type here
Staff staff;
PFont gameOverFont;

public void setup()
{
  size(Config.gameWidth, Config.gameHeight);
  frameRate(Config.frameRate);
  staff = new Staff();
}


public void draw()
{
  background(Config.backgroundColor);

  // if the points bar is empty then the game is over
  if (gameOver())
  {
    gameOverFont = loadFont("Helvetica-20.vlw"); 
    textFont(gameOverFont);
    textAlign(CENTER);
    
    text("Game Over\n\nPress space to restart", Config.gameWidth/2, Config.gameHeight/2);
  } else {
    if (!staff.advance())
    {
      // we have reached the end of this staff
      // you could load a new one, or reload this one and double the speed, etc.
    }

    staff.draw();
  }
}

public boolean gameOver()
{
  return staff.getPointsBar().empty();
}

public void restart()
{
  staff.restart();
}

public void keyPressed()
{
  if (gameOver())
  {
   if (keyCode == 32) //space bar
   {
     restart();
   }
  } else {
    staff.checkAndActKeyPress(key);
  }  
}
static class Config
{
  // HOOK: Feel free to tweak the values for your own purposes.

  public static final int gameWidth = 1000;
  public static final int gameHeight = 475;
  public static final int frameRate = 30;
  public static final int staffHeight = 400;
  
  public static final int backgroundColor = 255;
  
  public static final int initialNumElementsReady = 25;
  public static final int numElementsLeftForRegen = 10;
  public static final int numElementsToRegen = 1;
  
  public static final int initialScrollSpeed = 4;
  public static final int scrollSpeedChangeIncr = 1; // how much to increase speed if using stages

  public static final int timePerStage = 2000; // how long per stages if they are used
  
  public static final int initialElementSpacing = 120;
  
  public static final int speedChangeSpacing = 15;
  
  public static int boundaryX = 150; // This is the xpos of the leftmost boundary that scrolling elements die from hitting
                                     // (see miss() function in ScrollElement)
}
class Note extends ScrollElement
{
  
  // States
  protected final int STATE_IN_PLAY         = 0; // regular state (including if off screen)
  protected final int STATE_FADING_OUT      = 1; // note was correctly hit, so it fades away
  protected final int STATE_HIT_INCORRECTLY = 2; // note was incorrectly hit, so it should die
  protected final int STATE_HIT_BOUNDARY    = 3; // note hit the left boundary, so it should explode
  protected final int STATE_FINISHED        = 4; // note is ready to be removed
  
  protected final int TIME_TO_FADE = 15;
  protected final int TIME_HIT_INCORRECTLY = 10;
  protected final int TIME_HIT_BOUNDARY = 5;
  
  protected final int TEXT_X_OFFSET = -5;
  protected final int TEXT_Y_OFFSET = 50;
  
  protected int m_state;
  protected int m_timeLeftForFade;
  protected int m_timeLeftHitIncorrectly;
  protected int m_timeLeftHitBoundary;
  
  protected PImage noteImage, redNoteImage;
  protected char note;
  protected PFont helperFont;

  public Note(Staff staff, int x, int y, char note)
  {
    super(staff,x,y);
    this.note = note;
    noteImage = loadImage("8th-note.png");
    redNoteImage = loadImage("8th-note-red.png");
    helperFont = loadFont("Helvetica-20.vlw"); 
    
    m_state = STATE_IN_PLAY;
    
    m_timeLeftForFade = 0;
    m_timeLeftHitIncorrectly = 0;
    m_timeLeftHitBoundary = 0;
  }
  
  public boolean isNote() { return true; }
  public boolean isSpeedChange() { return false; }
  
  public char getNote() { return note; }
  
  
  public void advance()
  {
    if (m_state == STATE_IN_PLAY || m_state == STATE_FADING_OUT)
    {
      if (m_x <= Config.boundaryX && m_state != STATE_FADING_OUT)
      {
        hitBoundary();
        return;
      }
      
      m_x -= m_staff.getScrollSpeed();
    }
  }
  
  public void hit()
  {
    super.hit();
    staff.incrementPoints();
    m_state = STATE_FADING_OUT;
    m_timeLeftForFade = TIME_TO_FADE;
  }
  
  public void miss()
  {
    super.miss();
    staff.decrementPoints();
    m_state = STATE_HIT_INCORRECTLY;
    m_timeLeftHitIncorrectly = TIME_HIT_INCORRECTLY;
  }
  
  public void hitBoundary()
  {
    super.hitBoundary();
    staff.decrementPoints();
    m_state = STATE_HIT_BOUNDARY;
    m_timeLeftHitBoundary = TIME_HIT_BOUNDARY;
  }
  
  public boolean removeMe()
  {
    return m_state == STATE_FINISHED;
  }
  
  public boolean inPlay()
  {
    return m_state == STATE_IN_PLAY;
  }
  
  
  public void draw()
  {
    if (offScreen()) { return; }
    
    
    if (m_state == STATE_FADING_OUT)
    {
      m_timeLeftForFade--;
      if (m_timeLeftForFade <= 0)
      {
        m_state = STATE_FINISHED;
      }
      else
      {
        float fade = (m_timeLeftForFade / (float)TIME_TO_FADE) * 255;
        tint(255, (int)fade);
        image(noteImage, m_x, m_y - 20, 50, Config.staffHeight / (m_staff.numberOfLines + m_staff.numberOfSpaces) + 50);
        noTint();
      }
    }
    
    else if (m_state == STATE_HIT_INCORRECTLY)
    {
      m_timeLeftHitIncorrectly--;
      if (m_timeLeftHitIncorrectly <=0)
      {
        m_state = STATE_FINISHED;
      }
      else
      {
        image(redNoteImage, m_x, m_y - 20, 50, Config.staffHeight / (m_staff.numberOfLines + m_staff.numberOfSpaces) + 50);
        
        if (m_staff.showKeyPressHelpers())
        {
          textFont(helperFont); 
          text(note, m_x + TEXT_X_OFFSET, m_y + TEXT_Y_OFFSET);
        }
      }
    }
    
    else if (m_state == STATE_HIT_BOUNDARY)
    {
      m_timeLeftHitBoundary--;
      if (m_timeLeftHitBoundary <=0)
      {
        m_state = STATE_FINISHED;
      }
      else
      {
        image(redNoteImage, m_x, m_y - 20, 50, Config.staffHeight / (m_staff.numberOfLines + m_staff.numberOfSpaces) + 50);
      }
    }
    
    else if (m_state == STATE_FINISHED)
    {
      // do nothing
    }
    
    else if (m_state == STATE_IN_PLAY)
    {
      
      image(noteImage, m_x, m_y - 20, 50, Config.staffHeight / (m_staff.numberOfLines + m_staff.numberOfSpaces) + 50);
      
      if (m_staff.showKeyPressHelpers())
      {
        textFont(helperFont); 
        text(note, m_x + TEXT_X_OFFSET, m_y + TEXT_Y_OFFSET);
      }
    }
  }
}
class PointsBar
{
  protected int m_points;
  protected final int MAX_POINTS = Config.gameWidth - 2*Config.boundaryX;
  
  protected final int m_points_for_hit = 10;
  protected final int m_points_for_miss = 20;
  
  public PointsBar()
  {
    m_points = MAX_POINTS / 2;
  }
  
  /////////////////////////////////////////////////
  
  public void increment()
  {
    m_points += m_points_for_hit;

    if (m_points >= MAX_POINTS)
    {
      // HOOK: this means that the user has maxed out their points and might get a special perk
    }
    
    m_points = min(MAX_POINTS, m_points);
  }
  
  public void decrement()
  {
    m_points -= m_points_for_miss;
    m_points = max(0, m_points);
  }
  
  /////////////////////////////////////////////////
  
  public boolean empty()
  {
    return m_points <= m_points_for_miss;
  }
  
  /////////////////////////////////////////////////
  
  public void draw()
  {
    // stroke(lineColor);
    // strokeWeight(lineWeight);
    noStroke();
    fill(150, 100);
    rect(Config.boundaryX, Config.gameHeight - 90, m_points, 40);
    
    stroke(80);
    noFill();
    rect(Config.boundaryX, Config.gameHeight - 90, MAX_POINTS, 40);
  }
}
// A parent class intended to represent any type of element that can scroll along
// the staff (e.g. notes, speed changes, etc)


// HOOK: Extend this class to create your own scrolling element types
abstract class ScrollElement
{
  protected int m_x, m_y;
  protected boolean m_hit, m_miss, m_dead;
  protected Staff m_staff;
  
  public ScrollElement(Staff staff, int newX, int newY)
  {
    m_staff = staff;
    
    m_x = newX;
    m_y = newY;
    
    m_hit = false;
    m_miss = false;
    m_dead = false;
  }
  
  public int getX() { return m_x; }
  public int getY() { return m_y; }
  
  public void setX(int x) { m_x = x; }
  public void setY(int y) { m_y = y; }
  
  
  // HOOK:
  // Add in these functions with appropriate values even
  // if not using some of them in the new, extended version
  // (that way you can keep everything compiling and just add
  //  your extensions).
  public abstract boolean isNote();
  public abstract boolean isSpeedChange();
  
  
  public boolean offScreen()
  {
    return m_x > Config.gameWidth;
  }
  
  
  public void advance()
  {    
    if (m_x <= Config.boundaryX)
    {
      hitBoundary();
      return;
    }
    
    m_x -= m_staff.getScrollSpeed();
  }
  
 
  
  // HOOK: Override to define when the element is "dead" or otherwise done
  public boolean removeMe()
  {
    return (m_dead || m_miss);
  }
  
  
  // HOOK: Override to define when element is still in play (i.e. can have actions taken against it)
  public boolean inPlay()
  {
    return !(m_dead || m_miss || m_hit);
  }
  
  
  // HOOK: Override in your element to take a specific action when it the player
  //       successfully pressed the correct key associated with this element
  //       (if applicable)
  public void hit()
  {    
    m_hit = true;
    
    // maybe we could hook up a cool animation here
    // or play a sound...
  }
 
 
  // HOOK: Override in your element to take a specific action when it reaches the other
  //       side of the screen
  public void miss()
  {
    m_miss = true;
    
    // maybe we could hook up a cool animation here
    // or increase the game speed...    
  }
  
  
  // HOOK: Override to define what happens when element reaches boundary on screen
  public void hitBoundary()
  {
    m_dead = true;
  }
  
  
  // HOOK: Override to make your custom drawing behaviour
  public void draw()
  {
    // Do nothing
  }
}
class SpeedChange extends ScrollElement
{
 
  protected int m_speedChangeAmt;
  protected float m_speedFactor;
  protected PFont m_helperFont;
  
  public SpeedChange(Staff staff, int x, int y, int oldAmt, int newAmt)
  {
    super(staff,x,y);
    
    m_speedChangeAmt = newAmt;
    m_speedFactor = (float)oldAmt / newAmt;
    
    m_helperFont = loadFont("Helvetica-20.vlw"); 
  }
  
  public boolean isNote() { return false; }
  public boolean isSpeedChange() { return true; }
  
  public int getSpeedChange() { return m_speedChangeAmt; }
  
  // When this element hits the boundary, change the speed of the game
  public void hitBoundary()
  {
    m_staff.setScrollSpeed(m_speedChangeAmt);
    super.hitBoundary();
  }
  
  public void draw()
  {
    int w = 20;
    int h = 20;
    
    fill(0);
    rect(m_x, m_y, w, h);
    textFont(m_helperFont);
    
    if (m_speedFactor > 1) // slower
    {
      textAlign(CENTER);
      text("slower", m_x + w/2, m_y - 10);
      textAlign(LEFT);
    }
    else // faster
    {
      textAlign(CENTER);
      text("faster", m_x + w/2, m_y - 10);
      textAlign(LEFT);
    }
  }
  
}
// This Staff class was created by Gail to support procedurally generated notes.
// The original Staff class was renamed Staff2 (which now extends this class).

// HOOK: Extend this class to change behaviours of the staff. You may even wish
//       to completely change the staff into some other background image, etc.
class Staff
{
  protected final int STATE_STAGE_1 = 0; // show letters on notes
  protected final int STATE_STAGE_2 = 1; // show letters only at left
  protected final int STATE_STAGE_3 = 2; // don't show letters, increase speeds

  protected final int LAST_STATE = STATE_STAGE_3;
  
  protected int m_state;
  protected int m_timeInState;
  
  protected int       m_elementSpacing;
  protected ArrayList m_scrollElements;
  protected int       m_scrollSpeed;
  
  protected SpeedChange m_lastSpeedChange;
  protected PointsBar m_points_bar;
  
  protected long m_numElementsAdded;
  protected int  m_numSpeedChanges;
  protected int  m_speedValueIndex;
  
  protected PFont m_helperFont;
  
  protected final float[] speedValues = {
    Config.initialScrollSpeed, Config.initialScrollSpeed*1.3f, Config.initialScrollSpeed*1.6f, Config.initialScrollSpeed*2.0f
  };
  
  protected char[] noteMap = new char[] {
    'f', 'e', 'd', 'c', 'b', 'a', 'g', 'f', 'e'
  };
  
  protected boolean[] noteOnSpace = new boolean[] {
    false, true, false, true, false, true, false, true, false
  };
  
  protected int[] noteLineOrSpaceIndex = new int[]
  {
    0, 0, 1, 1, 2, 2, 3, 3, 4
  };
  
  public final int barColor = 80;
  public final int lineColor = 0;
  public final int lineWeight = 4;
  
  public final int numberOfLines = 5;
  public final int numberOfSpaces = numberOfLines - 1;
  
  // Music notes on a staff from http://www.free-online-piano-lessons.com/images/StaffGuide.gif
  // ----------------    F
  //                   E
  // ----------------    D
  //                   C
  // ----------------    B
  //                   A
  // ----------------    G
  //                   F
  // ----------------    E
  
  
  /////////////////////////////////////////////////
  
  public Staff()
  {
    initialize();
  }
  
  public void restart()
  {
    initialize();
  }
  
  public void initialize()
  {
    m_scrollElements = new ArrayList();
    
    m_helperFont = loadFont("Helvetica-20.vlw"); 
    
    m_elementSpacing = Config.initialElementSpacing;
    m_scrollSpeed = (int)speedValues[0];
    
    m_numElementsAdded = 0;
    m_numSpeedChanges = 0;
    
    m_speedValueIndex = 0;
    
    m_lastSpeedChange = null;
    
    m_points_bar = new PointsBar();
    
    m_state = STATE_STAGE_1;
    m_timeInState = 0;
    println("STAGE " + ((m_state - STATE_STAGE_1) + 1));
    
    for (int i=0; i < Config.initialNumElementsReady; i++)
      generateScrollElement();
    
  }
  
  /////////////////////////////////////////////////
  
  // HOOK: Override to customize key press helpers
  public boolean showKeyPressHelpers()
  {
    return m_state == STATE_STAGE_1;
  }
  
  /////////////////////////////////////////////////
  
  public int getInterval()
  {
    int interval = Config.staffHeight / numberOfLines;
    interval -= interval/numberOfLines; // offset so that there is some top and bottom padding
    return interval;
  }
  
  /////////////////////////////////////////////////
  
  public int getLineHeight(int lineNum) // lineNum indexed from 0
  {
    return getInterval() * (lineNum+1);
  }
  
  /////////////////////////////////////////////////
  
  public PointsBar getPointsBar()
  {
    return m_points_bar;
  }

  /////////////////////////////////////////////////
  
  public void setScrollSpeed(int newSpeed)
  {
    m_scrollSpeed = newSpeed;
  }
  
  public int getScrollSpeed()
  {
    return m_scrollSpeed;
  }
  
  /////////////////////////////////////////////////
  
  public void setElementSpacing(int newSpace)
  {
    m_elementSpacing = newSpace;
  }
  
  public int getElementSpacing()
  {
    return m_elementSpacing;
  }
  
  /////////////////////////////////////////////////
  
  protected int numElements()
  {
    return m_scrollElements.size();
  }
  
  /////////////////////////////////////////////////
  
  // HOOK: Override to generate scrolling elements in whatever
  //       way you want to
  protected void generateScrollElement()
  {
    // Generate random stuff
    
    boolean madeSpeedChange = false;
    
    
    int prevNoteX;
    if (numElements() == 0)
      prevNoteX = Config.gameWidth - getElementSpacing();
    else
      prevNoteX = ((ScrollElement)m_scrollElements.get(numElements()-1)).getX();
      
    int noteX = prevNoteX + getElementSpacing();
    prevNoteX = noteX;
    
    
    if (m_numElementsAdded % Config.speedChangeSpacing == Config.speedChangeSpacing-1)
    {
      //if (m_numSpeedChanges < speedValues.length || random(1.0) < 0.6)
      {
        int oldSpeed = getScrollSpeed();
        SpeedChange oldChange = lastSpeedChange();
        if (oldChange != null)
        {
          oldSpeed = oldChange.getSpeedChange();
        }
        
        int newSpeed;
        
        m_numSpeedChanges++;
        if (m_numSpeedChanges < speedValues.length)
        {
          // The first few speed changes will increase the speed to get the player used to
          // all of the possibilities
          newSpeed = (int)speedValues[m_speedValueIndex = m_numSpeedChanges];
        }
        else
        {
          // After all speeds have been seen once, we randomly slow down or speed up
          if (m_speedValueIndex <= 0)
          {
            m_speedValueIndex++;
          }
          else if (m_speedValueIndex >= speedValues.length - 1)
          {
            m_speedValueIndex--;
          }
          else
          {
            m_speedValueIndex = random(1) < 0.5f ? m_speedValueIndex + 1 : m_speedValueIndex - 1;
          }
          
          newSpeed = (int)speedValues[m_speedValueIndex];
        }
        
        m_lastSpeedChange = new SpeedChange(this, noteX, getLineHeight(0), oldSpeed, newSpeed);
        m_scrollElements.add(m_lastSpeedChange);
        madeSpeedChange = true;
      }
    }
    
    /// Only do this if we didn't already make a speed change
    else if (!madeSpeedChange)
    {
      int newIdx = PApplet.parseInt(random(0, noteMap.length));

      int noteY;
      int spaceOrLineIdx = noteLineOrSpaceIndex[newIdx];
      if (noteOnSpace[newIdx])
      {
        noteY = getLineHeight(spaceOrLineIdx-1) + 35;
      }
      else
      {
        noteY = getLineHeight(spaceOrLineIdx-1);
      }
      
      m_scrollElements.add(new Note(this, noteX, noteY, noteMap[newIdx]));
    }
      
    m_numElementsAdded++;
  }
 
  /////////////////////////////////////////////////
  
  // HOOK: Override if needed (can probably avoid doing so)
  public boolean advance()
  {
    m_timeInState++;
    
    if (m_state < LAST_STATE && m_timeInState > Config.timePerStage)
    {
      m_state++;
      m_timeInState = 0;
      
      // Increase speeds
      if (m_state == STATE_STAGE_3)
      {
        for (int i=0; i < speedValues.length; i++)
        {
          speedValues[i] += Config.scrollSpeedChangeIncr;
        }
      }
      
      println("STAGE " + (m_state - STATE_STAGE_1 + 1));
    }
    
    
    // Remove any notes that should be removed
    Iterator it = m_scrollElements.iterator();
    int numRemoved = 0;
    while (it.hasNext())
    {
      ScrollElement element = (ScrollElement)it.next();
      if (element.removeMe())
      {
        it.remove();
        numRemoved++;
      }
    }
    
    if (numElements() < Config.numElementsLeftForRegen)
    {
      for (int i=0; i < Config.numElementsToRegen; i++)
      {
        generateScrollElement();
      }
      //println("Regenerated " + Config.numElementsToRegen + " elements.");
    }
    
    // Advance all the scroll elements
    for (int i=0; i < numElements(); i++)
    {
      ((ScrollElement)m_scrollElements.get(i)).advance();
    }
    
    // Return whether there are any notes left
    return numElements() > 0;
  }
  
  /////////////////////////////////////////////////
  
  protected boolean firstElementIsNote()
  {
    return ((ScrollElement)m_scrollElements.get(0)).isNote();
  }
  
  /////////////////////////////////////////////////
  
  protected SpeedChange lastSpeedChange()
  {
    SpeedChange speed = null;
    
//    // Find the first note
//    int idx = numElements()-1;
//    while (idx >= 0)
//    {
//      ScrollElement element = (ScrollElement)m_scrollElements.get(idx);
//            
//      if (element.isSpeedChange() && element.inPlay())
//      {
//        speed = ((SpeedChange)element);
//        break;
//      }
//      idx--;
//    }


    // FASTER
    speed = m_lastSpeedChange;

    
    return speed;
  }
  
  /////////////////////////////////////////////////
  
  protected Note nextNote()
  {
    Note note = null;
    
    // Find the first note
    int idx = 0;
    while (idx < numElements())
    {
      ScrollElement element = (ScrollElement)m_scrollElements.get(idx);
      
      //println(element.isNote() + " " + element.inPlay());
      //if (element.isNote()) println(" (note: " + ((Note)element).getNote() + ")");
      
      if (element.isNote() && element.inPlay() && !element.offScreen())
      {
        note = ((Note)element);
        break;
      }
      idx++;
    }
    
    //println();
    
    return note;
  }
  
  /////////////////////////////////////////////////
  
  // HOOK: Override this method to do custom checking
  //       for key presses
  public void checkAndActKeyPress(char key)
  {
    Note note = nextNote();
    if (note != null && note.getNote() == key)
    {
      // you pushed the right key
      hitCorrectNote();
    }
    else
    {
      // you pushed the wrong key
      hitIncorrectNote();
    }
  }

  /////////////////////////////////////////////////  
  
  // HOOK: Override this method to do custom action when
  //       correct key is pressed
  public void hitCorrectNote()
  {
    nextNote().hit();
  }

  /////////////////////////////////////////////////  
  
  // HOOK: Override this method to do custom action when
  //       incorrect key is pressed
  public void hitIncorrectNote()
  {
    Note nextNote = nextNote();
    if (nextNote != null)
      nextNote.miss();
  }

  /////////////////////////////////////////////////
  
  public void incrementPoints()
  {
    m_points_bar.increment();
  }
  
  public void decrementPoints()
  {
    m_points_bar.decrement();    
  }

  /////////////////////////////////////////////////
  
  public void draw()
  {
    /**********************************
    *****  Draw staff lines************
    **********************************/
    stroke(lineColor);
    strokeWeight(lineWeight);
    fill(lineColor);
    
    for (int i=0;i<numberOfLines;i++)
    {
      int height = getLineHeight(i);
      line(0, height, Config.gameWidth, height);
    }
    
    if (m_state == STATE_STAGE_2)
    {
      fill(255);
      noStroke();
      rect(Config.boundaryX+2, 0, 21, Config.staffHeight);
      
      textFont(m_helperFont);
      textAlign(CENTER);
      fill(60,191,250);
      for (int idx=0; idx < noteLineOrSpaceIndex.length; idx++)
      {
        int noteY;
        int spaceOrLineIdx = noteLineOrSpaceIndex[idx];
        if (noteOnSpace[idx])
        {
          noteY = getLineHeight(spaceOrLineIdx) + 36;
          text(noteMap[idx], Config.boundaryX + 12, noteY);
        }
        else
        {
          noteY = getLineHeight(spaceOrLineIdx) + 3;
          text(noteMap[idx], Config.boundaryX + 12, noteY);
        }
      }
      fill(0);
      stroke(0);
      textAlign(LEFT);
    }
  
    /**********************************
    *****  Draw treble clef ***********
    **********************************/
    PImage clef;
    clef = loadImage("treble-clef.png");
    image(clef, 10, 10, 120, getInterval() * numberOfLines);

    /**********************************
    *****  Draw beginning bar *********
    **********************************/
    stroke(barColor);
    line(Config.boundaryX, getInterval(), Config.boundaryX, Config.staffHeight - getInterval() - 20);    

    /**********************************
    *****  Draw the notes     *********
    **********************************/
    for (int i=0; i < numElements(); i++)
    {
      ((ScrollElement)m_scrollElements.get(i)).draw();
    }
    
    /**********************************
    *****  Draw points bar     *********
    **********************************/
    m_points_bar.draw();
  }
}


class Staff2 extends Staff
{
  private int ticker;
  private ArrayList openNotes;
  private ArrayList playedNotes;
  
  private int[][] notes = new int[][] {
    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0}, // F
    {0, 1, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // E
    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // D
    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // C
    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // B
    {0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // A
    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0}, // G
    {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, // F
    {0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 0, 0, 0, 0, 0} // E
  };
  
  // These values are quite touchy at the moment
  // If you leave the distanceFactor at 100 you can change the scrollSpeed to any multiple of two
  // If you set a custom distance factor you are on your own....
  public float scrollSpeed = 4;
  public int distanceFactor = 100;
  
  public Staff2()
  {
    ticker = 0;
    openNotes = new ArrayList();
    playedNotes = new ArrayList();
  }
  
  public boolean advance()
  {
    /*****************************
    ******* Advance the staff ****
    *****************************/
    ticker += getScrollSpeed();
    
    /*****************************
    * Advance each of its notes **
    *****************************/    
    for (int i=0;i<openNotes.size();i++) { ((Note) openNotes.get(i)).advance(); }
    for (int i=0;i<playedNotes.size();i++) { ((Note) playedNotes.get(i)).advance(); }
    
    /*****************************
    * Look for new notes coming on the board **
    *****************************/        
    int factoredTicker = ticker / distanceFactor;
    if (factoredTicker < notes[0].length)
    {
      if (ticker % distanceFactor == (distanceFactor % scrollSpeed))
      {      
        /*****************************
        * Look on the lines first **
        *****************************/        
        int lineInterval = Config.gameHeight / numberOfLines;
        lineInterval -= lineInterval / numberOfLines; // offset so that there is some top and bottom padding
        
        for (int line=0;line<numberOfLines*2;line += 2)
        {
          if (notes[line][factoredTicker] == 1)
          {
            openNotes.add(new Note(this, Config.gameWidth, lineInterval * (line/2), noteMap[line]));
          }
        }      
        
        /*****************************
        * Then look on the spaces **
        *****************************/        
        int spaceInterval = Config.gameHeight / 6;
        for (int line=1;line<=numberOfSpaces*2;line += 2)
        {
          if (notes[line][factoredTicker] == 1)
          {
            openNotes.add(new Note(this, Config.gameWidth, (spaceInterval * (line/2)) + 35, noteMap[line]));
          }
        }      
        
      }
      return true;
    } else { // This staff is finished, no more notes to display
      return false;
    }
  }
  
  public void draw()
  {
    /**********************************
    *****  Draw staff lines************
    **********************************/
    stroke(lineColor);
    strokeWeight(lineWeight);
    fill(lineColor);
        
    int interval = Config.gameHeight / numberOfLines;
    interval -= interval/numberOfLines; // offset so that there is some top and bottom padding
    
    for (int i=1;i<=numberOfLines;i++)
    {
      int height = interval * i;
      line(0, height, Config.gameWidth, height);
    }
  
    /**********************************
    *****  Draw treble clef ***********
    **********************************/
    PImage clef;
    clef = loadImage("treble-clef.png");
    image(clef, 10, 10, 120, interval * numberOfLines);

    /**********************************
    *****  Draw beginning bar *********
    **********************************/
    stroke(barColor);
    line(Config.boundaryX, interval, Config.boundaryX, Config.gameHeight - interval - 20);    
    
    /**********************************
    *****  Draw notes ************
    **********************************/
    for (int i=0;i<openNotes.size();i++) { ((Note) openNotes.get(i)).draw(); }
    for (int i=0;i<playedNotes.size();i++) { ((Note) playedNotes.get(i)).draw(); }
  }
  
  public void hitCorrectNote()
  {
    if (openNotes.size() == 0) { return; }

    Note note = (Note)openNotes.get(0);
    note.hit();
    playedNotes.add(note);
    
    openNotes.remove(0);
  }
}

  static public void main(String args[]) {
    PApplet.main(new String[] { "--present", "--bgcolor=#666666", "--stop-color=#cccccc", "pianoman" });
  }
}
