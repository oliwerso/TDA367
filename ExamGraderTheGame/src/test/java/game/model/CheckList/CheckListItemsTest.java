
package game.model.CheckList;

import game.model.*;
import game.model.checkItems.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class CheckListItemsTest {

    // Hjälpklass för att testa AbstractCheckList
    private static class TestCheck extends AbstractCheckList {
        @Override
        public boolean check() {return true;}

        @Override
        public String getName() {return "Test check";}
    }

    // Hjälpmetod för att skapa en Exam
    private Exam createExam(List<AnswerSheet> sheets, boolean studentApproval) {
        CoverSheet coverSheet = new CoverSheet(new ArrayList<>(), sheets.size(), true,
                studentApproval, "12345", LocalDate.now()
        );
        return new Exam(coverSheet, sheets, ExamStatus.PENDING, ExamType.MATH);
    }

    // ABSTRACT CHECKLIST TESTS
    @Test
    void playerAnswerIsNotCheckedByDefault() {
        TestCheck check = new TestCheck();
        assertEquals(PlayerAnswer.NOT_CHECKED, check.getPlayerAnswer());
    }

    @Test
    void playerAnswerCanBeChanged() {
        TestCheck check = new TestCheck();

        check.setPlayerAnswer(PlayerAnswer.GREEN);
        assertEquals(PlayerAnswer.GREEN, check.getPlayerAnswer());
        check.setPlayerAnswer(PlayerAnswer.RED);
        assertEquals(PlayerAnswer.RED, check.getPlayerAnswer());
    }

    // CHECK STUDENT APPROVAL TESTS
    @Test
    void studentApprovalReturnsTrueWhenApproved() {
        Exam exam = createExam(new ArrayList<>(), true);

        CheckStudentApproval check = new CheckStudentApproval(exam);
        assertTrue(check.check());
    }

    @Test
    void studentApprovalReturnsFalseWhenNotApproved() {
        Exam exam = createExam(new ArrayList<>(), false);

        CheckStudentApproval check = new CheckStudentApproval(exam);
        assertFalse(check.check());
    }

    // CHECK SHEET AMOUNT TESTS
    @Test
    void sheetAmountReturnsTrueWhenAmountMatches() {
        List<AnswerSheet> sheets = new ArrayList<>();
        sheets.add(new AnswerSheet("123", null, 1, 1, true));
        sheets.add(new AnswerSheet("123", null, 2, 2, true));

        Exam exam = createExam(sheets, true);

        CheckSheetAmount check = new CheckSheetAmount(exam);
        assertTrue(check.check());
    }

    @Test
    void sheetAmountReturnsFalseWhenAmountDoesNotMatch() {
        List<AnswerSheet> sheets = new ArrayList<>();
        sheets.add(new AnswerSheet("123", null, 1, 1, true));

        Exam exam = createExam(sheets, true);
        exam.getCoverSheet().setSheetsAmount(5);

        CheckSheetAmount check = new CheckSheetAmount(exam);
        assertFalse(check.check());
    }

    // CHECK QUESTION NUMBERS TESTS
    @Test
    void questionNumbersReturnsTrueWhenNumbersAreCorrect() {
        List<AnswerSheet> sheets = new ArrayList<>();
        sheets.add(new AnswerSheet("123", null, 1, 1, true));
        sheets.add(new AnswerSheet("123", null, 2, 2, true));
        sheets.add(new AnswerSheet("123", null, 3, 3, true));

        Exam exam = createExam(sheets, true);

        CheckQuestionNumbers check = new CheckQuestionNumbers(exam);
        assertTrue(check.check());
    }

    @Test
    void questionNumbersReturnsFalseWhenNumbersAreIncorrect() {
        List<AnswerSheet> sheets = new ArrayList<>();
        sheets.add(new AnswerSheet("123", null, 1, 1, true));
        sheets.add(new AnswerSheet("123", null, 2, 5, true));

        Exam exam = createExam(sheets, true);

        CheckQuestionNumbers check = new CheckQuestionNumbers(exam);
        assertFalse(check.check());
    }

    // CHECK PAGE NUMBERS TESTS
    @Test
    void pageNumbersReturnsTrueWhenNumbersAreCorrect() {
        List<AnswerSheet> sheets = new ArrayList<>();
        sheets.add(new AnswerSheet("123", null, 1, 1, true));
        sheets.add(new AnswerSheet("123", null, 2, 2, true));

        Exam exam = createExam(sheets, true);

        CheckPageNumbers check = new CheckPageNumbers(exam);
        assertTrue(check.check());
    }

    @Test
    void pageNumbersReturnsFalseWhenNumbersAreIncorrect() {
        List<AnswerSheet> sheets = new ArrayList<>();
        sheets.add(new AnswerSheet("123", null, 1, 1, true));
        sheets.add(new AnswerSheet("123", null, 5, 2, true));

        Exam exam = createExam(sheets, true);

        CheckPageNumbers check = new CheckPageNumbers(exam);
        assertFalse(check.check());
    }
}

