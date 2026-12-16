package game.model.progress;


public class LevelResult {
    private int points;
    private int time;

    public LevelResult(){} //reading JSONfile needs this one
    public LevelResult(int points, int time){
        this.points = points;
        this.time = time;
    }

    public int getPoints() {return points;}
    public void setPoints(int points) {this.points = points;}

    public int getTime() {return time;}
    public void setTime(int time) {this.time = time;}
}
