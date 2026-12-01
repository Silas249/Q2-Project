import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;

public class Qeulpolopfthnplu{
    //instance vars
    private int health, face, swordFace;
    private Color beige, grey, green;
    public Qeulpolopfthnplu(int health){
        this.health=health;
        face=0;
        swordFace=0;
        beige= new Color(245, 245, 220);
        green= new Color(0,255,0);
    }
    //face is 0 for north, 1 for east, 2 for south, 3 for west
    //change face
    public void changeFace(int face){
        this.face=face;
    }
    //draw player
    public void drawPlayer(Graphics g){
        if(face=0){
            g.fillRect(0,0,0,0);
        }
        g.fillOval(380,380,40,40);
    }
    //get face
    public int getFace(){
        return face;
    }
    //get sword face
    public int getSwordFace(){
        return swordFace;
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