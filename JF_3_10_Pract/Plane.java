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
    
    private boolean isGoingFast;
    private int frame = 1;
    
    public void act()
    {
        handleMovement();
        rocketCollision();
        grabBarrel();
        animate();
    }
    
        public void handleMovement(){    
        
        int speed = 2;
        
        if(Greenfoot.isKeyDown("up")){
            speed = 3;
            isGoingFast = true;
            setImage("airplaneFaster.png");
        }else{
            isGoingFast = false;
        }
        
        if(Greenfoot.isKeyDown("left")){
            turn(-2);
        }
        if(Greenfoot.isKeyDown("right")){
            turn(2);
        }

        move(speed);

        
    }
    
         public void rocketCollision(){
             if(isTouching(Rocket.class)){
                 Greenfoot.playSound("Bang.wav");
                 
                 Barrelworld world = (Barrelworld)getWorld();
                 world.removeLife();
                 setLocation(getWorld().getWidth() / 2, getWorld().getHeight() / 2);
             }
         }
         
         public void grabBarrel(){
             if(isTouching(Barrel.class)){
                 removeTouching(Barrel.class);
                 Greenfoot.playSound("Win.wav");
                 
                 Barrelworld world = (Barrelworld)getWorld();
                 world.updateScore();
                 
                 Barrel newBarrel = new Barrel(250);
                 int worldWidth = getWorld().getWidth();
                 int worldHeight = getWorld().getHeight();
                 int x = Greenfoot.getRandomNumber(worldWidth - 20) + 10;
                 int y = Greenfoot.getRandomNumber(worldHeight - 20) + 10;
                 
                 getWorld().addObject(newBarrel, x, y);
             }
         }
         
         
         public void animate(){
             if (isGoingFast){
                 return;
             }
             
             
             if (frame == 1){
                 setImage("airplane1.png");
                 frame = 2;
             } else {
                 setImage("airplane2.png");
                 frame = 1;
             }
         }
}
