import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;

public class Qeulpolopfthnplu{
    //instance vars
    private int health;
    private Color beige, grey, green;
    public Qeulpolopfthnplu(int health){
        this.health=health;
        beige= new Color(245, 245, 220);
        green= new Color(0,255,0);
    }
    
    //draw player
    public void drawPlayer(Graphics g, int face){
        if(face==0){
            g.fillRect(0,0,0,0);
        }
        g.fillOval(380,380,40,40);
    }
    //get health
    public int getHealth(){
        return health;
    }
    //reduce health by one
    public void hit(){
        health-=1;
    }
}