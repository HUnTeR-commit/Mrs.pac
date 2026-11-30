import java.awt.*;
import javax.swing.*;

public class ClassTester extends JPanel
{
    //instance variables
    

    //step 1 - define a Brick
    private Brick will;


    //step 2 - define a Paddle
    private Paddle hunt;


    //step 3 - define a Ball
    private Ball greg;


    public ClassTester()
    {
        // create all instance variables here
        setBackground(Color.WHITE);


        //step 1 - initialize - make a new Brick
        will = new Brick(50,50,50,50);


        //step 2 - initialize - make a new Paddle
        hunt = new Paddle(350,500,100,10,50);


        //step 3 - initialize - make a new Ball
        greg = new Ball(350,400,50,50,3);

        

        //DO NOT DELETE
        setFocusable( true );
    }

	// all other paint methods and game logic goes in here.
    public void paint( Graphics window )
    {
    	// makes the background white
        window.setColor(Color.WHITE); window.fillRect( 0,0, 800, 600); 
        	
        // draws a black box around the outside
        window.setColor(Color.BLACK); window.drawRect( 0,0, 800, 600); 

		// to change fonts, color, etc: go to the Graphics Intro Folder
        window.setColor(Color.BLUE); 
        	

        window.drawString("Class Tester - test all classes here FIRST", 50, 30 );
        

        //step 1 - draw a Brick - call Brick's paint
        will.paint(window);


        //step 2 - draw a Paddle - call Paddle's paint
        hunt.paint(window);


        //step 3 - draw a Ball - call Ball's paint
        greg.paint(window);
        

		repaint();   //refresh the window
    }
}