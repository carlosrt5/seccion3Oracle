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
    
    private int score;
    private int lives;
    
    public Barrelworld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 600, 1);
        setBackground("wet-blue.jpg");
        
        for (int i = 0; i < 3; i++){
            int x = Greenfoot.getRandomNumber(getWidth());
            int y = Greenfoot.getRandomNumber(getHeight());
        addObject(new Barrel(250), x, y);
    }
        
        for (int i = 0; i< 3; i++){
            int x = Greenfoot.getRandomNumber(getWidth());
            int y = Greenfoot.getRandomNumber(getHeight());
        addObject(new Rocket(), x, y);
    }
        
        addObject(new Plane(), 400, 300);
        
        lives = 3;
        score = 0;
        
        showText("score: " + score, 60, 585);
        showText("lives: " + lives, 60,570);
    }
    
    public void updateScore(){
        score++;
        showText("Score: " + score, 60, 585);
    }
    
    public void removeLife(){
        lives--;
        showText("Lives: " + lives, 60, 570);
        
        if(lives <= 0 ){
            showText("GAME OVER", getWidth()/2, getHeight()/2);
            Greenfoot.stop();
        }
    }
    
}
