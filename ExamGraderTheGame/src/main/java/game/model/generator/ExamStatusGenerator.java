package game.model.generator;

import game.model.AnswerSheet;
import game.model.ExamStatus;

import java.util.List;

public class ExamStatusGenerator {
    ExamStatus examStatus;

    public ExamStatus generate(List<AnswerSheet> answerSheetList) {
        int sum = 0;
        for (AnswerSheet as : answerSheetList) {
            if (as.getAnswer().getIsCorrect()) {
                sum++;
            }
        }

        if ( sum >= 3 ) {return ExamStatus.PASSED; }

        return ExamStatus.FAILED;

    }
}
