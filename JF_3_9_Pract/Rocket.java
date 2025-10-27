import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Rocket here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Rocket extends Actor
{
    /**
     * Act - do whatever the Rocket wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        move(2);
        reomveAtEdge();
        animate();
    }
    
    public Rocket(){
        setRotation(Greenfoot.getRandomNumber(90) + 45);
    }
    
    public void reomveAtEdge(){
        if(isAtEdge()){
            
            World world = getWorld();
            if(world != null){
                world.addObject(new Rocket(), Greenfoot.getRandomNumber(world.getWidth()), Greenfoot.getRandomNumber(world.getHeight()));
                world.removeObject(this);
            }
        }
    }
    
    private int frame = 1;
    
    public void animate(){
        if(frame==1){
            setImage("rocket1.png");
            frame = 2;
        } else if (frame == 2){
            setImage("rocket2.png");
            frame = 3;
        } else {
            setImage("rocket3.png");
            frame = 1;
        }
    }
}
