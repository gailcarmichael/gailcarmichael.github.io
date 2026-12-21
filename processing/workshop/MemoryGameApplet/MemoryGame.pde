/////
// Memory Game
// (Gail Carmichael)
//
// Players have to remember a sequence of shapes to click on
/////


// Variables

ArrayList<Shape> shapeList;
ArrayList<Shape> memorySequenceList;

boolean gameOver = false;

int maxSequenceLength = 50;
int numFramesBetweenItems = 30 * 1;
int numFramesToShowItem = 30 * 1;

int currentSequenceItem;
int currentClickedItem;
int currentSequenceLength;
boolean showingSequence;

int numFramesSinceLastItem;
int numFramesShowingItem;
boolean showingItem;

PFont font;
String currentTextStatus;

// Initialize the program
void setup()
{
  size(500,600);
  background(255);
  frameRate(30);
  
  font = loadFont("CharcoalCY-48.vlw");
  textFont(font);
  
  
  // Create the game's shapes
  
  shapeList = new ArrayList<Shape>();
  
  // Row 1
  shapeList.add(new Shape(100, 100, color(255,139,0)));
  shapeList.add(new Shape(250, 100, color(11,73,216)));
  shapeList.add(new Shape(400, 100, color(0,214,160)));
  
  // Row 2
  shapeList.add(new Shape(100, 250, color(0,132,99)));
  shapeList.add(new Shape(250, 250, color(158,86,0)));
  shapeList.add(new Shape(400, 250, color(195,212,249)));
  
  // Row 3
  shapeList.add(new Shape(100, 400, color(114,155,249)));
  shapeList.add(new Shape(250, 400, color(107,249,213)));
  shapeList.add(new Shape(400, 400, color(186,124,50)));
  
  
  // Set up the memory sequence list
  memorySequenceList = new ArrayList<Shape>();
  for (int sequenceNum=0; sequenceNum < maxSequenceLength; sequenceNum++)
  {
    memorySequenceList.add(shapeList.get((int)random(shapeList.size())));
  }
  
  
  // Set up the game to show the sequence first, then wait for
  // the player to click the shapes
  
  showingSequence = true;
  currentSequenceItem = 0;
  currentSequenceLength = 2;
  
  numFramesSinceLastItem = 0;
  numFramesShowingItem = 0;
  showingItem = false;
}


// What to draw each frame
void draw()
{
  // Clear the background
  background(255);
  
  // Update the game's state
  updateGameState();
  
  // Draw the shapes
  for (int shapeNum=0; shapeNum < shapeList.size(); shapeNum++)
  {
    Shape shape = shapeList.get(shapeNum);
    shape.draw();
  }
  
  // Add any statuses to the screen
  textAlign(CENTER);
  fill(0);
  text(currentTextStatus, width/2, height - 60);
}


// Handle user clicks
void mouseClicked()
{
  if (gameOver) return;
  
  // We only want to handle clicks if we're done seeing the sequence
  if (!showingSequence)
  {
    // Find the shape the user clicked on
    Shape clickedShape = null;
    for (int shapeNum=0; shapeNum < shapeList.size(); shapeNum++)
    {
      if (shapeList.get(shapeNum).wasClicked(mouseX, mouseY))
      {
        currentClickedItem = shapeNum;
        showingItem = true;
        numFramesShowingItem = 0;
      }
    }
    
    if (checkUserAnswer())
    {
      currentSequenceItem++;
    }
    else
    {
      currentTextStatus = "Oops! Game over!";
      gameOver = true;
      
      showingItem = false;
      
      for (int shapeNum=0; shapeNum < shapeList.size(); shapeNum++)
      {
        shapeList.get(shapeNum).litUp = true;
      }
    }
  }
}


// Check whether the user has made a mistake yet
boolean checkUserAnswer()
{
  Shape clickedShape = shapeList.get(currentClickedItem);
  Shape nextInSequence = memorySequenceList.get(currentSequenceItem);
  
  return (clickedShape == nextInSequence);
}


// Check whether the user has reached the end of the sequence
boolean hasUserReachedEndOfSequence()
{
  return currentSequenceItem >= currentSequenceLength;
}


// See what needs to be updated - call this every frame
void updateGameState()
{
  if (gameOver) return;
  
  if (showingSequence)
  {
    currentTextStatus = "Memorize this...";
    if (showingItem)
    {
      // We are showing an item...  
      
      // First update how many frames we've seen so far, and see
      // if we are done showing the item yet
      
      numFramesShowingItem++;
      if (numFramesShowingItem <= numFramesToShowItem)
      {
        // Grab the current shape and find it in the list to 
        // turn it on
        
        Shape turnedOnShape = memorySequenceList.get(currentSequenceItem);
        
        for (int shapeNum=0; shapeNum < shapeList.size(); shapeNum++)
        {
          Shape currentShape = shapeList.get(shapeNum);
          if (currentShape == turnedOnShape)
          {
            currentShape.litUp = true;
          }
          else
          {
            currentShape.litUp = false;
          }
        }
      }
      else
      {
        // Time to move on to the 'between items' mode
        // (so long as we're not already done)
        
        currentSequenceItem++;
        if (currentSequenceItem < currentSequenceLength)
        {
          // Change modes
          
          numFramesShowingItem = 0;
          showingItem = false;
          
          // Turn off all the shapes
          for (int shapeNum=0; shapeNum < shapeList.size(); shapeNum++)
          {
            shapeList.get(shapeNum).litUp = false;
          }
        }
        else
        {
          // We're totally done and need to move into user control
          
          showingSequence = false;
          showingItem = false;
          currentSequenceItem = 0;
          
          // Turn off all the shapes
          for (int shapeNum=0; shapeNum < shapeList.size(); shapeNum++)
          {
            shapeList.get(shapeNum).litUp = false;
          }
        }
      }
    }
    else
    {
      // We are in between items...
      
      // First update how many frames we've seen so far, and see
      // if we need to move to the next item in the sequence
      
      numFramesSinceLastItem++;
      if (numFramesSinceLastItem > numFramesBetweenItems)
      {
        // Move to the next item in the sequence and check to see if
        // we've reached the end for this round
       
        numFramesSinceLastItem = 0;
        showingItem = true;
      }
    }
  }
  
  
  // Otherwise, it's the user's turn to attempt to get it right
  else
  {
    currentTextStatus = "Now you try.";
    
    if (showingItem)
    {
      // We want to show the item for a certain amount of time
      // before turning it off again
      numFramesShowingItem++;
      if (numFramesShowingItem <= numFramesToShowItem)
      {
        for (int shapeNum=0; shapeNum < shapeList.size(); shapeNum++)
        {
          Shape currentShape = shapeList.get(shapeNum);
          if (shapeNum == currentClickedItem)
          {
            currentShape.litUp = true;
          }
          else
          {
            currentShape.litUp = false;
          }
        }
      }
      else // finished showing item
      {
        numFramesShowingItem = 0;
        showingItem = false;
        
        for (int shapeNum=0; shapeNum < shapeList.size(); shapeNum++)
        {
          shapeList.get(shapeNum).litUp = false;
        }
        
        if (hasUserReachedEndOfSequence())
        {
          currentSequenceLength++;
          
          showingSequence = true;
          showingItem = false;
          
          currentSequenceItem = 0;
          numFramesSinceLastItem = 0;
          numFramesShowingItem = 0;
        }
      }
    }
  }
}

