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
