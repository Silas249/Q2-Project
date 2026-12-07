import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;

import java.awt.Font;

public class SwordGame{
    //Set Enemy Array
    private Enemy[] wave;
    //Set player
    private Qeulpolopfthnplu q;
    //level
    private int level, face;
    //font
    private Font font;
    //colors
    private Color black, white, roadGrey;
    //constructor
    public SwordGame(Font font){
        //set placeholder
        wave= new Enemy[1];
        //set face
        face=0;
        //set level
        level=0;
        //set character
        q= new Qeulpolopfthnplu(3);
        //set font
        this.font=font;
        //set colors
        black=new Color(0,0,0);
        white=new Color(255,255,255);
    }
    //Does Everything, calls everything, 
    public void runGame(Graphics g){
        //start screen code
        if (level==0){
            StartScreen(g);
        }
        // level 1 code
        else if(level==1){
            //enemies for level 1
            if(wave.length!=20){
                wave= new Enemy[20];
                for(int i=0;i<20;i++){
                    wave[i]= new Enemy(i);
                }
            }
            //draw background
            drawBackground(g);
        }
    }
    //Start Screen
    private void StartScreen(Graphics g){
        g.setColor(black);
        g.fillRect(0,0,800,800);
        g.setColor(white);
        g.drawString("The Idiots have taken over the world.",100,100);
        g.drawString("Your estimated IQ of 1,000,000,000,000 allows you to be worthy of the Sword of Smartness, the Bane of All Dim Bulbs",100,200);
        g.drawString("I will give you the Armor of Critical Thinking, it can endure the mental anguish of interacting with the idiots thrice.",100,300);
        g.drawString("After, I will make no guarantees.",100,400);
        g.drawString("Purify the World, Qeulpolopfthnplu.",330,500);
        g.drawString("Make them Smart again.",360,600);

    }
    //Draw Background
    private void drawBackground(Graphics g){
        //the player
        q.drawPlayer(g, face);
    }
    //face is 0 for north, 1 for east, 2 for south, 3 for west
    //change face
    public void changeFace(int face){
        this.face=face;
    }
    public void changeLevel(int target, boolean check){
        if((level+1==target) || (!check)){
            level=target;
        }
    }
    public int getLevel(){
        return level;
    }
}