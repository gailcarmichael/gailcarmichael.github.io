/***************************************************************************
 * Class Item
 * Can represent any item that can be added to the screen.
 ***************************************************************************/
 
 class Item
 {
   PImage m_img;
   int m_x, m_y;
   
   boolean m_active;
   
   public Item(String file, int x, int y)
   {
     m_img = loadImage(file);
     m_x = x;
     m_y = y;
     
     m_active = false;
   }
   
   public void activate() { m_active = true; }
   public void deactivate() { m_active = false; }
   public void toggle() { if (active()) deactivate(); else activate(); }
   public boolean active() { return m_active; }
   
   public void draw()
   {
     if (active())
     {
       image(m_img, m_x, m_y);
     }
   }
 }
