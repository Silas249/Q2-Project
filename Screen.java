import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;


import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;
import java.awt.Font;


// This class makes screen for the game
public class Screen extends JPanel implements KeyListener{



	// set up a font object
	private Font font;
	//game object
	private SwordGame game;


	// Constructor that initializes a Screen object
	public Screen() {
        setLayout(null);
        setFocusable(true);
		addKeyListener(this);
		// set the font
		font = new Font("Arial", Font.BOLD, 50); 
		//game set
		game= new SwordGame(font);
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
		//draws game
		game.runGame(g);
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
			
		    //repaint the graphics drawn
		    repaint();
		}
	}


	// Interpret key clicks
	@Override
	public void keyPressed(KeyEvent e) {
		//start screen remove with space bar
		if (e.getKeyCode() == 32) {
			game.changeLevel(1, true);
		}
		//9 goes from level 1 to 2
		else if(e.getKeyCode() == 57){
			game.changeLevel(2, true);
		}
		if (game.getLevel()==1||game.getLevel()==2){
			if (e.getKeyCode()==68){
				game.changeFace(1);
			}
			if (e.getKeyCode()==83){
				game.changeFace(2);
			}
			if (e.getKeyCode()==65){
				game.changeFace(3);
			}
		}
		
	}


	@Override
	public void keyReleased(KeyEvent e) {
		if (e.getKeyCode() == 65/*a*/||e.getKeyCode() == 83/*s*/||e.getKeyCode() == 68/*d*/){
			game.changeFace(0);
		}
	}
	@Override
	public void keyTyped(KeyEvent e) {}
	
	
}