package game.model.progress;

import game.model.Grade;

import java.util.ArrayList;
import java.util.List;

public class LevelProgress {
    private List<LevelResult> bestResults;
    private Grade bestGrade;

    public LevelProgress() {
        this.bestResults = new ArrayList<>();
        this.bestGrade = Grade.GRADE_U;
    }

    public List<LevelResult> getBestResults() {return bestResults;}
    public void setBestResults(List<LevelResult> bestResults) {this.bestResults = bestResults;}

    public Grade getBestGrade() {return bestGrade;}
    public void setBestGrade(Grade bestGrade) {this.bestGrade = bestGrade;}


    public void addResult(double points, int time) {
        bestResults.add(new LevelResult(points, time));

        bestResults.sort((result1, result2) -> {
            int pointsComparison = Double.compare(result2.getPoints(), result1.getPoints());

            if (pointsComparison != 0) {
                return pointsComparison;
            }
            return Integer.compare(result1.getTime(), result2.getTime());
        });

        if (bestResults.size() > 5) {
            bestResults.remove(5);
        }
    }

    public void updateGrade(Grade grade) {
        if (grade.getValue() > bestGrade.getValue()) {
            bestGrade = grade;
        }
    }
}
