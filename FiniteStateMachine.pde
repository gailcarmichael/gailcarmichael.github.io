// How big each circle will be - you can adjust
// the size if you want to
final int circleWidth = 40;


////
// A template for a state (aka island)
// This does not need to ever change
class State
{
  // Where on the screen the state will be drawn
  int x;
  int y;
  
  // The name of the state
  String label;
  
  // These values set up the arrows for each state
  State arrowAGoesTo; // <- the state that arrow A goes to
  State arrowBGoesTo; // <- the state that arrow B goes to
}

////
// A place to keep the states. We will fill in the values
// in setup, but if you want more states, you can list more
// here.

State state1;
State state2;
State state3;


////
// A place to keep track of what state we're on, and
// which state is the last one (we will fill in the
// value in setup)

State currentState; // <- the island we're on
State finalState; // <- treasure island


////
// Keeps track of what letters we have picked so far
// (don't change this - it should always start with
// this value)

String input = "";



////
// Runs once at the beginning of the program
void setup()
{
  size(400, 320);
  
  
  /////
  // Create a bunch of states (aka islands) for our machine.
  // You can add or modify states here, but make sure you
  // add another to the list above as well.
  
  state1 = new State();
  state1.x = 100;
  state1.y = 200;
  state1.label = "1";
  
  state2 = new State();
  state2.x = 300;
  state2.y = 200;
  state2.label = "2";
  
  state3 = new State();
  state3.x = 200;
  state3.y = 100;
  state3.label = "3";
  
  
  ////
  // Make connections between states (this will
  // define where arrows appear)
  
  state1.arrowAGoesTo = state2;
  state1.arrowBGoesTo = state3;
  
  state2.arrowAGoesTo = state3;
  state2.arrowBGoesTo = state1;
  
  state3.arrowAGoesTo = state3;
  state3.arrowBGoesTo = state3;
  
  
  ////
  // Set the current state to be the first state,
  // and save which state is the last one. You can
  // change which state is stored in each of these.
  
  currentState = state1;
  finalState = state1;
}



////
// Runs many times a second
void draw()
{
  // Clear the background before drawing stuff over again
  background(255);
  
  
  ////
  // Draw the arrows (you can run drawArrows with new states,
  // but you don't need to adjust what's inside drawArrows).
  
  drawArrows(state1);
  drawArrows(state2);
  drawArrows(state3);
  
  
  ////
  // Draw the states (aka islands), filling in the current
  // state with a different color. If you have a new state,
  // you will have to add more code for it here.
  
  fill(230);
  if (currentState == state1)
  {
    fill(255,183,183);
  }
  ellipse(state1.x, state1.y, circleWidth, circleWidth);
  
  
  fill(230);
  if (currentState == state2)
  {
    fill(255,183,183);
  }
  ellipse(state2.x, state2.y, circleWidth, circleWidth);
  
  
  fill(230);
  if (currentState == state3)
  {
    fill(255,183,183);
  }
  ellipse(state3.x, state3.y, circleWidth, circleWidth);
  
  // Make the labels for the states (add another line for
  // any new states)
  fill(0);
  textAlign(CENTER, CENTER);
  text(state1.label, state1.x, state1.y);
  text(state2.label, state2.x, state2.y);
  text(state3.label, state3.x, state3.y);
  
  
  // Put in a second smaller circle to show
  // the final state (this code doesn't need
  // to be updated)
  noFill();
  ellipse(finalState.x, finalState.y, 
          circleWidth-10, circleWidth-10);
          
  // Display what we've input so far (this also
  // never needs to change)
  textAlign(LEFT);
  text(input, 10, height-40);
}



////
// This runs when you press a key on the keyboard
// (this code never needs to change)
void keyPressed()
{
  // We only care when a or b are pressed. When that happens,
  // we follow the correct arrow to the next state.
  
  if (key == 'a' || key == 'A')
  {
    currentState = currentState.arrowAGoesTo;
    input += "A";
  }
  
  if (key == 'b' || key == 'B')
  {
    currentState = currentState.arrowBGoesTo;
    input += "B";
  }
}


////////////////////////////////////////////////////////////
////////////////////////////////////////////////////////////
////////////////////////////////////////////////////////////

// YOU CAN IGNORE ALL OF THE BELOW - SHOULD NOT CHANGE // 


int triangleWidth = 10;

void drawArrows(State state)
{
  if (state.arrowAGoesTo == state)
  {
    drawLeftSelfArrow(state);
  }
  else
  {
    drawArrow(state, state.arrowAGoesTo, "A");
  }
  
  if (state.arrowBGoesTo == state)
  {
    drawRightSelfArrow(state);
  }
  else
  {
    drawArrow(state, state.arrowBGoesTo, "B");
  }
  
}

void drawArrow(State from, State to, String label)
{
  int delta = -5;
  if (label == "B") delta = 5;
  
  int cx = from.x;
  int cy = from.y + delta;
  
  float len = dist(from.x, from.y, to.x, to.y) - circleWidth/2;
  float angle = atan2((to.y - from.y), (to.x - from.x));
  
  fill(0);
  
  pushMatrix();
  translate(cx, cy);
  rotate(angle);
  line(0, 0, len, 0);
  triangle(len, 0, 
           len - triangleWidth, -triangleWidth/2, 
           len - triangleWidth, triangleWidth/2);
  textAlign(CENTER, CENTER);
  text(label, len/2, -10);  
  popMatrix();
}

void drawLeftSelfArrow(State state)
{
  noFill();
  arc(state.x - circleWidth/2,
      state.y,
      circleWidth,
      circleWidth,
      QUARTER_PI + QUARTER_PI/3,
      PI + 2*PI/3);
      
  fill(0);
  triangle(state.x - circleWidth - triangleWidth/2,
           state.y,
           state.x - circleWidth + triangleWidth/2,
           state.y,
           state.x - circleWidth,
           state.y - triangleWidth);
  
  textAlign(CENTER, CENTER);         
  text("A", 
           state.x - circleWidth - triangleWidth - 5,
           state.y - triangleWidth/2); 
}

void drawRightSelfArrow(State state)
{
  noFill();
  arc(state.x + circleWidth/2,
          state.y,
          circleWidth,
          circleWidth,
          QUARTER_PI + QUARTER_PI/3 + PI,
          PI + 2*PI/3 + PI);
          
  fill(0);
  triangle(state.x + circleWidth + triangleWidth/2,
               state.y,
               state.x + circleWidth - triangleWidth/2,
               state.y,
               state.x + circleWidth,
               state.y + triangleWidth);
               
  text("B", 
           state.x + circleWidth + triangleWidth + 5,
           state.y + triangleWidth/2); 
}
