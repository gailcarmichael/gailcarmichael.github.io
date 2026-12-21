
/***************************************************************************
 * GLOBAL VARIABLES
 ***************************************************************************/

// Window and drawing rate setup
static int windowW = 800;
static int windowH = 533;
static int frameRate = 30;

// Title screen
static PImage imgTitle;
static boolean firstStart;
static boolean onTitleScreen;

// Seasons
static final int STATE_SEASON_SUMMER           = 0;
static final int STATE_SEASON_SUMMER_TO_WINTER = 1;
static final int STATE_SEASON_WINTER           = 2;
static final int STATE_SEASON_WINTER_TO_SUMMER = 3;
static final int maxTicksPerSeason = frameRate * 15;
static final int maxTicksBetweenSeason = frameRate * 8;
static int stateSeason;
static int seasonTickCount;

// Game state
static final int STATE_GAME_INPUT_1        = 0; // waiting for user 1 input, choices displayed
static final int STATE_GAME_INPUT_2        = 1; // waiting for user 2 input, choices displayed
static final int STATE_GAME_SHOW_CHOICE    = 2; // show what Joneses chose
static final int STATE_GAME_SHOW_RESULTS   = 3; // see the results of the choice before putting up input dialog again
static final int STATE_GAME_OVER           = 4;
static final int NUM_TURNS = 10;
static final int maxTicksShowChoice = frameRate * 2;
static final int maxTicksShowResults = frameRate * 5;
static final int maxTicksShowFirstResults = frameRate * 4;
static int stateGame;
static int gameStateTickCount;
static int numTurnsLeft;


// How results are shown along bottom
static final int STATE_RESULTS_STATUS    = 0; // indicate the status scores
static final int STATE_RESULTS_CHATTER_1 = 1; // show some neighbourhood chatter (gossip)
static final int STATE_RESULTS_CHATTER_2 = 2; // show some more neighbourhood chatter
static final int maxTicksForStatus = frameRate * 4;
static final int maxTicksForChatter = frameRate * 4;
static int stateResults;
static int resultsTickCount;

// Backgrounds
static PImage imgSummerBackground;
static PImage imgWinterBackground;

// Fonts
static PFont gameStateFont;
static PFont gameInputFont;

// Houses
static House houseMe;
static House houseJoneses;

// Items
static Item xmas1, xmas2;
static Item flowers1, flowers2;
static Item car1, car2;
static Item play1, play2;
static Item pool1, pool2;

// Payoffs
PayoffMatrix payoffsMe, payoffsJoneses;

// Status
int statusMe, statusJoneses;
String chatter1, chatter2;
int choiceMe, choiceJoneses;

static final int maxThreshColorDiff = 100;



/***************************************************************************
 * Setup
 ***************************************************************************/
void setup()
{
  // Window and drawing rate
  size(windowW, windowH);
  frameRate(frameRate);

  imgTitle = loadImage("Title.png");

  imgSummerBackground = loadImage("BackgroundSummer.png");
  imgWinterBackground = loadImage("BackgroundWinter.png");
  
  gameStateFont = loadFont("BrowalliaNew-Bold-36.vlw");
  gameInputFont = loadFont("BrowalliaNew-Bold-48.vlw");

  onTitleScreen = true;
  firstStart = true;

  setupGame();
}

/***************************************************************************
 * Game setup
 ***************************************************************************/
void setupGame()
{
  
  stateSeason = STATE_SEASON_SUMMER;
  seasonTickCount = 0;
  
  stateResults = STATE_RESULTS_CHATTER_1;
  resultsTickCount = 0;
  
  if (firstStart)
    stateGame = STATE_GAME_SHOW_RESULTS;
  else
    stateGame = STATE_GAME_INPUT_1;
  
  gameStateTickCount = 0;
  
  numTurnsLeft = NUM_TURNS;
  
  
  // House(houseW, houseH, roofH, roofC, wallC, doorC, x, y, windowX, windowY, doorX)
  houseMe      = new House(240, 150, 100, color(163, 84, 80),   color(254, 196, 145), color(187, 130, 91), 50,  300, 30,  120, 150);
  houseJoneses = new House(260, 130, 80,  color(132, 130, 159), color(122, 137, 108), color(222,222,221),  500, 300, 130, 100,  50);
  
  
  //Item(String file, int x, int y)
  
  xmas1 = new Item("xmas1.png", 50, 125);
  xmas2 = new Item("xmas2.png", 500, 235);
  
  flowers1 = new Item("flowers1.png", 150, 235);
  flowers2 = new Item("flowers2.png", 590, 250);
  
  car1 = new Item("car1.png", 240, 270);
  car2 = new Item("car2.png", 650, 270);
  
  play1 = new Item("play1.png", 20, 290);
  play2 = new Item("play2.png", 650, 340);
  
  pool1 = new Item("pool1.png", 150, 360);
  pool2 = new Item("pool2.png", 455, 340);
  
  
  payoffsMe = new PayoffMatrix(true);
  payoffsJoneses = new PayoffMatrix(false);
  
  chatter1 = payoffsMe.getChatter1(PayoffMatrix.CHOICE_MAX, PayoffMatrix.CHOICE_MAX);
  chatter2 = payoffsMe.getChatter2(PayoffMatrix.CHOICE_MAX, PayoffMatrix.CHOICE_MAX);

  choiceMe = choiceJoneses = PayoffMatrix.CHOICE_MAX;  
  statusMe = statusJoneses = 100;
}


/***************************************************************************
 * Draw
 ***************************************************************************/
void draw()
{
  if (onTitleScreen)
  {
    drawTitle();
    return;
  }

  doGameMaintenance();
  
  background(255);
  drawBackground();
  drawHousesAndItems();
  drawGameState();
  drawInputDialog();
  drawChoicesMade();
}


/***************************************************************************
 * Draw game title
 ***************************************************************************/
void drawTitle()
{
  background(255);
  image(imgTitle, 0, 0);
}

/***************************************************************************
 * Do any background image drawing
 ***************************************************************************/
void drawBackground()
{
  if (stateSeason == STATE_SEASON_SUMMER)
  {
    image(imgSummerBackground,0,0);
  }
  else if (stateSeason == STATE_SEASON_WINTER)
  {
    image(imgWinterBackground,0,0);
  }
  else if (stateSeason == STATE_SEASON_SUMMER_TO_WINTER)
  {
    int summer = (int)(((float)255 * (maxTicksBetweenSeason - seasonTickCount) / maxTicksBetweenSeason));
    int winter = (int)(255 - ((float)255 * (maxTicksBetweenSeason - seasonTickCount) / maxTicksBetweenSeason));
    
    tint(255, summer);
    image(imgSummerBackground,0,0);
    
    tint(255, winter);
    image(imgWinterBackground,0,0);
    
    tint(255,255);
  }
  else if (stateSeason == STATE_SEASON_WINTER_TO_SUMMER)
  {
    int summer = (int)(255 - ((float)255 * (maxTicksBetweenSeason - seasonTickCount) / maxTicksBetweenSeason));
    int winter = (int)(((float)255 * (maxTicksBetweenSeason - seasonTickCount) / maxTicksBetweenSeason));
    
    tint(255, summer);
    image(imgSummerBackground,0,0);
    
    tint(255, winter);
    image(imgWinterBackground,0,0);
    
    tint(255,255);
  }
}

/***************************************************************************
 * Draw the two houses
 ***************************************************************************/
void drawHousesAndItems()
{
  houseMe.draw();
  houseJoneses.draw();
  
  xmas1.draw();
  xmas2.draw();
  
  flowers1.draw();
  flowers2.draw();
  
  car1.draw();
  car2.draw();
  
  play1.draw();
  play2.draw();
  
  pool1.draw();
  pool2.draw();
}

/***************************************************************************
 * Draw a box with the possible inputs
 ***************************************************************************/
void drawInputDialog()
{
  if (!(stateGame == STATE_GAME_INPUT_1 || stateGame == STATE_GAME_INPUT_2))
    return;
    
    
  int start = 65;
  
  fill(220, 240);
  rect(50, start, 700, 400);
  
  // Display the options

  textAlign(CENTER);
  
  
  start += 30;
  
  if (stateGame == STATE_GAME_INPUT_1)
  {
    fill(200,100,100);
  }
  else
  {
    fill(100,100,200);
  }
  
  textFont(gameStateFont);
  
  
  text("PLAYER " + (stateGame == STATE_GAME_INPUT_1 ? 1 : 2) + " INPUT", width/2, start);
  
  start += 55;
  fill(0,255);
  textFont(gameInputFont);
  
  
  if (stateGame == STATE_GAME_INPUT_1)
  {
    if (xmas1.active())
      text("1. Undecorate", width/2, start + 0);    
    else
      text("1. Decorate", width/2, start + 0);
    
    if (flowers1.active())
      text("2. Remove garden", width/2, start + 50);
    else
      text("2. Plant a garden", width/2, start + 50);
    
    if (car1.active())
      text("3. Sell car", width/2, start + 100);
    else
      text("3. Buy a new car", width/2, start + 100);
    
    if (play1.active())
      text("4. Uninstall a play structure", width/2, start + 150);
    else
      text("4. Install a play structure", width/2, start + 150);
    
    if (pool1.active())
      text("5. Fill in pool", width/2, start + 200);
    else
      text("5. Put in a pool", width/2, start + 200);
    
    text("6. Paint the house", width/2, start + 250);
    
    text("7. Paint the roof", width/2, start + 300);
  }
  else
  {
    if (xmas2.active())
      text("1. Undecorate", width/2, start + 0);    
    else
      text("1. Decorate", width/2, start + 0);
    
    if (flowers2.active())
      text("2. Remove garden", width/2, start + 50);
    else
      text("2. Plant a garden", width/2, start + 50);
    
    if (car2.active())
      text("3. Sell car", width/2, start + 100);
    else
      text("3. Buy a new car", width/2, start + 100);
    
    if (play2.active())
      text("4. Uninstall a play structure", width/2, start + 150);
    else
      text("4. Install a play structure", width/2, start + 150);
    
    if (pool2.active())
      text("5. Fill in pool", width/2, start + 200);
    else
      text("5. Put in a pool", width/2, start + 200);
    
    text("6. Paint the house", width/2, start + 250);
    
    text("7. Paint the roof", width/2, start + 300);
  }
}

/***************************************************************************
 * Draw a box with the two choices made.
 ***************************************************************************/
void drawChoicesMade()
{
  if (stateGame != STATE_GAME_SHOW_CHOICE)
    return;  
    
  int start = 75;
  
  fill(220, 240);
  rect(50, start, 700, 385);
  
  // Display the options
  fill(0,255);
  textFont(gameInputFont);
  textAlign(CENTER);
  
  start += 50;
  
  text("You " + payoffsMe.choiceToString(choiceMe, itemActive(choiceMe, true)) + ".", width/2, start + 50);
  text("The Joneses " + payoffsJoneses.choiceToString(choiceJoneses, itemActive(choiceJoneses, false)) + ".", width/2, start + 100);
}

/***************************************************************************
 * Write the game state text at the bottom of the window
 ***************************************************************************/
void drawGameState()
{
  String stateString = "";
 
  if (stateGame == STATE_GAME_OVER)
  {
    stateString = "You (" + statusMe + ") ";
    if (statusMe > statusJoneses)
    {
      stateString += "won against";
    }
    else if (statusMe < statusJoneses)
    {
      stateString += "lost against";
    }
    else
    {
      stateString += "tied with";
    }
    stateString += " the Joneses (" + statusJoneses + ") ! Press any key to restart.";
  }
  else if (stateResults == STATE_RESULTS_STATUS)
  {
    stateString = "Your status: " + statusMe + "       Joneses status: " + statusJoneses + "       Turns left: " + numTurnsLeft;
  }
  else if (stateResults == STATE_RESULTS_CHATTER_1)
  {
    stateString = chatter1;
  }
  else if (stateResults == STATE_RESULTS_CHATTER_2)
  {
    stateString = chatter2;
  }
  
  textFont(gameStateFont);
  fill(0);
  textAlign(CENTER);
  text(stateString, width/2, height - 15);
}

/***************************************************************************
 * Using the choice, determine whether the corresponding item is active
 ***************************************************************************/
boolean itemActive(int choice, boolean me)
{
  boolean active = false;
  
  switch (choice)
  {
    case PayoffMatrix.CHOICE_CAR:
      active = me ? car1.active() : car2.active();
       break;
     case PayoffMatrix.CHOICE_FLOWERS:
      active = me ? flowers1.active() : flowers2.active();
       break;
     case PayoffMatrix.CHOICE_PLAY_STRUCTURE:
      active = me ? play1.active() : play2.active();
       break;
     case PayoffMatrix.CHOICE_POOL:
      active = me ? pool1.active() : pool2.active();
       break;
     case PayoffMatrix.CHOICE_XMAS_DECORATIONS:
      active = me ? xmas1.active() : xmas2.active();
       break;
     case PayoffMatrix.CHOICE_ROOF_COLOR:
       active = false;
       break;
     case PayoffMatrix.CHOICE_WALLS_COLOR:
       active = false;
       break;
     default:
       break;
  }
  
  return active;
}


/***************************************************************************
 * A choice has been made - need to have the Joneses made a choice, and
 * report back on the results
 ***************************************************************************/
void choiceMade(int newChoiceMe, int newChoiceJoneses)
{
  numTurnsLeft--;
  
  choiceMe = newChoiceMe;
  choiceJoneses = newChoiceJoneses;
    
  // Get the choice for the Joneses
  //choiceJoneses = (int)random(0,PayoffMatrix.CHOICE_MAX-1);
  
  // Activate or deactivate the object
  switch (newChoiceMe)
  {
    case PayoffMatrix.CHOICE_CAR:
      car1.toggle();
      break;
    case PayoffMatrix.CHOICE_FLOWERS:
      flowers1.toggle();
      break;
    case PayoffMatrix.CHOICE_PLAY_STRUCTURE:
      play1.toggle();
      break;
    case PayoffMatrix.CHOICE_POOL:
      pool1.toggle();
      break;
    case PayoffMatrix.CHOICE_XMAS_DECORATIONS:
      xmas1.toggle();
      break;
    case PayoffMatrix.CHOICE_ROOF_COLOR:
      // Set a new colour for the roof
      houseMe.setRoofColor(color(random(0,255), random(0,255), random(0,255)));
      float roofdiff = houseMe.roofDiff(houseJoneses);
      statusMe += (roofdiff < maxThreshColorDiff) ? -1 : 1;
      break;
    case PayoffMatrix.CHOICE_WALLS_COLOR:
      // Set a new colour for the walls
      houseMe.setWallsColor(color(random(0,255), random(0,255), random(0,255)));
      float walldiff = houseMe.wallDiff(houseJoneses);
      statusMe += (walldiff < maxThreshColorDiff) ? -1 : 1;
      break;
  } 
  
  // Activate or deactivate the object
  switch (choiceJoneses)
  {
    case PayoffMatrix.CHOICE_CAR:
      car2.toggle();
      break;
    case PayoffMatrix.CHOICE_FLOWERS:
      flowers2.toggle();
      break;
    case PayoffMatrix.CHOICE_PLAY_STRUCTURE:
      play2.toggle();
      break;
    case PayoffMatrix.CHOICE_POOL:
      pool2.toggle();
      break;
    case PayoffMatrix.CHOICE_XMAS_DECORATIONS:
      xmas2.toggle();
      break;
    case PayoffMatrix.CHOICE_ROOF_COLOR:
      // Set a new colour for the roof
      houseJoneses.setRoofColor(color(random(0,255), random(0,255), random(0,255)));
      float roofdiff = houseMe.roofDiff(houseJoneses);
      statusJoneses += (roofdiff < maxThreshColorDiff) ? -1 : 1;
      break;
    case PayoffMatrix.CHOICE_WALLS_COLOR:
      // Set a new colour for the walls
      houseJoneses.setWallsColor(color(random(0,255), random(0,255), random(0,255)));
      float walldiff = houseMe.wallDiff(houseJoneses);
      statusJoneses += (walldiff < maxThreshColorDiff) ? -1 : 1;
      break;
  } 
  
  // Update statuses
  boolean summer = stateSeason == STATE_SEASON_SUMMER;
  if (stateSeason == STATE_SEASON_WINTER_TO_SUMMER && seasonTickCount > maxTicksBetweenSeason/2)
  {
    summer = true;
  }
  else if (stateSeason == STATE_SEASON_SUMMER_TO_WINTER && seasonTickCount < maxTicksBetweenSeason/2)
  {
    summer = true;
  }
  statusMe += payoffsMe.getPayoff(choiceMe, itemActive(choiceMe, true), choiceJoneses, itemActive(choiceJoneses, false), summer);
  statusJoneses += payoffsJoneses.getPayoff(choiceMe, itemActive(choiceMe, true), choiceJoneses, itemActive(choiceJoneses, false), summer);

  chatter1 = payoffsMe.getChatter1(choiceMe, itemActive(choiceMe, true), choiceJoneses, itemActive(choiceJoneses, false));
  chatter2 = payoffsMe.getChatter2(choiceMe, itemActive(choiceMe, true), choiceJoneses, itemActive(choiceJoneses, false));
  
  // Put into the next game state
  gameStateTickCount = 0;
  resultsTickCount = 0;
  stateGame = STATE_GAME_SHOW_CHOICE;
  stateResults = STATE_RESULTS_STATUS;
}


/***************************************************************************
 * Key released
 ***************************************************************************/
void keyReleased()
{
  if (onTitleScreen || stateGame == STATE_GAME_OVER)
  {
    setupGame();
    onTitleScreen = false;
    return;
  }
  
  if (stateGame == STATE_GAME_INPUT_1)
  {
    int choice = PayoffMatrix.CHOICE_MAX;
    switch (key)
    {
      case '1':
        choice = PayoffMatrix.CHOICE_XMAS_DECORATIONS;
        break;
      case '2':
        choice = PayoffMatrix.CHOICE_FLOWERS;
        break;
      case '3':
        choice = PayoffMatrix.CHOICE_CAR;
        break;
      case '4':
        choice = PayoffMatrix.CHOICE_PLAY_STRUCTURE;
        break;
      case '5':
        choice = PayoffMatrix.CHOICE_POOL;
        break;
      case '6':
        choice = PayoffMatrix.CHOICE_WALLS_COLOR;
        break;
      case '7':
        choice = PayoffMatrix.CHOICE_ROOF_COLOR;
        break;
      default:
        break;
    }
        
    if (choice < PayoffMatrix.CHOICE_MAX)
    {
      choiceMe = choice;
      stateGame = STATE_GAME_INPUT_2;
    }
  }  
  else if (stateGame == STATE_GAME_INPUT_2)
  {
    int choice = PayoffMatrix.CHOICE_MAX;
    switch (key)
    {
      case '1':
        choice = PayoffMatrix.CHOICE_XMAS_DECORATIONS;
        break;
      case '2':
        choice = PayoffMatrix.CHOICE_FLOWERS;
        break;
      case '3':
        choice = PayoffMatrix.CHOICE_CAR;
        break;
      case '4':
        choice = PayoffMatrix.CHOICE_PLAY_STRUCTURE;
        break;
      case '5':
        choice = PayoffMatrix.CHOICE_POOL;
        break;
      case '6':
        choice = PayoffMatrix.CHOICE_WALLS_COLOR;
        break;
      case '7':
        choice = PayoffMatrix.CHOICE_ROOF_COLOR;
        break;
      default:
        break;
    }
    
    if (choice < PayoffMatrix.CHOICE_MAX)
      choiceMade(choiceMe, choice);
  }
  else if (stateGame == STATE_GAME_SHOW_CHOICE)
  {
    stateGame = STATE_GAME_SHOW_RESULTS;
  }
  else if (stateGame == STATE_GAME_SHOW_RESULTS)
  {
    if (!firstStart)
      stateGame = STATE_GAME_INPUT_1;
  }
}

/***************************************************************************
 * Take care of managing the game - is it over, what state is it in, etc
 ***************************************************************************/
void doGameMaintenance()
{
  seasonTickCount++;
  resultsTickCount++;
  gameStateTickCount++;
  
  // Check the seasons
  if (seasonTickCount >= maxTicksPerSeason &&
       (stateSeason == STATE_SEASON_SUMMER || 
        stateSeason == STATE_SEASON_WINTER))
  {
    seasonTickCount = 0;
    if (stateSeason == STATE_SEASON_SUMMER)
    {
      stateSeason = STATE_SEASON_SUMMER_TO_WINTER;
    }
    else
    {
      stateSeason = STATE_SEASON_WINTER_TO_SUMMER;
    }
  }
  else if (seasonTickCount >= maxTicksBetweenSeason &&
            (stateSeason == STATE_SEASON_SUMMER_TO_WINTER || 
             stateSeason == STATE_SEASON_WINTER_TO_SUMMER))
  {
    seasonTickCount = 0;
    if (stateSeason == STATE_SEASON_SUMMER_TO_WINTER)
    {
      stateSeason = STATE_SEASON_WINTER;
    }
    else
    {
      stateSeason = STATE_SEASON_SUMMER;
    }
  }
  
  // Advance what results are showing on the bottom if necessary
  if (resultsTickCount >= maxTicksForStatus && stateResults == STATE_RESULTS_STATUS)
  {
    resultsTickCount = 0;
    stateResults = STATE_RESULTS_CHATTER_1;
  }
  else if (resultsTickCount >= maxTicksForChatter && stateResults != STATE_RESULTS_STATUS)
  {
    resultsTickCount = 0;
    stateResults = stateResults == STATE_RESULTS_CHATTER_1 ? STATE_RESULTS_CHATTER_2 : STATE_RESULTS_STATUS;
  }
  
  // Check the game state
  if (gameStateTickCount >= maxTicksShowChoice && stateGame == STATE_GAME_SHOW_CHOICE)
  {
    //gameStateTickCount = 0;
    //stateGame = STATE_GAME_SHOW_RESULTS;
  }
  else if (firstStart && gameStateTickCount >= maxTicksShowFirstResults && stateGame == STATE_GAME_SHOW_RESULTS)
  {
    gameStateTickCount = 0;
    stateGame = STATE_GAME_INPUT_1;
    firstStart = false;
  }
  else if (!firstStart && gameStateTickCount >= maxTicksShowResults && stateGame == STATE_GAME_SHOW_RESULTS)
  {
    //gameStateTickCount  = 0;
    //stateGame = STATE_GAME_INPUT;
  }
  
  // If we are out of turns, the game is over
  if (numTurnsLeft <= 0)
  {
    stateGame = STATE_GAME_OVER;
  }
}

