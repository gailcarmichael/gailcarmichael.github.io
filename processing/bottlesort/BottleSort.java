import processing.core.*; 
import processing.data.*; 
import processing.event.*; 
import processing.opengl.*; 

import java.util.HashMap; 
import java.util.ArrayList; 
import java.io.File; 
import java.io.BufferedReader; 
import java.io.PrintWriter; 
import java.io.InputStream; 
import java.io.OutputStream; 
import java.io.IOException; 

public class BottleSort extends PApplet {

// The Bottles
Bottle bottle1 = new Bottle(true,  7, 100, 150, 15, 10, 25, color(111,22,22), color(235,246,252), color(232,183,183));
Bottle bottle2 = new Bottle(true,  2, 50, 200, 15, 10, 25, color(37,76,142), color(235,246,252), color(254,255,18));
Bottle bottle3 = new Bottle(true,  8, 200, 75, 15, 20, 10, color(42,77,12), color(235,246,252), color(140,170,115));
Bottle bottle4 = new Bottle(true,  1, 50, 75, 15, 10, 10, color(191,185,173), color(235,246,252), color(234,175,54));
Bottle bottle5 = new Bottle(false, 5, 50, 75, 15, 10, 15, color(227,211,229), color(235,246,252), color(10,100,10,128));
Bottle bottle6 = new Bottle(true,  4, 125, 125, 20, 1, 10, color(45,14,52), color(235,246,252), color(211,179,216));
Bottle bottle7 = new Bottle(true,  6, 75, 50, 15, 10, 10, color(255), color(235,246,252), color(100,0,0));
Bottle bottle8 = new Bottle(false, 3, 50, 200, 15, 10, 15, color(165,79,28), color(235,246,252), -1);
int totalBottleWidth = 700;

// The bottle array
Bottle[] bottles= new Bottle[8];

// Which bottle is held?
Bottle currBottle = null;

// The screen
int windowW = 1000;
int windowH = 800;

// Win message
String winMsg = "";

// The scale
Scale theScale = new Scale(500, 50, color(200));
Bottle bottleOnLeft = null, bottleOnRight = null;

// The sorting array
ArrayList sortedBottles = new ArrayList();
int currDropLocationForSorted = -1;
int startPosYSorted = 235;//225;

// The max y-position of the sorting area
int maxYForSortingArea = 250;

// The current x-position of the red line in sorting area (-1 if none)
int currXForRedLine = -1;

// Variables for spacing the bottles
int dx = 25;
int startPosX = windowW/2-(totalBottleWidth+dx*(bottles.length-2))/2;//50;
int startPosY = windowH-25;//975;



public void setup()
{
  //size(1000, 1000);
  //size(screen.width, screen.height);
  size(windowW,windowH);
  background(255);
  
  // Bottles into array
  bottles[0] = bottle1;
  bottles[1] = bottle2;
  bottles[2] = bottle3;
  bottles[3] = bottle4;
  bottles[4] = bottle5;
  bottles[5] = bottle6;
  bottles[6] = bottle7;
  bottles[7] = bottle8;
  
  
  randomizeBottleArrangement();
  
  
  
  // Initial bottle location setup

  for (int i=0; i < bottles.length; i++)
  {
    if (i>0)
    {
      bottles[i].draw(bottles[i-1].currX + bottles[i-1].w + dx, startPosY);
    }
    else
    {
      bottles[i].draw(startPosX,startPosY);
    }
    bottles[i].setHomePosition(bottles[i].currX, bottles[i].currY);
  }
  
  // Draw the scale
  theScale.draw(width/2 - theScale.w/2, 475+55/*height/2 + 125*/);
} 



public void randomizeBottleArrangement()
{
  // Randomly swap bottles so we have a random
  // starting position every time
  
  int numSwaps = (int)random(100, 1000);
  for (int i=0; i < numSwaps; i++)
  {
    int rand1 = (int)random(0,bottles.length);
    int rand2 = (int)random(0,bottles.length);
    
    Bottle temp = bottles[rand1];
    bottles[rand1] = bottles[rand2];
    bottles[rand2] = temp;
  }
}



public void keyTyped()
{
  // Reset the game if a key is pressed
  background(255);
  sortedBottles = new ArrayList();
  
  currBottle = null;
  bottleOnLeft = bottleOnRight = null;
  
  currXForRedLine = -1;
  theScale.currSide = ' ';
  
  // Initial bottle location setup
  for (int i=0; i < bottles.length; i++)
  {
    if (i>0)
    {
      bottles[i].draw(bottles[i-1].currX + bottles[i-1].w + dx, startPosY);
    }
    else
    {
      bottles[i].draw(startPosX,startPosY);
    }
    bottles[i].setHomePosition(bottles[i].currX, bottles[i].currY);
    bottles[i].isOnRight = false;
    bottles[i].isOnLeft = false;
  }  
  
  randomizeBottleArrangement();
}



public void draw()
{
  background(255);
  
  fill(230);
  rect(5,5,width-10,maxYForSortingArea-5);
  
  if (winMsg.length() > 0 && sortedBottles.size() == bottles.length)
  {
    textAlign(CENTER);
    stroke(0);
    fill(100,0,0);
    textSize(48);
    text(winMsg, width/2, startPosY-100);
  }
  
  theScale.draw(theScale.currX, theScale.currY);
  theScale.drawHeavier(theScale.currSide);
  
  for (int i=0; i < bottles.length; i++)
  {
    if (currBottle != bottles[i])
      bottles[i].draw(bottles[i].currX, bottles[i].currY);
  }
  
  if (currBottle != null)
  {
     currBottle.draw(currBottle.currX, currBottle.currY);
  }
  
  if (currXForRedLine >= 0)
  {
    stroke(255,0,0);
    line(currXForRedLine, 25, currXForRedLine, startPosYSorted);
    stroke(0);
  }
  
  if (sortedBottles.isEmpty())
  {
    stroke(0);
    fill(100,0,0);
    textAlign(CENTER);
    textSize(40);
    text("Put bottles from lightest to heaviest here.", width/2, 100);
    text("Use space under scale to help organize while weighing.", width/2, 150);
  }
}




public void mousePressed()
{
  //for (int i=0; i < bottles.length; i++)
  for (int i=bottles.length-1; i >= 0; i--)
  {
    if (bottles[i].hitTest(mouseX, mouseY))
    {
      currBottle = bottles[i];
      currBottle.setMouseClick(mouseX, mouseY);
      
      if (!sortedBottles.contains(currBottle))
      {
        currBottle.homeX = mouseX - currBottle.clickX;
        currBottle.homeY = mouseY - currBottle.clickY;
      }
      
      currBottle.draw(mouseX - currBottle.clickX, mouseY - currBottle.clickY);
      if (currBottle.isOnLeft) { bottleOnLeft = null; theScale.drawHeavier(' '); }
      if (currBottle.isOnRight) { bottleOnRight = null; theScale.drawHeavier(' '); }
      currBottle.isOnLeft = currBottle.isOnRight = false;
      sortedBottles.remove(currBottle);
      
      break;
    }
    // Didn't hit any bottle, so currBottle is null
    currBottle = null;
  }
}


public void mouseDragged()
{
  if (currBottle != null)
  {
    int x = mouseX - currBottle.clickX;
    if (x < 0) x = 0;
    if (x > width - currBottle.w) x = width - currBottle.w;
    
    int y = mouseY - currBottle.clickY;
    if (y - currBottle.h < 0) y = currBottle.h + currBottle.hLid;
    if (y > height) y = height;
    
    currBottle.draw(x, y);
  }
 
  // Recompute the positions of the sorted bottles
  int x = startPosX;
  for (int i=0; i < sortedBottles.size(); i++)
  {
    Bottle b = (Bottle)sortedBottles.get(i);
    b.currX = x;
    b.currY = startPosYSorted;
    
    x += b.w + dx;
  }
  
  // If we are in the sorting area, we also want to draw a red line to show where the bottle would be dropped
  if (mouseY <= maxYForSortingArea)
  {
    // Find the first bottle we are not completely to the right of
    int i=0;
    int xLimit = startPosX - dx/2;
    for (i=0; i < sortedBottles.size(); i++)
    {
      Bottle b = (Bottle)sortedBottles.get(i);
      if (i==1)
      {
        Bottle bBefore = (Bottle)sortedBottles.get(i-1);
        xLimit = startPosX + bBefore.w + dx + b.w/2;
      }
      else if (i > 1)
      {
        Bottle bBefore = (Bottle)sortedBottles.get(i-1);
        xLimit += bBefore.w/2 + dx + b.w/2;
      }
      
      if (mouseX < xLimit)
      {
        break;
      }
    }
    
    if (i <= 0)
    {
      xLimit = startPosX - dx/2;
    }
    else if (i >= sortedBottles.size())
    {
      Bottle b = (Bottle)sortedBottles.get(i-1);
      if (sortedBottles.size() == 1)
      {
        xLimit = startPosX + b.w + dx/2;
      }
      else
      {
        xLimit += b.w/2 + dx/2;
      }
    }
    else
    {
      Bottle b = (Bottle)sortedBottles.get(i);
      xLimit -= b.w/2 + dx/2;
    }
    
    currDropLocationForSorted = i;
    
    currXForRedLine = xLimit;
  }
  else
  {
    currXForRedLine = -1;
  }
}


public void mouseReleased()
{ 
  char side = theScale.whichSide(mouseX, mouseY);
  //println(side);
  
  currXForRedLine = -1;
  
  // Currently dragging a bottle?
  if (currBottle != null)
  {
    int bottleX = currBottle.clickX;
    int bottleY = currBottle.clickY;
    int bottleW = currBottle.w;
    int bottleH = currBottle.h;
    
    // Swap positions with the first bottle so the current one appears on top
    int currIdx;
    for (currIdx=0; currIdx < bottles.length; currIdx++)
    {
      if (currBottle == bottles[currIdx])
        break;
    }

    for ( ; currIdx < bottles.length-1; currIdx++)
    {
      bottles[currIdx] = bottles[currIdx+1];
    }
    bottles[bottles.length-1] = currBottle;
    


    // Check if we have dropped the bottle onto the scale
    if (theScale.hitTest(mouseX, mouseY, bottleX, bottleY, bottleW, bottleH))
    {
      // Is there already a bottle there? If so, snap back to home
      if ((side=='l' && bottleOnLeft != null) ||
          (side=='r' && bottleOnRight != null))
      {
        currBottle.draw(currBottle.homeX, currBottle.homeY);
      }

      // If no bottle already on scale, can drop it into the scale
      else
      { 
        currBottle.drawOnScale(theScale, side);
        
        if (side == 'l')
        {
          bottleOnLeft = currBottle;
          currBottle.isOnLeft = true;
          currBottle.isOnRight = false;
        }
        if (side == 'r')
        {
          bottleOnRight = currBottle;
          currBottle.isOnLeft = false;
          currBottle.isOnRight = true;
        }
        
        // Check which bottle is heavier and light that side
        if (bottleOnLeft != null && bottleOnRight != null)
        {
          if (bottleOnLeft.weight < bottleOnRight.weight)
          {
            theScale.drawHeavier('r');
          }
          else
          {
            theScale.drawHeavier('l');
          }
        }
      }
    }
    else // did not release bottle over scale
    {
      
      
      // Update variables about bottles on scales if needed
      if (currBottle.isOnLeft)
      {
        currBottle.isOnLeft = false;
        bottleOnLeft = null;
        theScale.currSide = ' ';
      }
      else if (currBottle.isOnRight)
      {
        currBottle.isOnRight = false;
        bottleOnRight = null;
        theScale.currSide = ' ';
      }
     
    
      // Check if we are trying to put the bottle in sorted order at the top
      if (mouseY <= maxYForSortingArea)
      {       
        // Insert before the index saved for sorting
        if (currDropLocationForSorted < 0)
        {
          sortedBottles.add(0, currBottle);
        }
        else
        {
          sortedBottles.add(currDropLocationForSorted, currBottle);
        }
        
       
        // Check if the current sorted order is complete and correct
        if (sortedBottles.size() == bottles.length)
        {
          boolean correct = false;
          for (int i=1; i < sortedBottles.size(); i++)
          {
            Bottle b1 = (Bottle)sortedBottles.get(i-1);
            Bottle b2 = (Bottle)sortedBottles.get(i);
            if (b1.weight > b2.weight)
            {
              break;
            }
            if (i == sortedBottles.size()-1)
            {
              correct = true;
            }
          }
          
          if (correct)
          {
            winMsg = "Congratulations! It's sorted correctly!";
          }
          else
          {
            winMsg = "Sorry, not sorted correctly yet.";
          }
        }
      }
      
      // Update the current locations of all the sorted bottles
      int x = startPosX;
      for (int i=0; i < sortedBottles.size(); i++)
      {
        Bottle b = (Bottle)sortedBottles.get(i);
        b.currX = x;
        b.currY = startPosYSorted;
        
        x += b.w + dx;
      }
      
    }
    
    //////////// AND FINALLY, make currBottle null
    currBottle = null;
  }
  
  else // currBottle is null
  {
    // Make sure the scale still shows which item is heavier
    if (bottleOnLeft != null && bottleOnRight != null)
    {
      if (bottleOnLeft.weight < bottleOnRight.weight)
      {
        theScale.drawHeavier('r');
      }
      else
      {
        theScale.drawHeavier('l');
      }
    }
    else
    {
      theScale.drawHeavier(' ');
    }
  }
}
class Bottle
{

  int w, h, hLid;
  int lidShift, labelShift;
  int c, cLid, cLabel;
  int weight;
  
  boolean isOnRight, isOnLeft;
  
  int homeX, homeY;
  int currX, currY;
  int clickX, clickY;

  boolean rectangular;

  public Bottle(boolean isRect, int newweight, int neww, int newh, int newhLid, int newlidShift, int newlabelShift, int newc, int newcLid, int newcLabel)
  {
    rectangular = isRect;
    weight = newweight;
    w=neww;
    h=newh;
    hLid=newhLid;
    lidShift=newlidShift;
    labelShift=newlabelShift;
    c=newc;
    cLid=newcLid;
    cLabel=newcLabel;

    homeX=homeY=currX=currY=clickX=clickY=-1;
  }
  
  public void setHomePosition(int x, int y)
  {
    homeX=x;
    homeY=y;
  }

  public void draw(int xPos, int yPos)
  {
    currX = xPos;
    currY = yPos;
    
    if (rectangular)
    {
      drawRectangularBottle(xPos, yPos);
    }
    else
    {
      drawOblongBottle(xPos, yPos);
    }

  }
  
  
  // Draw bottle to appear on correct side of scale
  public void drawOnScale(Scale theScale, char side)
  {
    int x = theScale.midXOfSide(side) - w/2;
    int y = theScale.midYOfSide(side);
    
    draw(x,y);
  }

  // Generic bottle, where xPos yPos is the bottom left corner of the bottle's bounding box
  protected void drawRectangularBottle(int xPos, int yPos)
  {
    // lid
    if (lidShift > 0)
    {
      fill(cLid);
      rect(xPos+lidShift, yPos-h-hLid, w-(2*lidShift), hLid);
    }

    // bottle
    fill(c);
    rect(xPos, yPos-h, w, h);

    if (labelShift > 0 && cLabel != -1)
    {
      // label
      fill(cLabel);
      rect(xPos, yPos-h+labelShift, w, h-(2*labelShift));
    }
  }
  
  // Oblong bottle, where xPos yPos is the bottom left corner of the bottle's bounding box
  protected void drawOblongBottle(int xPos, int yPos)
  {
    // lid
    if (lidShift > 0)
    {
      fill(cLid);
      rect(xPos+lidShift, yPos-h-hLid, w-(2*lidShift), hLid);
    }

    // bottle
    fill(c);
    ellipseMode(CORNER);
    ellipse(xPos, yPos-h, w, h);
    ellipseMode(CENTER);

    if (labelShift > 0 && cLabel != -1)
    {
      // label
      fill(cLabel);
      rect(xPos+labelShift, yPos-h+labelShift, w-(2*labelShift), h-(2*labelShift));
    }
  }
  
  // Check whether the given coordinate is within the bounding box of the bottle
  public boolean hitTest(int x, int y)
  {
  
    int totalX = w;
    int totalY = h + hLid;
    
    int startX = currX;
    int endX = currX + totalX;
    
    int startY = currY - totalY;
    int endY = currY;
    
    if (x >= startX && x <= endX &&
        y >= startY && y <= endY)
    {
      return true;
    }
    else
    {
      return false;    
    }
  }
  
  
  // Set the x/y where the mouse was clicked relative to the bottom left corner
  public void setMouseClick(int x, int y)
  {
    clickX = x-currX;
    clickY = y-currY;
  }
}




class Scale
{
  int w,h;
  int c;
  int currX, currY;
  char currSide;
  int topPart, offset;
  int leeway;
  
  public Scale(int newW, int newH, int newC)
  {
    currX = currY = -1;
    currSide = ' ';
    
    w = newW;
    h = newH;
    c = newC;
    
    topPart = 10;
    offset = 25;
    leeway = 0;//30;
  }
  
  // Draw with x,y in the bottom left corner of the scale
  public void draw(int x, int y)
  {
    currX=x;
    currY=y;

    fill(c);
    rect(x, y-h+topPart, w, h-topPart);
    rect(x+offset, y-h, (w-(3*offset))/2, topPart);
    rect(x + (2*offset) + ((w-(3*offset))/2), y-h, (w-(3*offset))/2, topPart);
    
    PFont font = loadFont("BerlinSansFB-Reg-48.vlw");
    textFont(font);
    fill(0);
    textAlign(CENTER);
    text("heavier-o-meter", currX + w/2, currY - 2);
  }
  
  // Draw with one side of the scale lit up to show which item is heavier
  // Arg side must be l or r
  public void drawHeavier(char side)
  {
    currSide = side;
    fill(c);
    rect(currX, currY-h+topPart, w, h-topPart);
    PFont font = loadFont("BerlinSansFB-Reg-48.vlw");
    textFont(font);
    fill(0);
    textAlign(CENTER);
    text("heavier-o-meter", currX + w/2, currY - 2);
    
    
    if (side == 'l' || side == 'L')
    {
      fill(250,0,0);
      rect(currX+offset, currY-h, (w-(3*offset))/2, topPart);
      
      fill(c);
      rect(currX + (2*offset) + ((w-(3*offset))/2), currY-h, (w-(3*offset))/2, topPart);
    }
    else if (side == 'r' || side == 'R')
    { 
      fill(c);
      rect(currX+offset, currY-h, (w-(3*offset))/2, topPart);
      
      fill(250,0,0);
      rect(currX + (2*offset) + ((w-(3*offset))/2), currY-h, (w-(3*offset))/2, topPart);
    }
    else
    {
      fill(c);
      rect(currX+offset, currY-h, (w-(3*offset))/2, topPart);
      
      fill(c);
      rect(currX + (2*offset) + ((w-(3*offset))/2), currY-h, (w-(3*offset))/2, topPart);
    }
  }
  
  public boolean hitTest(int x, int y, int bottleClickX, int bottleClickY, int bottleW, int bottleH)
  {
    int leftOfBottle = bottleClickX;
    int rightOfBottle = bottleW - leftOfBottle;
    
    int aboveBottle = abs(bottleClickY);
    int belowBottle = bottleH - aboveBottle;
    
    
    int startX = currX - rightOfBottle - leeway;
    int endX = currX + w + leftOfBottle + leeway;
    
    //int startY = currY - h /*- aboveBottle*/ - 200 - leeway;
    int startY = currY - h - (200+35);
    int endY = currY + belowBottle + leeway;
    
    if (x >= startX && x <= endX &&
        y >= startY && y <= endY)
    {
      return true;
    }
    else
    {
      return false;    
    }
  }
  
  // Which side is the mouse closer to?
  public char whichSide(int x, int y)
  {
    if (x <= currX + w/2)
      return 'l';
    else
      return 'r';
  }
  
  
  // Return the x coordinate of the midpoint of a particular side of the scale
  public int midXOfSide(char side)
  {
    
    //rect(x+offset, y-h, (w-(3*offset))/2, topPart);
    //rect(x + (2*offset) + ((w-(3*offset))/2), y-h, (w-(3*offset))/2, topPart);
    
    if (side == 'l')
    {
      return currX + offset + (w-(3*offset))/4;
    }
    else
    {
      return currX + offset + (w-(3*offset))/2 + offset + (w-(3*offset))/4;
    }
  }
  
  // Return the y coordinate of the midpoint of a particular side of the scale
  public int midYOfSide(char side)
  {
    // The side doesn't matter for y-coordinate
    return currY - (h);
  }
  
  
}
  static public void main(String[] passedArgs) {
    String[] appletArgs = new String[] { "--full-screen", "--bgcolor=#666666", "--stop-color=#cccccc", "BottleSort" };
    if (passedArgs != null) {
      PApplet.main(concat(appletArgs, passedArgs));
    } else {
      PApplet.main(appletArgs);
    }
  }
}
