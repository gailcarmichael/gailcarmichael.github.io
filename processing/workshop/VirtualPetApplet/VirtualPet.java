import processing.core.*; 
import processing.xml.*; 

import java.applet.*; 
import java.awt.Dimension; 
import java.awt.Frame; 
import java.awt.event.MouseEvent; 
import java.awt.event.KeyEvent; 
import java.awt.event.FocusEvent; 
import java.awt.Image; 
import java.io.*; 
import java.net.*; 
import java.text.*; 
import java.util.*; 
import java.util.zip.*; 
import java.util.regex.*; 

public class VirtualPet extends PApplet {

/////
// Virtual Pet
// (Gail Carmichael)
//
// A little monster on the bottom of the screen follows your mouse
// and watches you by moving its eyes
/////


// Variables
Monster monster;


// Initialize the program
public void setup()
{
  size(500,500);
  background(255);
  
  // Create a monster
  monster = new Monster();
  monster.x = 250;
  monster.y = 400;
}


// What to draw each frame
public void draw()
{
  // Clear the background
  background(255);
  
  // Update the monster's location and draw it
  monster.move();
  monster.draw();
}


// What to do when the mouse moves
public void mouseMoved()
{
  // Tell the monster to head toward the mouse
  monster.headTowardPoint(mouseX, mouseY);
}
class Monster
{
  int x;
  int y;
  
  int headTowardX = -1;
  int headTowardY = -1;
  
  int stopRadius = 25;
  
  int speed = 10;
  
  int bodyRadius = 35;
  
  int eyeRadius = 10;
  int pupilRadius = 3;
  
  int leftEyeXOffset = -5;
  int leftEyeYOffset = -10;
  
  int rightEyeXOffset = 5;
  int rightEyeYOffset = -10;
  
  int mouthHalfWidth = 10;
  int mouthYOffset = 5;
  
  
  // Put the monster's shapes on the screen (call from
  // the main draw() function)
  public void draw()
  {
    stroke(0);
    strokeWeight(3);
    
    fill(240, 10, 0);
    
    ellipse(x, y, bodyRadius, bodyRadius);
    
    // Useful variables for next calculations...
    int leftX = x + leftEyeXOffset;
    int leftY = y + leftEyeYOffset;
    int rightX = x + rightEyeXOffset;
    int rightY = y + rightEyeYOffset;
    
    // Eyes
    fill(255); // white
    ellipse(leftX, leftY, eyeRadius, eyeRadius);
    ellipse(rightX, rightY, eyeRadius, eyeRadius);
    
    // Pupils
    fill(0); // black
    ellipse(leftX, leftY + eyeRadius/2 - 1, pupilRadius, pupilRadius);
    ellipse(rightX, rightY + eyeRadius/2 - 1, pupilRadius, pupilRadius);
    
    // Mouth
    line(x - mouthHalfWidth, y + mouthYOffset,
         x + mouthHalfWidth, y + mouthYOffset);
  }
  
  
  // The main program can tell the monster to go toward this point - 
  // save the info for later when the monster actually moves
  public void headTowardPoint(int pointX, int pointY)
  {
    headTowardX = pointX;
    headTowardY = pointY;
  }
  
  
  // When this is called, move the monster once
  public void move()
  {
    if (headTowardX >= 0 && headTowardY >= 0)
    {
      // If the monster is close to the pointer, it can stop
      if (dist(x, y, headTowardX, headTowardY) > stopRadius)
      {
        float direction = atan2(headTowardY - y, headTowardX - x);
        
        x = x + PApplet.parseInt(speed * cos(direction));
        y = y + PApplet.parseInt(speed * sin(direction));
      }
    }
  }
}
  static public void main(String args[]) {
    PApplet.main(new String[] { "--bgcolor=#F0F0F0", "VirtualPet" });
  }
}
