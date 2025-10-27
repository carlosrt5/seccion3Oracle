import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class RobotWorld here.
 * 
 * @author (Fernando) 
 * @version (20/10/2025)
 */
public class RobotWorld extends World
{

    /**
     * Constructor for objects of class RobotWorld.
     * 
     */
    
    private int currentMaxTurnSpeed = 2;
    private int currentLevel = 1;
    
    public RobotWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 600, 1); 
        
        prepare();
        
        showText("Level: " + currentLevel, 700, 20);
        showText("Max speed: " + currentMaxTurnSpeed, 700, 40);
    
    }
    
    private void prepare(){
        
        addObject(new Robot(), 48, 50);
        
        addObject(new Wall(), 48, 147);
        addObject(new Wall(), 152, 147);
        addObject(new Wall(), 266, 147);
        addObject(new Wall(), 587, 147);
        addObject(new Wall(), 692, 147);
        addObject(new Wall(), 791, 147);
        
        addObject(new Block(2), 427, 145);
        
        addObject(new Home(), 751, 552);
        
        addObject(new ScorePanel(), 71, 554);
        
        addObject(new Pizza(), 720, 46);
        addObject(new Pizza(), 433, 38);
        addObject(new Pizza(), 183, 302);
        addObject(new Pizza(), 682, 312);
        addObject(new Pizza(), 417, 537);
    }
    
    public void setUpLevel(){
        if (currentLevel == 2){
            currentMaxTurnSpeed++;
            addObject(new Block(currentMaxTurnSpeed), 400, 200);
            addFivePizzas();
        }else if (currentLevel == 3)
        {
            currentMaxTurnSpeed++;
            addObject(new Block(currentMaxTurnSpeed), 600, 300);
            addFivePizzas();
        }
        else if (currentLevel == 4)
        {
            currentMaxTurnSpeed++;
            addObject(new Block(currentMaxTurnSpeed), 200, 400);
            addFivePizzas();
        }

        showText("Level: " + currentLevel, 700, 20);
        showText("Max Speed: " + currentMaxTurnSpeed, 700, 40);
    }
    
        public void increaseLevel()
    {
        currentLevel++;
        setUpLevel();
    }

    private void addFivePizzas()
    {
        for (int i = 0; i < 5; i++)
        {
            int x = Greenfoot.getRandomNumber(getWidth());
            int y = Greenfoot.getRandomNumber(getHeight());
            addObject(new Pizza(), x, y);
        }
    }

    public void removeLife()
    {
        showText("Perdiste", 400, 300);
    }
    
    
}
