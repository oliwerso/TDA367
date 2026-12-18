package game.controller;

import game.model.PlayerAnswer;
import game.model.checkItems.AbstractCheckList;
import game.service.Clickable;
import game.service.Media;
import game.view.CheckListItemView;
import game.view.CheckListView;
import javafx.scene.paint.Color;

public class CheckListController {
    private CheckListView view;

    public CheckListController(CheckListView view){
        this.view = view;
        updateListners();
    }

    public void updateListners(){
        for(CheckListItemView item: view.getItems()){
            Clickable.enable(item.getGreenBox(),()-> selectAnswer(item, PlayerAnswer.GREEN), Color.WHITE);
            Clickable.enable(item.getRedBox(), ()-> selectAnswer(item,PlayerAnswer.RED), Color.WHITE);
        }
    }

    private void selectAnswer(CheckListItemView itemView, PlayerAnswer answer) {
        Media.play("u_viypcpsnud-pencil_scribble_9-389258.mp3");
        AbstractCheckList item = itemView.getCheckListItem();

        if (item.getPlayerAnswer() == answer) {
            item.setPlayerAnswer(PlayerAnswer.NOT_CHECKED);
        } else {
            item.setPlayerAnswer(answer);
        }

        itemView.updateSelection(item.getPlayerAnswer());
    }
}
