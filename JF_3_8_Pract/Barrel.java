import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Barrel here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Barrel extends Actor
{
    /**
     * Act - do whatever the Barrel wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    private int timer;
    private int maxtime;
    
       public Barrel(int maxtime){
        timer = 0;
        this.maxtime = maxtime - Greenfoot.getRandomNumber(50);
    }
    
    public void act()
    {
        resetBarrel();
    }
    

    
    public void resetBarrel(){
        timer++;
        if (timer > maxtime){
            timer = 0;
            World world = getWorld();
            if (world != null){
                setLocation(Greenfoot.getRandomNumber(world.getWidth()), Greenfoot.getRandomNumber(world.getHeight()));
            }
        }
    }
}
