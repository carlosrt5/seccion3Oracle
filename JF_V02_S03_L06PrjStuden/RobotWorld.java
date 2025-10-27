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
    public RobotWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 600, 1); 
        
        prepare();
    
    }
    
    private void prepare(){
        
        addObject(new Robot(), 48, 50);
        
        addObject(new Wall(), 48, 147);
        addObject(new Wall(), 152, 147);
        addObject(new Wall(), 266, 147);
        addObject(new Wall(), 587, 147);
        addObject(new Wall(), 692, 147);
        addObject(new Wall(), 791, 147);
        
        addObject(new Block(), 427, 145);
        
        addObject(new Home(), 751, 552);
        
        addObject(new ScorePanel(), 71, 554);
        
        addObject(new Pizza(), 720, 46);
        addObject(new Pizza(), 433, 38);
        addObject(new Pizza(), 183, 302);
        addObject(new Pizza(), 682, 312);
        addObject(new Pizza(), 417, 537);
    }
    
}
