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
    private List<Pane> pages = new ArrayList<>();
    private List<AnimatedSprite> pageSprites = new ArrayList<>();
    private Sprite turnPageForwardSprite;
    private Sprite turnPageBackwardSprite;
    private Sprite toDoSprite;
    private Sprite backgroundSprite;
    private final List<Sprite> checkButtons = new ArrayList<>();
    private final Map<Sprite, Sprite> marks = new HashMap<>();
    private SpriteSheet checkMarkSheet;
    private final Font font10;
    private final Font font8;

    public ExamView(Exam exam){
        font10= Font.fromTtf("Pixellari.ttf",10,8,11);
        font8= Font.fromTtf("PressStart2P.ttf",6,5,8); // 8px minsta möjliga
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

    private void createCoverSheet(CoverSheet coverSheet) {
        SpriteSheet coverSheetSheet = new SpriteSheet("gameExamCoverSheet.png", 230, 250);
        coverSheetSheet.define("turnPage", 0, 100);

        Pane page = new Pane();

        AnimatedSprite cover = new AnimatedSprite(coverSheetSheet, "turnPage");
        cover.setPosition(180, 40 - GameSettings.getScreenHeightOffset());

        page.getChildren().add(cover);

        pages.add(page);
        addInformationToCoverSheet(coverSheet);
        pageSprites.add(cover);
    }

    private void createAnswerSheets(List<AnswerSheet> answers){
        SpriteSheet answersSheet = new SpriteSheet("gameExamSpriteSheet.png",230,250);
        answersSheet.define("turnPage",0,100);

        for (AnswerSheet answer : answers) {
            Pane page = new Pane();

            AnimatedSprite paper = new AnimatedSprite(answersSheet, "turnPage");
            paper.setPosition(180, 40 - GameSettings.getScreenHeightOffset());
            page.getChildren().add(paper);

            pages.add(page);
            pageSprites.add(paper);
        }
        addTextToAnswerSheets(answers);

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
        int startY = 72;
        int spacing = 16;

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
    private void addInformationToCoverSheet(CoverSheet coverSheet){
        // Adding StudentID to coverSheet

        TextSprite code = new TextSprite(font10,coverSheet.getStudentID());
        code.setFill(Color.BLACK);
        code.setPosition(280,40);
        pages.get(0).getChildren().add(code);

        // Student- and Invigilator-Approval adding to coverSheet
        SpriteSheet checkSheet = new SpriteSheet("gameValidCheck.png",20,20);
        Sprite checkIvigilatorSprite = new Sprite(checkSheet);
        checkIvigilatorSprite.setPosition(370,195);

        Sprite checkStudentSprite = new Sprite(checkSheet);
        checkStudentSprite.setPosition(370,181);

        if(coverSheet.getInvigilatorApproval()){
           pages.get(0).getChildren().add(checkIvigilatorSprite);
        }
        if(coverSheet.getStudentApproval()){
            pages.get(0).getChildren().add(checkStudentSprite);
        }
        // Date adding to coverSheet
        // TODO

        //Submitted pages adding to coverSheet
        TextSprite submittedPages = new TextSprite(font10, String.valueOf(coverSheet.getSheetsAmount()));
        submittedPages.setFill(Color.BLACK);
        submittedPages.setPosition(343,158);
        pages.get(0).getChildren().add(submittedPages);

        // Answered questions report adding to coverSheet
        // TODO

    }

    private void addTextToAnswerSheets(List<AnswerSheet> answerSheets){
        Font font = Font.fromTtf("Perfect_DOS_VGA_437.ttf",11,9,13);

        for (int i = 0; i<answerSheets.size(); i++){
            //Adding anonymousCode to answerSheet
            TextSprite code = new TextSprite(font, answerSheets.get(i).getAnonymousCode());
            code.setFill(Color.BLACK);
            code.setPosition(280,40);
            pages.get(i+1).getChildren().add(code);

            //Adding answer to answerSheet
            TextSprite answer = new TextSprite(font,answerSheets.get(i).getAnswer());
            answer.setFill(Color.BLACK);
            answer.setPosition(280,160);
            pages.get(i+1).getChildren().add(answer);

            // Adding pageNumber to answerSheet
            TextSprite pageNumber = new TextSprite(font,String.valueOf(answerSheets.get(i).getPageNumber()));
            TextSprite pagetext = new TextSprite(font8,"Page:");
            pagetext.setFill(Color.BLACK);
            pageNumber.setFill(Color.BLACK);
            pagetext.setPosition(246,30);
            pageNumber.setPosition(250,40);
            pages.get(i+1).getChildren().addAll(pageNumber,pagetext);

            // Adding Question number to answerSheet
            //TODO

        }
    }

    public void turnPageForward(int currentPage, Runnable onFinished) {
        AnimatedSprite paper = pageSprites.get(currentPage);
        Pane currentPagePane = pages.get(currentPage);
        Pane nextPagePane = pages.get(currentPage + 1);

        Media.play("freesound_community-pageturn-102978.mp3");
        hidePageContent(currentPagePane, paper);

        nextPagePane.setVisible(true);
        currentPagePane.toFront();

        paper.play(1, () -> {
            currentPagePane.setVisible(false);
            turnPageForwardSprite.toFront();
            onFinished.run();
        });
    }
    public void turnPageBackward(int currentPage){
        //TODO lösa så att jag kan göra animationen baklänges in i skärmen

    }
    public void showPage(int pageIndex) {
        for (int i = 0; i < pages.size(); i++) {
            Pane page = pages.get(i);

            page.setVisible(i == pageIndex);

            if (i == pageIndex) {
                showPageContent(page);
            }
        }
    }
    private void showPageContent(Pane page) {
        for (var node : page.getChildren()) {
            node.setVisible(true);
        }
    }
    private void hidePageContent(Pane page, AnimatedSprite paper) {
        for (var node : page.getChildren()) {
            if (node != paper) {
                node.setVisible(false);
            }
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
