package game.model.generator;

import game.model.AnswerSheet;
import game.model.Exam;
import game.model.ExamStatus;
import game.model.ExamType;

import java.time.LocalDate;
import java.util.List;

public class ExamStatusGenerator {
    ExamStatus examStatus;

    public static ExamStatus generate(List<AnswerSheet> answerSheetList) {
        int sum = 0;
        for (AnswerSheet as : answerSheetList) {
            if (as.getAnswer().getIsCorrect()) {
                sum++;
            }
        }

        if (((double) sum /answerSheetList.size()) >= 0.6) {return ExamStatus.PASSED; }

        return ExamStatus.FAILED;

    }
}
