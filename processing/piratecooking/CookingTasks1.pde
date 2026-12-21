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
          (random(0,1) < 0.1))
    {
      // Spawn a new maggot somewhere in the meat area
      int xoffset = 40;
      int x = int(random(PORK_X + xoffset, PORK_X + m_pork.width - xoffset));
      int y = int(random(PORK_Y, PORK_Y + m_pork.height));
      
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
       m_flip = random(0,1) < 0.5 ? true : false;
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
      if (m_numWeevilsMade < NUM_WEEVILS && m_biscuit.dragging() && random(0,1) < 0.1)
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





