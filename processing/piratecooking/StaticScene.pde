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
      color m_color;
      
      public Dialog(String text, int x, int y, int time, color c)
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
    public void addDialog(String text, int x, int y, int time, color c)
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
