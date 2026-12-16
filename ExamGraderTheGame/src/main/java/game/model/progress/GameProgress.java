package game.model.progress;

import game.Game;

import java.util.HashMap;
import java.util.Map;

public class GameProgress {
    private int money;
    private Map<String, LevelProgress> levels;

    public GameProgress(){
        this.money = 0;
        this.levels = new HashMap<>();
    }

    public int getMoney() {return money;}
    public void setMoney(int money) {this.money = money;}

    public Map<String, LevelProgress> getLevels() {return levels;}
    public void setLevels(Map<String, LevelProgress> levels) {this.levels = levels;}


    public LevelProgress getLevelProgress(int levelNumber){
        String key = "level" + levelNumber;

        if (!levels.containsKey(key)){
            levels.put(key, new LevelProgress());
        }
        return levels.get(key);
    }
}
