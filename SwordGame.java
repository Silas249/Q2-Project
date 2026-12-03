public class SwordGame{
    //Set Enemy Array
    private Enemy[] wave;
    //Set player
    private Qeulpolopfthnplu q;
    //level
    private int level;
    //constructor
    public SwordGame(){
        level=0;
        wave= new Enemy[20];
        for(int i=0;i<20;i++){
            wave[i]= new Enemy(i);
        }

    }
    //Does Everything
    public void runGame(Graphics g){
        if (level==0){
            StartScreen();
        }
    }
    //Start Screen
    private void StartScreen(){
        
    }
    public void changeLevel(int target, boolean check){
        if((level+1==target) || (!check)){
            level=target;
        }
    }
}