import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Robot here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Robot extends Actor
{
    /**
     * Act - do whatever the Robot wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    private GreenfootImage robotimage1;
    private GreenfootImage robotimage2;
    private GreenfootImage gameoverimage;
    private int vidas;
    private int puntuacion;
    private int pizzaEaten;
    private int animationCounter = 0;
    
    public void act()
    {
        robotMovement();
        detectWallCollision();
        detectBlockCollision();
        detectHome();
        eatPizza();
    }
    
    public Robot(){
        robotimage1 = new GreenfootImage("man01.png");
        robotimage2 = new GreenfootImage("man02.png");
        setImage(robotimage1);
        gameoverimage = new GreenfootImage("gameover.png");
        
        vidas = 3;
        puntuacion = 0;
        pizzaEaten = 0;
    }
    
    public void robotMovement(){
        boolean moved = false;
        
        if(Greenfoot.isKeyDown("right")){
            move(5);
            moved = true;
        }
        if(Greenfoot.isKeyDown("left")){
            move(-5);
            moved = true;
        }
        
        if(Greenfoot.isKeyDown("up")){
            setLocation(getX(), getY() -4);
            moved = true;
        }
        if(Greenfoot.isKeyDown("down")){
            setLocation(getX(), getY() + 4);
            moved = true;
        }
        
        if(moved){
            animate();
        }
    }
    
    public void detectWallCollision(){
        if (isTouching(Wall.class)){
            Greenfoot.playSound("hurt.wav");
            setLocation(50,50);
            removeLife();
        }
    }
    
        public void detectBlockCollision(){
        if (isTouching(Block.class)){
            Greenfoot.playSound("hurt.wav");
            setLocation(50,50);
            removeLife();
        }
    }
    
    public void detectHome(){
        if (isTouching(Home.class)){
            if(getWorld().getObjects(Pizza.class).size() == 0){
            Greenfoot.playSound("yippee.wav");
            setLocation(50,50);
            increaseScore();
        }
    }
    }
    
    public void eatPizza(){
        if (isTouching(Pizza.class)){
            removeTouching(Pizza.class);
            Greenfoot.playSound("eat.wav");
            pizzaEaten++;
        }
    }
    
    public void removeLife(){
        vidas--;
        showStatus();
        testEndGame();
    }
    
    public void animate(){
        animationCounter++;
        if(animationCounter >= 5){
        if(getImage() == robotimage1){
            setImage(robotimage2);
            
        } else{
            setImage(robotimage1);
        }
        animationCounter = 0;
    }
    
}
    
    public void testEndGame(){
        if (vidas <= 0){
            setImage(gameoverimage);
            Greenfoot.stop();
        }
    }
    
    public void increaseScore(){
        puntuacion++;
        showStatus();
    }
    
    public void showStatus(){
        World world = getWorld();
        if (world instanceof RobotWorld){
            ((RobotWorld) world).showText("Vidas: " + vidas + " Puntuacion: " + puntuacion, 71, 554);
        }
    }
}
