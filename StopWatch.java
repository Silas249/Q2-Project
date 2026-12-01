// instantiate an object of this class type when you need to pause your code
public class StopWatch {


    private long startTime;
    private long swordTime;
    // Sets the current time
    public void start() {
        startTime = System.currentTimeMillis();
    }
    public void turn() {
        swordTime = System.currentTimeMillis();
    }

    // Returns elapsed time in seconds
    // Returns how much time has elapsed since the startTime
    private double getElapsedSeconds() {
        long currentTime = System.currentTimeMillis();
        return (currentTime - startTime) / 1000.0;
    }
    //Sword version
    private double getElapsedTurnSeconds() {
        long currentTime = System.currentTimeMillis();
        return (currentTime - swordTime) / 1000.0;
    }

    //Returns a boolean indicating if the number of seconds passed in has passed since startTime
    public boolean hasTimePassed(double seconds) {
        return getElapsedSeconds() >= seconds;
    }
    //Returns whether we should turn the sword
    public void swordTurn(double seconds){
        return getElapsedTurnSeconds() >=seconds;
    }
}
