package game.model.checkItems;

import game.model.PlayerAnswer;

public abstract class AbstractCheckList implements CheckListItems {
    private PlayerAnswer playerAnswer = PlayerAnswer.NOT_CHECKED;

    public PlayerAnswer getPlayerAnswer() {
        return playerAnswer;
    }

    public void setPlayerAnswer(PlayerAnswer playerAnswer){
        this.playerAnswer = playerAnswer;
    }
}
