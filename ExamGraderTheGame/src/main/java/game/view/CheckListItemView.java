package game.view;

import game.model.PlayerAnswer;
import game.model.checkItems.AbstractCheckList;
import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public class CheckListItemView extends Pane {

    private final AbstractCheckList checkListItem;
    private static final SpriteSheet CHECKBOX_SHEET = new SpriteSheet("gameChecklistViewCheckbox.png", 18, 15);
    private static final SpriteSheet CHECKMARK_SHEET = new SpriteSheet("gameChecklistViewCheckMark.png", 18, 15);
    private static final Font FONT = Font.fromTtf("Pixellari.ttf",10,8,11);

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
        // Checkboxes - green and red
        greenBox = new Sprite(CHECKBOX_SHEET);
        redBox = new Sprite(CHECKBOX_SHEET);
        greenBox.setPosition(300,500);
        redBox.setPosition(260,500);
        // cross for checked box
        cross = new Sprite(CHECKMARK_SHEET);
        cross.setPosition(300,500);
        cross.setVisible(false);
        // Checklist item text
        text = new TextSprite(FONT,checkListItem.getName());
        text.setPosition(300,500);
        text.setFill(Color.BLACK);
        // adds to screen
        getChildren().addAll(greenBox, redBox, cross, text);
    }
    public void setLayoutY(int posY){
        greenBox.setPosition(184,posY);
        redBox.setPosition(164,posY);
        cross.setPosition(184, posY);
        text.setPosition(70,posY+3);
    }
        public void updateSelection(PlayerAnswer answer) {
            switch (answer) {
                case GREEN -> {
                    cross.setPosition(greenBox.getLayoutX() / GameSettings.getScreenScale(), greenBox.getLayoutY() / GameSettings.getScreenScale());
                    cross.setVisible(true);
                }
                case RED -> {
                    cross.setPosition(redBox.getLayoutX() / GameSettings.getScreenScale(), redBox.getLayoutY() / GameSettings.getScreenScale());
                    cross.setVisible(true);
                }
                case NOT_CHECKED -> cross.setVisible(false);
            }
        }
    public Sprite getGreenBox(){return greenBox;}

    public Sprite getRedBox(){return redBox;}

    public AbstractCheckList getCheckListItem(){return checkListItem;}
}
