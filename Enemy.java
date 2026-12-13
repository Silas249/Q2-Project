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
        direction=(int)(Math.random()*4);
        distance=1000+number*spacing;
        enemyColors[0]=new Color(0,0,0);//black
        enemyColors[1]=new Color(210,0,0);//red
        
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
        int randex;
        if(distance<480){
            if(direction==0){
                //constantly changing color to simulate chaos
                for(int i=0; i<8;i++){
                    for(int j=0;j<8;j++){
                        randex=(int)(Math.random()*2);
                        g.setColor(enemyColors[randex]);
                        g.fillRect(360+j*10,360-distance+i*10,10,10);
                    }
                }
            }
            //east
            if(direction==1){
                //constantly changing color to simulate chaos
                for(int i=0; i<8;i++){
                    for(int j=0;j<8;j++){
                        randex=(int)(Math.random()*2);
                        g.setColor(enemyColors[randex]);
                        g.fillRect(360+distance+j*10,360+i*10,10,10);
                    }
                }
            }
            //south
            if(direction==2){
                //constantly changing color to simulate chaos
                for(int i=0; i<8;i++){
                    for(int j=0;j<8;j++){
                        randex=(int)(Math.random()*2);
                        g.setColor(enemyColors[randex]);
                        g.fillRect(360+j*10,360+distance+i*10,10,10);
                    }
                }
                
            }
            //west
            if(direction==3){
                //constantly changing color to simulate chaos
                for(int i=0; i<8;i++){
                    for(int j=0;j<8;j++){
                        randex=(int)(Math.random()*2);
                        g.setColor(enemyColors[randex]);
                        g.fillRect(360-distance+j*10,360+i*10,10,10);
                    }
                }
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