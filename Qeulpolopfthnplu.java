import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;

public class Qeulpolopfthnplu{
    //instance vars
    private int health;
    private Color beige, lightGrey, green, brown, gold;
    public Qeulpolopfthnplu(int health){
        this.health=health;
        beige= new Color(196, 164, 132);
        green= new Color(0,255,0);
        brown= new Color(96,59,42);
        gold= new Color(255,215,0);
        lightGrey= new Color(200, 200, 200);
    }
    
    //draw player
    public void drawPlayer(Graphics g, int face){
        g.setColor(green);
        if(face==0){
            //body
            g.fillRect(360,370,80,40);
            //sword
            g.setColor(gold);
            g.fillRect(412,285,16,60);
            //cool
            g.setColor(lightGrey);
            g.fillRect(418,290,4,60);
            //hilt
            g.setColor(gold);
            g.fillRect(415,345,10,20);
            g.setColor(brown);
            g.fillRect(405,345,30,10);
        }
        else if(face==1){
            //body
            g.fillRect(390,360,40,80);
            //sword
            g.setColor(gold);
            g.fillRect(455,412,60,16);
            //cool thing
            g.setColor(lightGrey);
            g.fillRect(450,418,60,4);
            //hilt
            g.setColor(gold);
            g.fillRect(435,415,20,10);
            g.setColor(brown);
            g.fillRect(445,405,10,30);
        }
        else if(face==2){
            //body
            g.fillRect(360,390,80,40);
            //sword
            g.setColor(gold);
            g.fillRect(372,455,16,60);
            //cool
            g.setColor(lightGrey);
            g.fillRect(378,450,4,60);
            //hilt
            g.setColor(gold);
            g.fillRect(375,435,10,20);
            g.setColor(brown);
            g.fillRect(365,445,30,10);
        }
        else if(face==3){
            g.fillRect(370,360,40,80);
            
            //sword
            g.setColor(gold);
            g.fillRect(285,372,60,16);
            //cool thing
            g.setColor(lightGrey);
            g.fillRect(291,378,60,4);
            //hilt
            g.setColor(gold);
            g.fillRect(345,375,20,10);
            g.setColor(brown);
            g.fillRect(345,365,10,30);
            
        }
        g.setColor(beige);
        g.fillOval(380,380,40,40);
        
    }
    //get health
    public int getHealth(){
        return health;
    }
    //set health
    public void setHealth(int newHealth){
        health=newHealth;
    }
    //reduce health by one
    public void hit(){
        health-=1;
    }
}