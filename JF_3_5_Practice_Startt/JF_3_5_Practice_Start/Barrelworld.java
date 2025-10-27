import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Barrelworld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Barrelworld extends World
{

    /**
     * Constructor for objects of class Barrelworld.
     * 
     */
    public Barrelworld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 600, 1);
        setBackground("wet-blue.jpg");
        
        addObject(new Barrel(), 50, 50);
        addObject(new Rocket(), Greenfoot.getRandomNumber(800),10);
        addObject(new Plane(), 400, 300);
    }
}
