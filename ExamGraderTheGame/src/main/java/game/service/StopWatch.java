
package game.service;

public class StopWatch {
    private long startTime;
    private Boolean running;

    public void start(){
        startTime = System.nanoTime();
        running = true;
    }

    public long stop(){
        long timeElapsed = getTimeElapsedSeconds();
        running = false;
        return timeElapsed;
    }

    public void reset(){
        startTime = System.nanoTime();
        running = true;
    }
    public long getTimeElapsedSeconds(){
        if(!running){
            return 0;
        }
        long timeElapsed = System.nanoTime() - startTime;
        return  (System.nanoTime() - startTime)/ 1_000_000_000L;
    }

}
