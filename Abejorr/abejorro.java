import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class abejorro here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class abejorro extends Actor
{
    /**
     * Act - do whatever the abejorro wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        int numero = Greenfoot.getRandomNumber(10);
        
        if(numero < 5){
            turn(35);
        } else {
            turn(2);
        }
    }
}
