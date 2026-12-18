import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Dimension;

import java.awt.Font;

public class SwordGame{
    /*
	get bigger font
	Font currentFont = g.getFont();
	Font biggerFont = currentFont.deriveFont(24.0f); // Must be a float (add 'f')
	g.setFont(biggerFont);
	*/
    //Set Enemy Array
    private Enemy[] wave;
    //Set player
    private Qeulpolopfthnplu q;
    //level, points, face
    private int level, face, points;
    //font
    private Font font;
    //colors
    private Color black, white, roadGrey, red, blue, lightBlue, green, lightGreen;
    //constructor
    public SwordGame(){
        //set placeholder
        wave= new Enemy[1];
        //set face
        face=0;
        //set level
        level=0;
        //set points
        //-20 for getting hit
        //+10 for every enemy cleared
        points=0;
        //set character
        q= new Qeulpolopfthnplu(3);
        //set points
        //set font
        font = new Font("Arial", Font.BOLD, 50);
        //set colors
        black=new Color(0,0,0);
        white=new Color(255,255,255);
        roadGrey=new Color(107, 110, 112);
        red=new Color(255,0,0);
        blue=new Color(28, 112, 200);
        lightBlue=new Color(173, 216, 230);
        green=new Color(56, 128, 4);
        lightGreen=new Color(124, 252, 0);
    }
    //Does Everything, calls everything, 
    public void runGame(Graphics g){
        //start screen code
        if (level==0){
            StartScreen(g);
        }
        //end screen
        else if(level==3 || q.getHealth()==0){
            endScreen(g);
        }
        // level 1 code
        else if(level==1){
            //enemies for level 1
            if(wave.length!=20){
                wave= new Enemy[20];
                for(int i=0;i<20;i++){
                    wave[i]= new Enemy(i, 115);
                }
            }
            //game logic
            for(int i=0;i<20;i++){
                if(wave[i].checkStatus(face)){
                    q.hit();
                    points=-20;
                }
            }
            //draw background
            drawBackground(g);
            //advance
            for(int i=0;i<20;i++){
                wave[i].advance();
            }
            //change level
            for(int i=0;i<20;i++){
                if(wave[i].getDirection()!=4){
                    break;
                }
                if (i==19){
                    q.setHealth(3);
                    level=2;
                }
            }
        }
        // level 2 code
        else if(level==2){
            //enemies for level 2
            if(wave.length!=40){
                wave= new Enemy[40];
                for(int i=0;i<40;i++){
                    wave[i]= new Enemy(i, 90);
                }
            }
            //game logic
            for(int i=0;i<40;i++){
                if(wave[i].checkStatus(face)){
                    q.hit();
                    points=-20;
                }
            }
            //draw background
            drawBackground(g);
            //advance
            for(int i=0;i<40;i++){
                wave[i].advance();
            }
            //change level
            for(int i=0;i<40;i++){
                if(wave[i].getDirection()!=4){
                    break;
                }
                if (i==39){
                    level=3;
                }
            }
        }
    }
    //Start Screen
    private void StartScreen(Graphics g){
        g.setColor(black);
        g.fillRect(0,0,800,800);
        g.setColor(white);
        g.drawString("The Idiots have taken over the world.",100,100);
        g.drawString("Your estimated IQ of 1,000,000,000,000 allows you to be worthy of the Sword of Smartness, the Bane of All Dim Bulbs",100,200);
        g.drawString("I will give you the Armor of Critical Thinking, it can endure the mental anguish of interacting with the idiots twice.",100,300);
        g.drawString("After, I will make no guarantees.",100,400);
        g.drawString("Press WASD to change directions. You cannot turn all the way around in one go.",200,700);
        g.drawString("Purify the World, Qeulpolopfthnplu.",330,500);
        g.drawString("Make them Smart again.",360,600);
        g.drawString("Press SPACE to continue",350,750);

    }
    //End Screen
    private void endScreen(Graphics g){
        g.setColor(black);
        g.fillRect(0,0,800,800);
        g.setColor(white);
        //point calculator
        if(points<=0){
            //level 2
            if (level>1){
                points+=200;
                for(int i=0;i>40;i++){
                    if(wave[i].getDirection()==4){
                        points+=10;
                    }
                    else{
                        break;
                    }
                }
            }
            //level 1
            else{
                for(int i=0;i>20;i++){
                    if(wave[i].getDirection()==4){
                        points+=10;
                    }
                    else{
                        break;
                    }
                }
            }
        }
        if(level==3){
            g.drawString("You won!",380,300);
        }
        else{
            g.drawString("You lose!",380,300);
        }
        String pointPrint= "Points:   " + points;
        g.drawString(pointPrint,380,450);

    }
    //Draw Background
    private void drawBackground(Graphics g){
        //the setting
        g.setColor(roadGrey);
        g.fillRect(300,0,200,800);
        g.fillRect(0,300,800,200);
        if(level==1){
            g.setColor(green);
            g.fillRect(0,0,300,300);
            g.fillRect(500,0,300,300);
            g.fillRect(0,500,300,300);
            g.fillRect(500,500,300,300);
            g.setColor(lightGreen);
        }
        else if(level==2){
            g.setColor(blue);
            g.fillRect(0,0,300,300);
            g.fillRect(500,0,300,300);
            g.fillRect(0,500,300,300);
            g.fillRect(500,500,300,300);
        }
        //the player
        q.drawPlayer(g, face);
        //enemies
        if(level==1){
            for(int i=0;i<20;i++){
                    wave[i].drawEnemy(g);
            }
        }
        if(level==2){
            for(int i=0;i<40;i++){
                    wave[i].drawEnemy(g);
            }
        }
        //UI
        drawUI(g, q.getHealth());
    }
    
      
    //instantiate x and y values in startup
    //Draw UI
    private void drawUI(Graphics g, int health){
        for(int i=0; i<3;i++){
            g.setColor(black);
            //outline
            g.fillRect(15+i*50,15,10,40);
            g.fillRect(15+i*50,15,40,10);
            g.fillRect(45+i*50,15,10,40);
            g.fillRect(15+i*50,45,40,10);
            //center
            if(i<health){
                g.setColor(red);
                g.fillRect(20+i*50,20,30,30);
            }
        }
    }
    //face is 0 for north, 1 for east, 2 for south, 3 for west
    //change face
    public void changeFace(int target){
        if(target+1==face || target-1==face || target+3==face || target-3==face)
        this.face=target;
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