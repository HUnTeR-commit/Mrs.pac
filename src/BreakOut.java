import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

class BreakOut extends JPanel implements Runnable, KeyListener
{
	private boolean[] keys; // this stores booleans for when a key is pressed or not.

	//step 1
	// define a Paddle
    private Paddle hunt;

	//step 2
	// define a Ball
    private Ball greg;

	//step 3
	// define an ArrayList of Brick
	// this is the list of bricks that are 
	// to be drawn on the screen
    private ArrayList<Brick> bricks;
      

	public BreakOut() // create all instance in here
	{
		setBackground(Color.WHITE);

		//make the keys array big enough to store all keys pressed
		keys = new boolean[3];		// scroll down to see the keyPressed method

      
		//Step 1
		//initialize the Paddle
        hunt = new Paddle(350,500,100,10,50);
		//put the paddle close to the bottom of the screen.


		//Step 2
		//initialize the Ball
        greg= new Ball(350,400,50,50,1);


		//Step 3
		//make an ArrayList of Bricks
        bricks = new ArrayList<Brick>();


		//Step 4
		//use loops to add Bricks to your ArrayList< Brick >
		// 	each brick will need to have different x & y coordinates, but same width and height
		// 	the x & y coordinates should be based on the width and height you choose
        int g = 20;
        int l = 20;
        for (int i = 0; i < 3; i++){
            if (i >= 1){
                g = 20;
                l+=100;
            }
            for (int c = 0; c < 8; c++){
                bricks.add(new Brick(g,l,50,50));
                g+=100;
            }
        }



		//DO NOT TOUCH these 3 lines
		//these lines load the listener that listens for the keyboard presses
		addKeyListener( this );   	//
		setFocusable( true );		// Do NOT DELETE these three lines
		new Thread(this).start();	//
	}

	public void paint( Graphics window )// all other paint methods and game logic goes in here.
	{
		window.setColor(Color.WHITE); window.fillRect( 0,0, 800, 600); // makes the background white
		window.setColor(Color.BLACK); window.drawRect( 0,0, 800, 600); // draws a black box around the outside

		window.setColor(Color.BLUE); // to change fonts, color, etc: go to the Graphics Intro Folder

		if(keys[0]) // space is pressed
		{
            greg.move();
            greg.bounce();
			//You will add code here for the ball.			
		}
		if(keys[1]) // Left Arrow is pressed
		{
			//move the paddle left
            hunt.moveLeft();
			keys[1] = false;
		}
		if(keys[2]) // Right Arrow is pressed
		{	
			//move the paddle right
            hunt.moveRight();
			keys[2] = false;
		}

        if (hunt.intersects(greg)){
            greg.setYSpeed(greg.getYSpeed() * -1);
        }

        for (Brick s : bricks){
            if (s.intersects(greg)){
                greg.setYSpeed(greg.getYSpeed() * -1);
                bricks.remove(s);
            }
        }
        if (greg.getYSpeed() == 0){
            window.setColor(Color.BLACK); window.fillRect( 0,0, 800, 600);
        }


		//step 1 - draw a Paddle
        hunt.paint(window);

		//step 2 - draw a Ball
        greg.paint(window);


		//step 3 -draw the bricks
        for (Brick s : bricks){
            s.paint(window);
        }

	}	

	// only edit if you would like to add more key functions
	public void keyPressed(KeyEvent e)
	{   
		
		if( e.getKeyCode()  == KeyEvent.VK_SPACE )
		{
			keys[0]=true;
		}
		
		if( e.getKeyCode()  == KeyEvent.VK_LEFT )
		{
			keys[1]=true;
		}
		
		if( e.getKeyCode()  == KeyEvent.VK_RIGHT )
		{
			keys[2]=true;
		}					
	}

	// do not edit anything from this point on!!!
	public void keyTyped(KeyEvent e)
	{
		keyPressed( e );			
	}		
	public void keyReleased(KeyEvent e)	{

    }
	
	public void run()
	{
		try
		{
			while( true )
			{	
			   Thread.sleep( 10 );
			   repaint();
			}
		}
		catch( Exception e )
		{			
		}
	}
}