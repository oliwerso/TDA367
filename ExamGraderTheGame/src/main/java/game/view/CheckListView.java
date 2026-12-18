package game.view;

import game.model.checkItems.AbstractCheckList;
import game.model.checkItems.CheckList;
import game.service.GameSettings;
import game.service.Sprite;
import game.service.SpriteSheet;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;

public class CheckListView  extends Pane {
    private static final SpriteSheet CHECKLIST_SHEET = new SpriteSheet("gameCheclistView.png",160,200);
    private Sprite checkList;
    private List<CheckListItemView> items = new ArrayList<>();

    public CheckListView(CheckList checklist){
        createChecklist();
        createItems(checklist);
    }
    public void updateCheckList(CheckList checkList){
        getChildren().clear();
        items.clear();
        createChecklist();
        createItems(checkList);

    }

    private void createChecklist(){
        checkList = new Sprite(CHECKLIST_SHEET);
        checkList.setPosition(60,30);
        getChildren().add(checkList);
    }

    private void createItems(CheckList checkList){
        for(AbstractCheckList item: checkList.getCheckList()){
            CheckListItemView itemView = new CheckListItemView(item);

            items.add(itemView);
            getChildren().add(itemView);
        }
        positionItems();
    }
    private void positionItems(){
        for(int i = 0; i<items.size();i++){
            items.get(i).setLayoutY(77+(i*16));
        }
    }

    public List<CheckListItemView> getItems() {
        return items;
    }

}
