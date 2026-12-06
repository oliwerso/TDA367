package game.view;

import game.model.PlayerAnswer;
import game.model.checkItems.AbstractCheckList;
import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class CheckListItemView extends Pane {

    private final AbstractCheckList checkListItem;

    private Sprite greenBox;
    private Sprite redBox;
    private TextSprite text;
    private Sprite cross;

    public CheckListItemView(AbstractCheckList checkListItem) {
        this.checkListItem = checkListItem;
        createSprites();
        setPickOnBounds(false);
    }

    private void createSprites() {
        SpriteSheet sheet = new SpriteSheet("gameChecklistViewCheckbox.png",18,15);
        greenBox = new Sprite(sheet);
        redBox = new Sprite(sheet);

        greenBox.setPosition(300,500);
        redBox.setPosition(260,500);

        SpriteSheet sheetCross = new SpriteSheet("gameChecklistViewCheckMark.png",18,15);
        cross = new Sprite(sheetCross);

        cross.setPosition(300,500);
        cross.setVisible(false);
        Font font = Font.fromTtf("Pixellari.ttf",10,8,11);
        text = new TextSprite(font,checkListItem.getName());
        text.setPosition(300,500);
        text.setFill(Color.BLACK);


        getChildren().addAll(greenBox, redBox, cross, text);
    }
    public void setLayoutY(int posY){
        greenBox.setPosition(274,posY);
        redBox.setPosition(254,posY);
        cross.setPosition(274, posY);
        text.setPosition(160,posY+3);


    }

        public void updateSelection(PlayerAnswer answer) {
            switch (answer) {
                case GREEN -> {
                    cross.setPosition(274, greenBox.getLayoutY() / GameSettings.getScreenScale());
                    cross.setVisible(true);
                }
                case RED -> {
                    cross.setPosition(254, redBox.getLayoutY() / GameSettings.getScreenScale());
                    cross.setVisible(true);
                }
                case NOT_CHECKED -> cross.setVisible(false);
            }
        }

    public Sprite getGreenBox(){return greenBox;}

    public Sprite getRedBox(){return redBox;}

    public AbstractCheckList getCheckListItem(){return checkListItem;}
}
