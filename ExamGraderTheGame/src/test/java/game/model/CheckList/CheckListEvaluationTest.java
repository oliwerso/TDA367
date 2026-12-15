package game.model.CheckList;

import game.model.CheckListEvaluation;
import game.model.PlayerAnswer;
import game.model.checkItems.AbstractCheckList;
import game.model.checkItems.CheckList;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CheckListEvaluationTest {

    // Egen kontrollpunkt som används enbart i testerna
    private static class TestCheck extends AbstractCheckList {

        private final boolean actualAnswer;

        TestCheck(boolean actualAnswer) {
            this.actualAnswer = actualAnswer;
        }

        @Override
        public boolean check() {
            return actualAnswer;
        }

        @Override
        public String getName() {
            return "Test check";
        }
    }

    @Test
    void checklistIsCompleteWhenAllItemsAreAnswered() {
        CheckList checklist = new CheckList();

        TestCheck item1 = new TestCheck(true);
        TestCheck item2 = new TestCheck(false);

        item1.setPlayerAnswer(PlayerAnswer.GREEN);
        item2.setPlayerAnswer(PlayerAnswer.RED);

        checklist.addCheckList(item1);
        checklist.addCheckList(item2);

        CheckListEvaluation evaluation =
                new CheckListEvaluation(checklist);

        assertTrue(evaluation.isCheckListComplete());
    }

    @Test
    void checklistIsNotCompleteWhenAnItemIsNotChecked() {
        CheckList checklist = new CheckList();

        TestCheck item1 = new TestCheck(true);
        TestCheck item2 = new TestCheck(false);

        item1.setPlayerAnswer(PlayerAnswer.GREEN);

        checklist.addCheckList(item1);
        checklist.addCheckList(item2);

        CheckListEvaluation evaluation =
                new CheckListEvaluation(checklist);

        assertFalse(evaluation.isCheckListComplete());
    }

    @Test
    void amountOfCorrectChecksReturnsCorrectCount() {
        CheckList checklist = new CheckList();

        TestCheck item1 = new TestCheck(true);
        TestCheck item2 = new TestCheck(false);
        TestCheck item3 = new TestCheck(true);
        TestCheck item4 = new TestCheck(false);

        item1.setPlayerAnswer(PlayerAnswer.GREEN);
        item2.setPlayerAnswer(PlayerAnswer.RED);
        item3.setPlayerAnswer(PlayerAnswer.RED);
        item4.setPlayerAnswer(PlayerAnswer.GREEN);

        checklist.addCheckList(item1);
        checklist.addCheckList(item2);
        checklist.addCheckList(item3);
        checklist.addCheckList(item4);

        CheckListEvaluation evaluation =
                new CheckListEvaluation(checklist);

        assertEquals(2, evaluation.amountOfCorrectChecks());
    }

    @Test
    void amountOfCorrectChecksReturnsZeroWhenAllAnswersAreWrong() {
        CheckList checklist = new CheckList();

        TestCheck item1 = new TestCheck(true);
        TestCheck item2 = new TestCheck(false);

        item1.setPlayerAnswer(PlayerAnswer.RED);
        item2.setPlayerAnswer(PlayerAnswer.GREEN);

        checklist.addCheckList(item1);
        checklist.addCheckList(item2);

        CheckListEvaluation evaluation =
                new CheckListEvaluation(checklist);

        assertEquals(0, evaluation.amountOfCorrectChecks());
    }

    @Test
    void amountOfCorrectChecksReturnsAllWhenAllAnswersAreCorrect() {
        CheckList checklist = new CheckList();

        TestCheck item1 = new TestCheck(true);
        TestCheck item2 = new TestCheck(false);

        item1.setPlayerAnswer(PlayerAnswer.GREEN);
        item2.setPlayerAnswer(PlayerAnswer.RED);

        checklist.addCheckList(item1);
        checklist.addCheckList(item2);

        CheckListEvaluation evaluation =
                new CheckListEvaluation(checklist);

        assertEquals(2, evaluation.amountOfCorrectChecks());
    }
}

