/***************************************************************************
 * class PayoffMatrix
 * Stores payoff results for a combination of decisions for one player.
 ***************************************************************************/
 
 class PayoffMatrix
 {
   private int[][] m_payoffsActivateActivate;
   private int[][] m_payoffsDeactivateDeactivate;
   private int[][] m_payoffsDeactivateActivate;
   private int[][] m_payoffsActivateDeactivate;
   private boolean m_me;
   
   private boolean m_lastChoiceInSummer = false;
   
   public static final int CHOICE_CAR              = 0;
   public static final int CHOICE_FLOWERS          = 1;
   public static final int CHOICE_PLAY_STRUCTURE   = 2;
   public static final int CHOICE_POOL             = 3;
   public static final int CHOICE_XMAS_DECORATIONS = 4;
   public static final int CHOICE_ROOF_COLOR       = 5;
   public static final int CHOICE_WALLS_COLOR      = 6;
   public static final int CHOICE_MAX              = 7;
  
   
   public PayoffMatrix(boolean me)
   {
     m_payoffsActivateActivate = new int[CHOICE_MAX][CHOICE_MAX];
     m_payoffsDeactivateDeactivate = new int[CHOICE_MAX][CHOICE_MAX];
     m_payoffsDeactivateActivate = new int[CHOICE_MAX][CHOICE_MAX];
     m_payoffsActivateDeactivate = new int[CHOICE_MAX][CHOICE_MAX];
     
     m_me = me;

     if (me) fillPayoffsForMe();
     else fillPayoffsForJoneses();
   }
   
   
   public float getPayoff(int myChoice, boolean myActive, int jonesesChoice, boolean jonesesActive, boolean summer)
   {
     
     m_lastChoiceInSummer = summer;
     
     ///////////////
     // Check range
     if (myChoice >= CHOICE_MAX || jonesesChoice >= CHOICE_MAX)
     {
       return 0;
     }
     
     ///////////////
     // Handle special cases
     
     if (m_me && myChoice == CHOICE_XMAS_DECORATIONS)
     {
       if (myActive)
         return summer ? -2 : 1;
       else
         return summer ? 2 : 0;
     }
     else if (!m_me && jonesesChoice == CHOICE_XMAS_DECORATIONS)
     {
       if (jonesesActive)
         return summer ? -2 : 2;
       else
         return summer ? 1 : 0;
     }
     else if (m_me && myChoice == CHOICE_POOL && itemActive(CHOICE_POOL, false))
     {
       // When the Joneses already have a pool, always -1
       return myActive ? -1 : 1;
     }
     
     
     ///////////////
     // Just return the saved payoff if no special cases (negate if deactivating something
     
     if(myActive && jonesesActive)
       return m_payoffsActivateActivate[myChoice][jonesesChoice];
     
     else if (!myActive && !jonesesActive)
       return m_payoffsDeactivateDeactivate[myChoice][jonesesChoice];
     
     else if (!myActive && jonesesActive)
       return m_payoffsDeactivateActivate[myChoice][jonesesChoice];
     
     else if (myActive && !jonesesActive)
       return m_payoffsActivateDeactivate[myChoice][jonesesChoice];
       
     else
       return 0;
   }   
   
   public String getChatter1(int myChoice, int jonesesChoice)
   {
     return getChatter1(myChoice, false, jonesesChoice, false);
   }
   
   public String getChatter1(int myChoice, boolean meActive, int jonesesChoice, boolean jonesesActive)
   {
     String chatter = "";
     
     if (myChoice >= CHOICE_MAX || jonesesChoice >= CHOICE_MAX)
     {
       chatter = "Looks like somebody just moved in beside the Joneses.";
     }
     else if (myChoice >= 0 && jonesesChoice >= 0)
     {
       switch (myChoice)
       {
         case CHOICE_CAR:
           if (choiceJoneses != CHOICE_FLOWERS)
           {
             chatter = meActive ? "Is that car going to be practical with kids?" :
                                  "Guess they couldn't handle that car's awesomeness.";
           }
           else
           {
             chatter = meActive ? "The car's nice, but I love the Joneses' garden more." :
                                  "What car? Look at the new garden at the Joneses'!";
           }
           break;
         case CHOICE_FLOWERS:
           chatter = meActive ? "Kind of a lame garden they planted, eh?" :
                                "They didn't really like gardening anyway.";
           break;
         case CHOICE_PLAY_STRUCTURE:
           chatter = meActive ? "Their kids are going to LOVE playing with that!" :
                                "Darn, they took the play structure away before I could try it.";
           break;
         case CHOICE_POOL:
           if (jonesesChoice == CHOICE_POOL && jonesesActive)
           {
             chatter = meActive ? "Looks like they both put in a pool, but the Joneses' is better." :
                                  "No more pool - but the Joneses are putting in one that's better.";
           }
           else if (jonesesChoice == CHOICE_POOL && !jonesesActive)
           {
             chatter = meActive ? "Guess when it comes to pools we'll take what we can get." :
                                  "No more swimming on this block.";
           }
           else if (meActive)
           {
             chatter = itemActive(CHOICE_POOL, false) ? "Too many pools on the block makes us look bad." :
                                                        "Yay! I can't wait to go swimming in the new pool!";
           }
           else // !meActive
           {
             chatter = itemActive(CHOICE_POOL, false) ? "Good - I like the Joneses pool better anyway." :
                                                        "Aww, too bad - no more pool to swim in.";
           }
           break;
         case CHOICE_XMAS_DECORATIONS:
           if (m_lastChoiceInSummer)
           {
             chatter = meActive ? "Who puts Christmas decorations up THIS early??" :
                                  "Thank goodness they remembered to take those decorations down.";
           }
           else //winter
           {
             chatter = meActive ? "Love their Christmas decorations." :
                                  "Guess they were bored of their decorations early.";
           }
           break;
         case CHOICE_ROOF_COLOR:
           float roofdiff = houseMe.roofDiff(houseJoneses);
           chatter = (roofdiff < maxThreshColorDiff) ? "Who wants the neighbourhood colours to be all the same?" :
                                                       "Love the new unique paint job.";
           break;
         case CHOICE_WALLS_COLOR:
           float walldiff = houseMe.wallDiff(houseJoneses);
           chatter = (walldiff < maxThreshColorDiff) ? "Who wants the neighbourhood colours to be all the same?" :
                                                       "Love the new unique paint job.";
           break;
         default:
           break;
       }
     }
     
     return chatter;
   } 
   
   public String getChatter2(int myChoice, int jonesesChoice)
   {
     return getChatter2(myChoice, false, jonesesChoice, false);
   }
   
   public String getChatter2(int myChoice, boolean meActive, int jonesesChoice, boolean jonesesActive)
   {
     String chatter = "";
     
     if (myChoice >= CHOICE_MAX)
     {
       chatter = "Their yards seem so bare.";
     }
     else if (myChoice >= 0 && jonesesChoice >= 0)
     {
       switch (jonesesChoice)
       {
         case CHOICE_CAR:
           chatter = jonesesActive ? "Did you see the car the Joneses got? Wow!" :
                                     "I heard the Joneses had to sell their car - too much on gas.";
           break;
         case CHOICE_FLOWERS:
           chatter = jonesesActive ? "You can really tell the Joneses love gardening." :
                                     "Shame the Joneses filled in their garden.";
           break;
         case CHOICE_PLAY_STRUCTURE:
           chatter = jonesesActive ? "Why do the Joneses need a play structure when they have no kids?" :
                                     "I guess I would have played on it if they didn't take it away.";
           break;
         case CHOICE_POOL:
           chatter = jonesesActive ? "The Joneses' pool is the best I've ever seen." :
                                     "Aww, man! They Joneses filled in their pool!";
           break;
         case CHOICE_XMAS_DECORATIONS:
           if (m_lastChoiceInSummer)
           {
             chatter = jonesesActive ? "The Joneses put their reindoor out kind of early this year." :
                                       "Glad to see the reindeer go. Finally. In July.";
           }
           else //winter
           {
             chatter = jonesesActive ? "I love Christmas time because I love seeing the decorations!" :
                                       "It's not a bad idea to get a head start on Christmas cleanup.";
           }
           break;
         case CHOICE_ROOF_COLOR:
           float roofdiff = houseMe.roofDiff(houseJoneses);
           chatter = (roofdiff < maxThreshColorDiff) ? "Don't know why the Joneses chose such a similar roof color." :
                                                       "The Joneses' house really stands out now.";
           break;
         case CHOICE_WALLS_COLOR:
           float walldiff = houseMe.wallDiff(houseJoneses);
           chatter = (walldiff < maxThreshColorDiff) ? "Don't know why the Joneses chose such a similar wall color." :
                                                       "The Joneses' house really stands out now.";
           break;
         default:
           break;
       }
     }
     
     return chatter;
   }
   
   public String choiceToString(int choice, boolean active)
   {
     String s = "";
     
     switch (choice)
     {
       case CHOICE_CAR:
         s = active ? "bought a car" : "sold the car";
         break;
       case CHOICE_FLOWERS:
         s = active ? "planted a garden" : "removed the garden";
         break;
       case CHOICE_PLAY_STRUCTURE:
         s = active ? "installed a play structure" : "uninstalled the play structure";
         break;
       case CHOICE_POOL:
         s = active ? "put in a pool" : "filled in the pool";
         break;
       case CHOICE_XMAS_DECORATIONS:
         s = active ? "decorated" : "undecorated";
         break;
       case CHOICE_ROOF_COLOR:
         s = "painted the roof";
         break;
       case CHOICE_WALLS_COLOR:
         s = "painted the walls";
         break;
       default:
         break;
     }
     
     return s;
   }
   
   
   
   // First column will always be "my" choice and second column will always be
   // "Joneses'" choice.  These payoffs may be overridden in some cases (for example,
   // Christmas decorations depend on the season)
   
   private void fillPayoffsForMe()
   {
     /////////////////////////////////////////////////////////////////
     
     // ACTIVATE me and ACTIVATE Joneses
     
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_CAR] = 0;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_FLOWERS] = 0;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_PLAY_STRUCTURE] = 1;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_POOL] = 0;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_XMAS_DECORATIONS] = 1;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_ROOF_COLOR] = 1;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_WALLS_COLOR] = 1;
     
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_CAR] = -2;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_FLOWERS] = -2;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_POOL] = -1;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_XMAS_DECORATIONS] = -1;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_ROOF_COLOR] = -1;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_WALLS_COLOR] = -1;
     
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_CAR] = 2;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_FLOWERS] = 2;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_PLAY_STRUCTURE] = 3;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_POOL] = 2;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_XMAS_DECORATIONS] = 3;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_ROOF_COLOR] = 3;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_WALLS_COLOR] = 3;
     
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_CAR] = 1;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_FLOWERS] = 1;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_PLAY_STRUCTURE] = 1;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_POOL] = -2;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_XMAS_DECORATIONS] = 1;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_ROOF_COLOR] = 1;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_WALLS_COLOR] = 1;
     
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_CAR] = 0;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_FLOWERS] = 0;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_POOL] = 0;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_CAR] = 0;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_FLOWERS] = 0;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_POOL] = 0;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_CAR] = 0;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_FLOWERS] = 0;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_POOL] = 0;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     /////////////////////////////////////////////////////////////////
     
     // DEACTIVATE me DEACTIVATE Joneses
     
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_CAR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_FLOWERS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_PLAY_STRUCTURE] = -1;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_POOL] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_XMAS_DECORATIONS] = -1;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_ROOF_COLOR] = -1;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_WALLS_COLOR] = -1;
     
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_CAR] = 2;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_FLOWERS] = 2;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_PLAY_STRUCTURE] = 2;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_POOL] = 1;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_XMAS_DECORATIONS] = 1;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_ROOF_COLOR] = 2;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_WALLS_COLOR] = 2;
     
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_CAR] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_FLOWERS] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_PLAY_STRUCTURE] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_POOL] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_XMAS_DECORATIONS] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_ROOF_COLOR] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_WALLS_COLOR] = -3;
     
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_CAR] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_FLOWERS] = -1;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_PLAY_STRUCTURE] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_POOL] = 1;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_XMAS_DECORATIONS] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_ROOF_COLOR] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_WALLS_COLOR] = -2;
     
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_CAR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_FLOWERS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_POOL] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_CAR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_FLOWERS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_POOL] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_CAR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_FLOWERS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_POOL] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     /////////////////////////////////////////////////////////////////
     
     // DEACTIVATE me ACTIVATE Joneses
     
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_CAR] = 0;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_FLOWERS] = 0;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_PLAY_STRUCTURE] = -1;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_POOL] = 0;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_XMAS_DECORATIONS] = -1;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_ROOF_COLOR] = -1;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_WALLS_COLOR] = -1;
     
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_CAR] = 2;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_FLOWERS] = 2;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_PLAY_STRUCTURE] = 2;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_POOL] = 1;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_XMAS_DECORATIONS] = 1;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_ROOF_COLOR] = 2;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_WALLS_COLOR] = 2;
     
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_CAR] = -3;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_FLOWERS] = -3;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_PLAY_STRUCTURE] = -3;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_POOL] = -3;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_XMAS_DECORATIONS] = -3;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_ROOF_COLOR] = -3;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_WALLS_COLOR] = -3;
     
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_CAR] = 0;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_FLOWERS] = -1;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_PLAY_STRUCTURE] = -2;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_POOL] = 1;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_XMAS_DECORATIONS] = -2;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_CAR] = 0;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_FLOWERS] = 0;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_POOL] = 0;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_CAR] = 0;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_FLOWERS] = 0;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_POOL] = 0;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_CAR] = 0;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_FLOWERS] = 0;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_POOL] = 0;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     /////////////////////////////////////////////////////////////////
     
     // ACTIVATE me DEACTIVATE Joneses
     
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_CAR] = 0;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_FLOWERS] = 0;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_PLAY_STRUCTURE] = 1;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_POOL] = 0;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_XMAS_DECORATIONS] = 1;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_ROOF_COLOR] = 1;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_WALLS_COLOR] = 1;
     
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_CAR] = -1;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_FLOWERS] = -1;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_POOL] = -1;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_XMAS_DECORATIONS] = -1;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_ROOF_COLOR] = -1;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_WALLS_COLOR] = -1;
     
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_CAR] = 2;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_FLOWERS] = 2;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_PLAY_STRUCTURE] = 4;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_POOL] = 3;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_XMAS_DECORATIONS] = 3;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_ROOF_COLOR] = 3;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_WALLS_COLOR] = 3;
     
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_CAR] = 0;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_FLOWERS] = -1;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_PLAY_STRUCTURE] = 2;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_POOL] = -1;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_XMAS_DECORATIONS] = 2;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_ROOF_COLOR] = 2;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_WALLS_COLOR] = 2;
     
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_CAR] = 0;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_FLOWERS] = 0;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_POOL] = 0;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_CAR] = 0;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_FLOWERS] = 0;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_POOL] = 0;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_CAR] = 0;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_FLOWERS] = 0;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_POOL] = 0;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_WALLS_COLOR] = 0;
   }
   
   
   
   private void fillPayoffsForJoneses()
   {
     
     /////////////////////////////////////////////////////////////////
     
     // ACTIVATE me ACTIVATE Joneses
     
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_CAR] = 2;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_FLOWERS] = 3;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_PLAY_STRUCTURE] = -3;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_POOL] = 2;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateActivate[CHOICE_CAR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_CAR] = 2;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_FLOWERS] = 3;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_PLAY_STRUCTURE] = -2;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_POOL] = 3;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateActivate[CHOICE_FLOWERS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_CAR] = 2;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_FLOWERS] = 2;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_PLAY_STRUCTURE] = -3;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_POOL] = 1;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_XMAS_DECORATIONS] = -2;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_CAR] = 2;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_FLOWERS] = 3;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_PLAY_STRUCTURE] = -1;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_POOL] = 2;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateActivate[CHOICE_POOL][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_CAR] = 2;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_FLOWERS] = 3;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_PLAY_STRUCTURE] = -1;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_POOL] = 3;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_CAR] = 2;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_FLOWERS] = 3;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_PLAY_STRUCTURE] = -1;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_POOL] = 3;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateActivate[CHOICE_ROOF_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_CAR] = 2;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_FLOWERS] = 3;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_PLAY_STRUCTURE] = -1;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_POOL] = 3;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateActivate[CHOICE_WALLS_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     /////////////////////////////////////////////////////////////////
     
     // DEACTIVATE me DEACTIVATE Joneses
     
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_CAR] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_FLOWERS] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_PLAY_STRUCTURE] = 1;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_POOL] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_CAR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_CAR] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_FLOWERS] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_PLAY_STRUCTURE] = 2;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_POOL] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_FLOWERS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_CAR] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_FLOWERS] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_PLAY_STRUCTURE] = 3;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_POOL] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_CAR] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_FLOWERS] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_PLAY_STRUCTURE] = 3;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_POOL] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_POOL][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_CAR] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_FLOWERS] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_PLAY_STRUCTURE] = 1;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_POOL] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_CAR] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_FLOWERS] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_PLAY_STRUCTURE] = 1;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_POOL] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_CAR] = -2;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_FLOWERS] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_PLAY_STRUCTURE] = 1;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_POOL] = -3;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     /////////////////////////////////////////////////////////////////
     
     // DEACTIVATE me ACTIVATE Joneses
     
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_CAR] = 2;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_FLOWERS] = 3;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_PLAY_STRUCTURE] = 0;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_POOL] = 2;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_CAR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_CAR] = 2;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_FLOWERS] = 2;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_PLAY_STRUCTURE] = -2;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_POOL] = 2;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_FLOWERS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_CAR] = 3;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_FLOWERS] = 3;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_PLAY_STRUCTURE] = -1;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_POOL] = 4;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_PLAY_STRUCTURE][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_CAR] = 3;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_FLOWERS] = 3;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_PLAY_STRUCTURE] = -3;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_POOL] = 4;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_POOL][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_CAR] = 2;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_FLOWERS] = 3;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_PLAY_STRUCTURE] = -2;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_POOL] = 3;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_XMAS_DECORATIONS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_CAR] = 2;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_FLOWERS] = 3;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_PLAY_STRUCTURE] = -2;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_POOL] = 3;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_ROOF_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_CAR] = 2;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_FLOWERS] = 3;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_PLAY_STRUCTURE] = -2;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_POOL] = 3;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsDeactivateActivate[CHOICE_WALLS_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     /////////////////////////////////////////////////////////////////
     
     // ACTIVATE me DEACTIVATE Joneses
     
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_CAR] = -2;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_FLOWERS] = -3;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_PLAY_STRUCTURE] = 2;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_POOL] = -2;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateDeactivate[CHOICE_CAR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_CAR] = -1;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_FLOWERS] = -2;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_PLAY_STRUCTURE] = 2;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_POOL] = -2;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateDeactivate[CHOICE_FLOWERS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_CAR] = -1;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_FLOWERS] = -4;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_PLAY_STRUCTURE] = 1;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_POOL] = -2;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateDeactivate[CHOICE_PLAY_STRUCTURE][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_CAR] = -1;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_FLOWERS] = -1;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_PLAY_STRUCTURE] = 2;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_POOL] = -2;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateDeactivate[CHOICE_POOL][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_CAR] = -1;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_FLOWERS] = -2;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_PLAY_STRUCTURE] = 3;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_POOL] = -2;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateDeactivate[CHOICE_XMAS_DECORATIONS][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_CAR] = -1;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_FLOWERS] = -2;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_PLAY_STRUCTURE] = 3;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_POOL] = -2;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateDeactivate[CHOICE_ROOF_COLOR][CHOICE_WALLS_COLOR] = 0;
     
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_CAR] = -1;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_FLOWERS] = -2;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_PLAY_STRUCTURE] = 3;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_POOL] = -2;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_XMAS_DECORATIONS] = 0;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_ROOF_COLOR] = 0;
     m_payoffsActivateDeactivate[CHOICE_WALLS_COLOR][CHOICE_WALLS_COLOR] = 0;
   }
 }
