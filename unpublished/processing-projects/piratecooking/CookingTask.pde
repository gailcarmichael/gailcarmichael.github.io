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
   
   protected static final color TIME_BAR_FILL = 255;   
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
