package game.model.checkItems;

import game.model.Exam;

import java.util.ArrayList;
import java.util.List;

public class CheckList {
    private List<AbstractCheckList> checkList = new ArrayList<>();

    //TODO Endast test behöver förmodligen factory för att kunna få rätt till varje tenta
    public CheckList(Exam exam){
        checkList.add(new CheckPageNumbers(exam));
        checkList.add(new CheckQuestionNumbers(exam));
        checkList.add(new CheckPageNumbers(exam));
    }

    public List<AbstractCheckList> getCheckList(){
        return checkList;
    }

    public void addCheckList(AbstractCheckList item){
        checkList.add(item);
    }

}
