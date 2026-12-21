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
