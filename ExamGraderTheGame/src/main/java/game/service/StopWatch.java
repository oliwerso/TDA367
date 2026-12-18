
package game.service;

public class StopWatch {
    private long startTime;
    private long elapsedTime;
    private boolean running;

    public void start(){
        if (!running) {
            startTime = System.nanoTime();
            running = true;
        }
    }

    public void pause(){
        if (running) {
            elapsedTime += System.nanoTime() - startTime;
            running = false;
        }
    }


    public void stop(){
        pause();
    }

    public void reset() {
        elapsedTime = 0;
        startTime = 0;
        running = false;
    }
    public long getTimeElapsedSeconds(){
        long elapsed = elapsedTime;
        if (running) {
            elapsed += System.nanoTime() - startTime;
        }

        return elapsed / 1_000_000_000L;
    }


    public void resume(){
        start();
    }

}
