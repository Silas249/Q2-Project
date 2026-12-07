import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;

public class Qeulpolopfthnplu{
    //instance vars
    private int health;
    private Color beige, grey, green, brown, gold;
    public Qeulpolopfthnplu(int health){
        this.health=health;
        beige= new Color(196, 164, 132);
        green= new Color(0,255,0);
        brown= new Color(96,59,42);
        gold= new Color(255,215,0);
    }
    
    //draw player
    public void drawPlayer(Graphics g, int face){
        g.setColor(green);
        if(face==0){
            //body
            g.fillRect(360,370,80,40);
            //hilt
            g.setColor(gold);
            g.fillRect(415,345,10,20);
            g.setColor(brown);
            g.fillRect(405,345,30,10);
            //sword
            g.setColor(gold);
            g.fillRect(412,285,16,60);
        }
        else if(face==1){
            //body
            g.fillRect(390,360,40,80);
            //hilt
            g.setColor(gold);
            g.fillRect(415,345,20,10);
            g.setColor(brown);
            g.fillRect(405,345,30,10);
            //sword
            g.setColor(gold);
            g.fillRect(412,285,16,60);
        }
        else if(face==2){
            g.fillRect(360,390,80,40);
        }
        else if(face==3){
            g.fillRect(370,360,40,80);
            
        }
        g.setColor(beige);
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