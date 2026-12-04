package game.view;

import game.model.AnswerSheet;
import game.model.CoverSheet;
import game.model.Exam;
import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ExamView extends Pane {
    private Exam exam;
    private List<Sprite> pages = new ArrayList<>();
    private Sprite turnPageForwardSprite;
    private Sprite turnPageBackwardSprite;
    private Sprite toDoSprite;
    private Sprite backgroundSprite;
    private final List<Sprite> checkButtons = new ArrayList<>();
    private final Map<Sprite, Sprite> marks = new HashMap<>();
    private SpriteSheet checkMarkSheet;

    public ExamView(Exam exam){
        this.exam = exam;
        createBackground();
        createCoverSheet(this.exam.getCoverSheet());
        createAnswerSheets(this.exam.getAnswerSheets());
        showPage(0); // First page on top.
        createToDo();
        createCheckButtons();
        createTurnPageForwardArrow();
    }

    private void createBackground(){
        SpriteSheet backgroundSheet = new SpriteSheet("gameExamViewBackground.png",480,350);
        backgroundSprite = new Sprite(backgroundSheet);

        backgroundSprite.setPosition(0,-GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);
    }

    private void createCoverSheet(CoverSheet coverSheet){
        SpriteSheet coverSheetSheet = new SpriteSheet("gameExamCoverSheet.png",230,250);
        coverSheetSheet.define("turnPage",0,100);

        AnimatedSprite cover = new AnimatedSprite(coverSheetSheet,"turnPage");
        cover.setPosition(180,40-GameSettings.getScreenHeightOffset());

        // TODO fyll i pappret utifrån givet argument

        pages.add(cover);
    }
    private void createAnswerSheets(List<AnswerSheet> answers){
        SpriteSheet answersSheet = new SpriteSheet("gameExamSpriteSheet.png",230,250);
        answersSheet.define("turnPage",0,100);

        for (int i = 0; i< answers.size(); i++){
            AnimatedSprite paper = new AnimatedSprite(answersSheet,"turnPage");
            paper.setPosition(180,0);
            pages.add(paper);
        }

        //TODO lägg in svars texter på alla sidor

        getChildren().addAll(pages); // Ordning på dessa?? kanske kan bli fel.
    }

    private void createToDo(){
        SpriteSheet ToDo = new SpriteSheet("gameAnswerkey.png",150,150);
        toDoSprite = new Sprite(ToDo);
        toDoSprite.setPosition(60,30);
        getChildren().add(toDoSprite);
    }

    private void createCheckButtons() {
        SpriteSheet checkButtonSheet = new SpriteSheet("CheckMarkCircle.png", 7, 7);
        checkMarkSheet = new SpriteSheet("checkMark.png", 7, 7);          // once, shared by every mark

        int startX = 170;
        int startY = 80;
        int spacing = 12;

        for (int i = 0; i < 4; i++) {
            int x = startX;
            int y = startY + i * spacing;

            Sprite checkButton = new Sprite(checkButtonSheet);
            checkButton.setPosition(x, y);
            checkButtons.add(checkButton);
            getChildren().add(checkButton);
        }
    }


    private void createTurnPageForwardArrow(){
        SpriteSheet turnPageArrowSheet = new SpriteSheet("turnPageArrow.png",24,24);
        turnPageForwardSprite = new Sprite(turnPageArrowSheet);

        turnPageForwardSprite.setPosition(380,220);
        getChildren().add(turnPageForwardSprite);
    }

    public void turnPageForward(int currentPage, Runnable onFinished) {
        AnimatedSprite page = (AnimatedSprite) pages.get(currentPage); // inte bra kod, om det hamnar vanliga sprites i listan vilket det kan... -- error
        Sprite nextPage = pages.get(currentPage + 1);

        Media.play("freesound_community-pageturn-102978.mp3");
        nextPage.setVisible(true);
        page.toFront();

        page.play(1, () -> {
            page.setVisible(false);
            turnPageForwardSprite.toFront();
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
    public Sprite getBackgroundSprite(){return backgroundSprite;}

    public Sprite getTurnPageBackwardSprite() {
        return turnPageBackwardSprite;
    }

    public Map<Sprite, Sprite> getMarks(){
        return marks;
    }

    public SpriteSheet getMarkSpriteSheet(){
        return checkMarkSheet;
    }

    public List<Sprite> getCheckButtons() {
        return checkButtons;
    }
}
