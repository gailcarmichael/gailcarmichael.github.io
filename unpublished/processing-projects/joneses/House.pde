/***************************************************************************
 * Class House
 * To be used to represent one of the two houses on screen
 ***************************************************************************/
 
 class House
 {
   private color m_colorRoof;
   private color m_colorWalls;
   private color m_colorDoor;
   
   private int m_houseWidth, m_houseHeight, m_roofHeight;
   
   int m_x, m_y; // from bottom left
   int m_windowX, m_windowY, m_doorX;
   
   int m_doorH, m_doorW;
   
   PImage m_imgWindow;
   
   public House(int houseW, int houseH, int roofH, color roofC, color wallC, color doorC, int x, int y, int windowX, int windowY, int doorX)
   {
     m_houseWidth = houseW;
     m_houseHeight = houseH;
     m_roofHeight = roofH;
     
     m_colorRoof = roofC;
     m_colorWalls = wallC;
     m_colorDoor = doorC;
     
     m_x = x;
     m_y = y;
     
     m_windowX = windowX;
     m_windowY = windowY;
     m_doorX = doorX;
     
     m_doorH = 80;
     m_doorW = 40;
     
     m_imgWindow = loadImage("Window.png");
   }
   
   public void setRoofColor(color roof)
   {
     m_colorRoof = roof;
   }
   
   public float roofDiff(House otherHouse)
   {
     color me = m_colorRoof;
     color other = otherHouse.m_colorRoof;
     
     return dist(((me >> 16)    & 0xFF), ((me >> 8)    & 0xFF), (me    & 0xFF),
                 ((other >> 16) & 0xFF), ((other >> 8) & 0xFF), (other & 0xFF));
   }
   
   public void setWallsColor(color walls)
   {
     m_colorWalls = walls;
   }
   
   public float wallDiff(House otherHouse)
   {
     color me = m_colorWalls;
     color other = otherHouse.m_colorWalls;
     
     return dist(((me >> 16)    & 0xFF), ((me >> 8)    & 0xFF), (me    & 0xFF),
                 ((other >> 16) & 0xFF), ((other >> 8) & 0xFF), (other & 0xFF));
   }
   
   public void setDoorColor(color door)
   {
     m_colorDoor = door;
   }
   
   public void draw()
   {
     // Walls
     stroke(0);
     fill(m_colorWalls);
     rect(m_x, m_y-m_houseHeight, m_houseWidth, m_houseHeight);
     
     // Window
     image(m_imgWindow, m_x+m_windowX, m_y - m_windowY);
     
     // Door
     stroke(0);
     fill(m_colorDoor);
     rect(m_x+m_doorX, m_y - m_doorH, m_doorW, m_doorH);
     
     // Doorknob
     stroke(0,0,0,0);
     fill(0);
     ellipse(m_x+m_doorX+5, m_y-m_doorH/2, 5,5);
     
     // Roof
     stroke(0);
     fill(m_colorRoof);
     triangle(m_x+(m_houseWidth/2),  m_y-m_houseHeight-m_roofHeight,
              m_x-10,                m_y-m_houseHeight,
              m_x+m_houseWidth + 10, m_y-m_houseHeight);
     
   }
 }
