import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class game here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class game extends Actor
{
    /**
     * Act - do whatever the game wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        move(7);
        turn(18);
        setLocation(200, 100);
        
        int x = getX();
        int y = getY();
        boolean edge = isAtEdge();
    }
}
