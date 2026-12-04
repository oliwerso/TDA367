package game.view;

import game.service.GameSettings;
import game.service.Media;
import game.service.Sprite;
import game.service.SpriteSheet;
import javafx.scene.layout.Pane;

public class GameView extends Pane {
    private ExamView examView;
    private Sprite examSprite;

    public GameView(ExamView examView){
        this.examView = examView;
        createBackground();
        createExamSprite();

    }

    private void createBackground(){
        SpriteSheet backgrundSheet = new SpriteSheet("gameBackground.png",480,350);
        Sprite backgroundSprite = new Sprite(backgrundSheet);

        backgroundSprite.setPosition(0,-GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);

    }
    private void createExamSprite(){
        SpriteSheet examSheet = new SpriteSheet("gameExamPaper.png",135,89);
        examSprite = new Sprite(examSheet);

        examSprite.setPosition(173,160);

        getChildren().add(examSprite);


    }
    public void createExamView(){
        Media.play("u_viypcpsnud-pencil_scribble_9-389258.mp3");
        getChildren().add(examView);

    }
    public void closeExamView(){
        getChildren().remove(examView);
    }
    public ExamView getExamView(){return examView;}

    public Sprite getExamSprite(){return examSprite;}
}
