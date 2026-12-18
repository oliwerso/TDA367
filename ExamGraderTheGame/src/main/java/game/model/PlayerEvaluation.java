package game.model;

import java.util.List;

public class PlayerEvaluation {

    public EvaluationResult evaluate(ExamTask examTask){
       CheckListEvaluation checkListEvaluation = new CheckListEvaluation(examTask.getCheckList());
        boolean stampedCorrect = stampEvaluation(examTask);
        int correctChecks = checkListEvaluation.amountOfCorrectChecks();
        int totalChecks = checkListEvaluation.amountOfChecks();

        return new EvaluationResult(stampedCorrect,correctChecks,totalChecks);
    }

    private boolean stampEvaluation(ExamTask examTask){
        return examTask.getPlayerStamp().equals(examTask.getExam().getExamStatus());
    }

    public int calculateTotalPlayerScore(List<EvaluationResult> evaluationResultList){
        int stampsCorrect = 0;
        int correctChecksTotal= 0;
        for(EvaluationResult evaluationResult: evaluationResultList){
            if(evaluationResult.isCorrectStamp()){stampsCorrect++;}

            correctChecksTotal = correctChecksTotal +evaluationResult.getCorrectChecklistAnswers();
        }
        return stampsCorrect + correctChecksTotal;
    }

    public int maxScore(List<EvaluationResult> evaluationResultList){
        int totalStamps = 0;
        int totalChecks = 0;
        for(EvaluationResult evaluationResult: evaluationResultList){
            totalStamps++;

            totalChecks = totalChecks + evaluationResult.getTotalChecklistAnswers();

        }
        return totalChecks + totalStamps;
    }
}
