package game.model.progress;

import java.util.ArrayList;
import java.util.List;

public class LevelProgress {
    private List<LevelResult> bestResults;
    private int bestGrade;

    public LevelProgress() {
        this.bestResults = new ArrayList<>();
        this.bestGrade = 0;
    }

    public List<LevelResult> getBestResults() {return bestResults;}
    public void setBestResults(List<LevelResult> bestResults) {this.bestResults = bestResults;}

    public int getBestGrade() {return bestGrade;}
    public void setBestGrade(int bestGrade) {this.bestGrade = bestGrade;}


    public void addResult(int points, int time) {
        bestResults.add(new LevelResult(points, time));

        bestResults.sort((result1, result2) -> {
            int pointsComparison = Integer.compare(result2.getPoints(), result1.getPoints());

            if (pointsComparison != 0) {
                return pointsComparison;
            }
            return Integer.compare(result1.getTime(), result2.getTime());
        });

        if (bestResults.size() > 5) {
            bestResults.remove(5);
        }
    }

    public void updateGrade(int grade) {
        if (grade > bestGrade) {
            bestGrade = grade;
        }
    }
}
