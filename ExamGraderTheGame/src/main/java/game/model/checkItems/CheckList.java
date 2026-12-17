package game.model.checkItems;

import game.model.Exam;

import java.util.ArrayList;
import java.util.List;

public class CheckList {
    private List<AbstractCheckList> checkList = new ArrayList<>();

    public CheckList(Exam exam){
    }

    public List<AbstractCheckList> getCheckList(){
        return checkList;
    }

    public void addCheckList(AbstractCheckList item){
        checkList.add(item);
    }

    //Skapar en tom CheckList endast för test
    public CheckList() {
    }

}
