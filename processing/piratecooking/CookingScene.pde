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
