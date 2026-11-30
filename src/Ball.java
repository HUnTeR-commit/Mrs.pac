/*
 *	Directions: extend the Brick class and use the Brick methods
 *
 *				Override the paint method to draw a Ball
 *				
 *				Make an xSpeed and a ySpeed instance variable in order to make the ball bounce
 *				
 *				Create a Ball constructor, using the Paddle constructor as an example, it can still take
 *				in just one speed, then set both instance variables to that one speed.
 *				
 *				Create a bounce method that keeps the ball on the screen but bounces around the screen.
 *				Do NOT test if the ball is touching the bricks or the paddle in this method, you will do that
 *				in the game logic in BreakOut.java.
 *
 *				Go to BreakOut and do Step 2 and test it in the runner.
 *
 *				
 */

import java.awt.*;

public class Ball extends Brick
{
    private int xSpeed;
    private int ySpeed;
    //Look at Paddle and Brick
    //use those classes as examples
    //to create the Ball class
    public Ball( int ex, int wy, int wd, int ht, int sp)
    {
        //write the code for the Paddle constructor
        //must have a super constructor call
        //super call must be first
        super(ex, wy, wd, ht);
        xSpeed = sp;
        ySpeed = sp;
    }

    public void move(){
            setX(getX() + xSpeed);
            setY(getY() + ySpeed);
    }
    public void setXSpeed(int sp){
        xSpeed = sp;
    }
    public void setYSpeed(int sp){
        ySpeed = sp;
    }
    public int getXSpeed(){
        return xSpeed;
    }
    public int getYSpeed(){
        return ySpeed;
    }
    public void bounce(){
        if (getX() + getW() > 800 || getX() + getW() < 0){
            xSpeed = -xSpeed;
        }
        if (getY() > 600){
            ySpeed = 0;
            xSpeed = 0;
        }
        if (getY() + getH() < 0){
            ySpeed = -ySpeed;
        }

    }


    public void paint( Graphics window )
    {
        window.drawString("Ball Class ", 50, 150 );

        //Draw the Ball with graphics methods
        //or use an Image

        window.setColor(Color.RED);
        window.fillOval(getX(), getY(), getW(), getH());
        window.setColor(Color.BLACK);
        window.drawOval(getX(), getY(), getW(), getH());

        //Find an Image for your Paddle.
		/*
		Graphics2D g2 = (Graphics2D) window;
    	Image img1 = Toolkit.getDefaultToolkit().getImage("paddle.png"); //use .gif or .png, you can choose the image
    	g2.drawImage(img1, getX(), getY(), getW(), getH(), this);
    	*/
    }
}