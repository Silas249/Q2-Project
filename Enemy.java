import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;

public class Enemy{
    //direction 4 is dead
    //direction is 0 for north, 1 for east, 2 for south, 3 for west
    private int direction;
    private int distance;
    private Color[] enemyColors=new Color[3];
    public Enemy(int number, int spacing){
        direction=(int)(Math.random()*5);
        distance=1000+number*spacing;
        enemyColors[0]=new Color(110,110,110);//grey
        enemyColors[1]=new Color(0,0,0);//black
        enemyColors[2]=new Color(210,0,0);//red
        
    }
    public int getDirection(){
        return direction;
    }
    public int getDistance(){
        return distance;
    }
    public void advance(){
        if(direction!=4){
            distance-=3;
        }
    }
    //enemy is 80*80 spinning eldritch blob
    public void drawEnemy(Graphics g){
        if(distance<480){
            if(direction==0){
                g.setColor(enemyColors[2]);
                g.fillRect(360,360-distance, 80,80);
            }
            if(direction==1){
                g.setColor(enemyColors[2]);
                g.fillRect(360+distance,360, 80,80);
            }
            if(direction==2){
                g.setColor(enemyColors[2]);
                g.fillRect(360,360+distance, 80,80);
            }
            if(direction==3){
                g.setColor(enemyColors[2]);
                g.fillRect(360-distance,360, 80,80);
            }
        }
        
    }
    public boolean checkStatus(int face){
        if(face==direction && distance<150){
            direction=4;
            return false;
        }
        else if(distance<70 && direction!=4){
            direction=4;
            return true;
        }
        return false;
    }
}