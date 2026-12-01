import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;


import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.Font;


// This class creates and draws a rainy day scene on a JPanel
public class Screen extends JPanel implements KeyListener{


	// used to set up a timer based on System time
	private StopWatch watch;
	// set up a font object
	private Font font;
	//boolean begin
	private boolean begin;
	// level var
	private int level;
	//game object
	private SwordGame game;


	// Constructor that initializes a Screen object
	public Screen() {
        setLayout(null);
        setFocusable(true);
		addKeyListener(this);
		// set the font
		font = new Font("Arial", Font.BOLD, 50); 
		game= new swordGame();

		


		// instantiate / initialize instance variables
		watch = new StopWatch();
		}
	
	// JPanel method that sets the size of the JPanel
	@Override
	public Dimension getPreferredSize() {
		//Sets the size of the panel
		return new Dimension(800,800);
	}


	// JPanel method that invokes methods that draw on the JPanel
	@Override
	public void paintComponent(Graphics g){
		super.paintComponent(g);
		
		
	}




	// Method runs continuously to simulate object movement
	public void animate(){
		while(true){
			//wait for .01 second
			try {
			    Thread.sleep(10);
			} catch(InterruptedException ex) {
			    Thread.currentThread().interrupt();
			}
			runGame(g, level, watch);
		    //repaint the graphics drawn
		    repaint();
		}
	}


	// Interpret key clicks
	@Override
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == 32) {    // space bar
			if (!begin){
				watch.start();
            	begin=true;
			}
		}


	}


	@Override
	public void keyReleased(KeyEvent e) {}
	@Override
	public void keyTyped(KeyEvent e) {}
	
	
}