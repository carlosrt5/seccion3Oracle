import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Plane here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Plane extends Actor
{
    /**
     * Act - do whatever the Plane wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        handleMovement();
        rocketCollision();
        grabBarrel();
    }
    
        public void handleMovement(){    
        
        move(2);
        
        if(Greenfoot.isKeyDown("left")){
            turn(-2);
        }
        if(Greenfoot.isKeyDown("right")){
            turn(2);
        }
        

        
    }
    
         public void rocketCollision(){
             if(isTouching(Rocket.class)){
                 setLocation(getWorld().getWidth() / 2, getWorld().getHeight() / 2);
             }
         }
         
         public void grabBarrel(){
             if(isTouching(Barrel.class)){
                 removeTouching(Barrel.class);
                 
                 Barrel newBarrel = new Barrel();
                 int worldWidth = getWorld().getWidth();
                 int worldHeight = getWorld().getHeight();
                 int x = Greenfoot.getRandomNumber(worldWidth - 20) + 10;
                 int y = Greenfoot.getRandomNumber(worldHeight - 20) + 10;
                 
                 getWorld().addObject(newBarrel, x, y);
             }
         }
}
