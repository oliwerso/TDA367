package game.model;

public class PlayerEvaluation {

    public EvaluationResult evaluate(ExamTask examTask){
       CheckListEvaluation checkListEvaluation = new CheckListEvaluation(examTask.getCheckList());
        boolean stampedCorrect = stampEvaluation(examTask);
        int correctChecks = checkListEvaluation.amountOfCorrectChecks();
        int totalChecks  = checkListEvaluation.amountOfChecks();

        return new EvaluationResult(stampedCorrect,correctChecks,totalChecks);
    }

    private boolean stampEvaluation(ExamTask examTask){
        return examTask.getPlayerStamp().equals(examTask.getExam().getExamStatus());
    }
}
