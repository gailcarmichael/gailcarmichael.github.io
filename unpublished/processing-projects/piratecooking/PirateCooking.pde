
/***************************************************************************
 * GLOBAL VARIABLES
 ***************************************************************************/

// Window and drawing rate setup
static final int windowW = 700;
static final int windowH = 533;
static final int frameRate = 30;

// Fonts
static PFont dialogFont;
static PFont instructionsFont;

// Scenes
static ArrayList sceneList;



/***************************************************************************
 * Setup
 ***************************************************************************/
void setup()
{
  // Window and drawing rate
  size(windowW, windowH);
  frameRate(frameRate);

  // Fonts
  dialogFont = loadFont("AngsanaNew-Bold-60.vlw");
  instructionsFont = loadFont("Andalus-48.vlw");

  // Scenes
  sceneList = new ArrayList(); 

  setupGame();
}


/***************************************************************************
 * Game setup
 ***************************************************************************/
void setupGame()
{
  // SETUP SCENES
  
  PImage staticImg = loadImage("StaticSceneBackground.jpg");
  PImage cookingImg = loadImage("CookingScene1-Background.jpg");
  
  //addDialog(String text, int x, int y, int time, color c)
  
  StaticScene staticScene1 = new StaticScene(staticImg);
  staticScene1.addDialog("", 0, 0, frameRate*1, color(0));
  staticScene1.addDialog("Avast! The boys are hungry!", 20, 500, frameRate*3, color(255));
  staticScene1.addDialog("(Yarr! Fetch us some meat!)", 20, 500, frameRate*3, color(255));
  staticScene1.addDialog("Don't give us reason to throw y'over.", 20, 500, frameRate*3, color(255));
  staticScene1.addDialog("(As I be sayin' - women are bad luck!)", 20, 500, frameRate*3, color(255));
  sceneList.add(staticScene1);

  CookingScene cooking1 = new CookingScene(cookingImg);
  cooking1.addCookingTask(new CookingTaskSaltedPork());
  cooking1.addCookingTask(new CookingTaskBiscuit());
  sceneList.add(cooking1);
  
  FadeScene fadeScene1 = new FadeScene(staticScene1, cooking1);
  fadeScene1.addDialog("Oh dear. The only meat left\nis all but spoiled...", windowW/2,100, frameRate*4, color(255));
  sceneList.add(fadeScene1);
  
  StaticScene staticScene2 = new StaticScene(staticImg);
  staticScene2.addDialog("Ye have a new job as it were, Bilge Rat!", 15, 500, frameRate*3, color(255));
  staticScene2.addDialog("One-Eyed Pete caught a fancy fish.", 15, 500, frameRate*3, color(255));
  staticScene2.addDialog("Smartly me lass; prepare the feast.", 15, 500, frameRate*3, color(255));
  sceneList.add(staticScene2);
  
  FadeScene fadeScene2 = new FadeScene(cooking1, staticScene2);
  fadeScene2.addDialog("(munch, crunch, sluuuurp...)", windowW/2,100, frameRate*4, color(255));
  sceneList.add(fadeScene2);
  
  CookingScene cooking2 = new CookingScene(cookingImg);
  cooking2.addCookingTask(new CookingTaskBlowfish());
  sceneList.add(cooking2);
  
  FadeScene fadeScene3 = new FadeScene(staticScene2, cooking2);
  fadeScene3.addDialog("Hmm, haven't I seen this kind\nof fish before?", windowW/2,100, frameRate*4, color(255));
  fadeScene3.addDialog("Hmm, haven't I seen this kind\nof fish before?\n\nI seem to recall it being poisonous...", windowW/2,100, frameRate*4, color(255));
  sceneList.add(fadeScene3);
  
  StaticScene staticScene3 = new StaticScene(staticImg);
  staticScene3.addDialog("", 0, 0, frameRate*1, color(255));
  staticScene3.addDialog("Fresh fish! 'Tis something noteworthy.", 20, 500, frameRate*3, color(255));
  staticScene3.addDialog("Guess you have a use after all.", 20, 500, frameRate*3, color(255));
  staticScene3.addDialog("Here me beauty, have this blanket \nto rest ye head upon.", 20, 450, frameRate*3, color(255));
  sceneList.add(staticScene3);
  
  FadeScene fadeScene4 = new FadeScene(cooking2, staticScene3);
  fadeScene4.addDialog("", windowW/2,100, frameRate*1, color(255));
  sceneList.add(fadeScene4);
  
  StaticScene staticScene3Alternate = new StaticScene(staticImg);
  staticScene3Alternate.addDialog("", 0, 0, frameRate*1, color(255));
  staticScene3Alternate.addDialog("Paulie tells me you just serv'd\npufferfish.", 20, 450, frameRate*3, color(255));
  staticScene3Alternate.addDialog("He says it's cursed!", 20, 500, frameRate*3, color(255));
  staticScene3Alternate.addDialog("No wonder Jack be limp and groggy.", 20,500, frameRate*3, color(255));
  staticScene3Alternate.addDialog("It's to the plank with ye, \nwretched sea wench!", 20, 450, frameRate*3, color(255));
  sceneList.add(staticScene3Alternate);
  
  FadeScene fadeSceneWin = new FadeScene(staticScene3, null);
  fadeSceneWin.addDialog("Game Over\n(you win)", windowW/2,100, frameRate*4, color(255));
  sceneList.add(fadeSceneWin);
  
  FadeScene fadeSceneLose = new FadeScene(staticScene3Alternate, null);
  fadeSceneLose.addDialog("Game Over\n(you lose)", windowW/2,100, frameRate*4, color(255));
  sceneList.add(fadeSceneLose);



  staticScene1.setNextScene(fadeScene1);
  fadeScene1.setNextScene(cooking1);
  cooking1.setNextScene(fadeScene2);
  fadeScene2.setNextScene(staticScene2);
  staticScene2.setNextScene(fadeScene3);
  fadeScene3.setNextScene(cooking2);
  cooking2.setNextScene(fadeScene4);
  fadeScene4.setNextScene(staticScene3);
  staticScene3.setNextScene(fadeSceneWin);
  
  cooking2.setAlternativeScene(staticScene3Alternate);
  staticScene3Alternate.setNextScene(fadeSceneLose);
  
  
  staticScene1.activate();
}


/***************************************************************************
 * Draw
 ***************************************************************************/
void draw()
{
  doGameMaintenance();

  // Draw active scenes
  for (int i=0; i < sceneList.size(); i++)
  {
    Scene s = (Scene)sceneList.get(i);
    if (s.isActive())
    {
      s.draw();
    }
  }

}


/***************************************************************************
 * Mouse pressed
 ***************************************************************************/
void mousePressed()
{
  for (int i=0; i < sceneList.size(); i++)
  {
    Scene s = (Scene)sceneList.get(i);
    if (s.isActive())
    {
      s.handleMousePress(mouseX, mouseY);
    }
  }
}


/***************************************************************************
 * Mouse dragged
 ***************************************************************************/
void mouseDragged()
{
  for (int i=0; i < sceneList.size(); i++)
  {
    Scene s = (Scene)sceneList.get(i);
    if (s.isActive())
    {
      s.handleMouseDrag(mouseX, mouseY);
    }
  }
}

/***************************************************************************
 * Mouse released
 ***************************************************************************/
void mouseReleased()
{
  for (int i=0; i < sceneList.size(); i++)
  {
    Scene s = (Scene)sceneList.get(i);
    if (s.isActive())
    {
      s.handleMouseRelease(mouseX, mouseY);
    }
  }
}


/***************************************************************************
 * Take care of managing the game - is it over, what state is it in, etc
 ***************************************************************************/
void doGameMaintenance()
{
}


