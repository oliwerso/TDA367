package game.model;

public class Level {
private boolean isLocked;
private int stars;
private int levelNumber;

private int time;

//getters
public boolean getIsLocked() {return isLocked;}
public int getStars() {return stars;}
public int getLevelNumber() {return levelNumber;}
public int getTime() {return time;}

//setters
public void setTime(int time) {this.time = time;}
public void setStars(int stars) {this.stars = stars;}
public void setLevelNumber(int levelNumber) {this.levelNumber = levelNumber;}
public void setLocked(boolean locked) {isLocked = locked;}


}

