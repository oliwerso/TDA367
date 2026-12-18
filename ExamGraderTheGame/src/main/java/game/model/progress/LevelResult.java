package game.model.progress;

public class LevelResult {
    private double points;
    private long time;

    public LevelResult(){} //reading JSONfile needs this one
    public LevelResult(double points, long time){
        this.points = points;
        this.time = time;
    }

    public double getPoints() {return points;}
    public void setPoints(double points) {this.points = points;}

    public long getTime() {return time;}
    public void setTime(int time) {this.time = time;}
}
