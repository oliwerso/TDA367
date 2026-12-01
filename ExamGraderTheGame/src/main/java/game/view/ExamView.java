package game.view;

import game.model.AnswerSheet;
import game.model.CoverSheet;
import game.model.Exam;
import game.service.*;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;

public class ExamView extends Pane {
    private Exam exam;
    private List<Sprite> pages = new ArrayList<>();
    private Sprite turnPageForwardSprite;
    private Sprite turnPageBackwardSprite;


    public ExamView(Exam exam){
        this.exam = exam;
        createBackground();
        //createCoverSheet(this.exam.getCoverSheet());
        createAnswerSheets(this.exam.getAnswerSheets());
        createTurnPageForwardArrow();
    }

    private void createBackground(){
        SpriteSheet backgroundSheet = new SpriteSheet("gameExamViewBackground.png",480,350);
        Sprite backgroundSprite = new Sprite(backgroundSheet);

        backgroundSprite.setPosition(0,-GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);
    }

    private void createCoverSheet(CoverSheet coverSheet){


    }
    private void createAnswerSheets(List<AnswerSheet> answers){
        SpriteSheet answersSheet = new SpriteSheet("gameExamSpriteSheet.png",230,250);
        answersSheet.define("turnPage",0,100);

        for (int i = 0; i< answers.size(); i++){
            AnimatedSprite paper = new AnimatedSprite(answersSheet,"turnPage");
            //Clickable.enable(paper, () -> paper.play(1));
            paper.setPosition(0,0);
            pages.add(paper);
        }
        getChildren().addAll(pages); // Ordning på dessa?? kanske kan bli fel.
    }

    private void createTurnPageForwardArrow(){
        SpriteSheet turnPageArrowSheet = new SpriteSheet("turnPageArrow.png",24,24);
        turnPageForwardSprite = new Sprite(turnPageArrowSheet);

        turnPageForwardSprite.setPosition(50,50);
        getChildren().add(turnPageForwardSprite);
    }
    public void turnPageForward(int currentPage, Runnable onFinished) {
        AnimatedSprite page = (AnimatedSprite) pages.get(currentPage);
        Sprite nextPage = pages.get(currentPage + 1);

        nextPage.setVisible(true);
        page.toFront();

        page.play(1, () -> {
            page.setVisible(false);
            onFinished.run();
        });
    }
    public void turnPageBackward(int currentPage){
        //TODO lösa så att jag kan göra animationen baklänges in i skärmen

    }
    public void showPage(int pageIndex) {
        for (int i = 0; i < pages.size(); i++) {
            pages.get(i).setVisible(i == pageIndex);
        }
    }

    public int getExamPageCount(){
        return pages.size();
    }

    public Sprite getTurnPageForwardSprite(){return turnPageForwardSprite;}

    public Sprite getTurnPageBackwardSprite() {
        return turnPageBackwardSprite;
    }
}
