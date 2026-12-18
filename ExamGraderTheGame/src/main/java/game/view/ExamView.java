package game.view;

import game.model.AnswerSheet;
import game.model.CoverSheet;
import game.model.Exam;
import game.service.*;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExamView extends Pane {

    private static final SpriteSheet BACKGROUND_SHEET = new SpriteSheet("gameExamViewBackground.png",480,350);
    private static final SpriteSheet CLOSE_BUTTON_SHEET = new SpriteSheet("gameCloseViewButton.png",30,30);
    private static final SpriteSheet COVER_SHEET_SHEET = new SpriteSheet("gameExamCoverSheet.png", 230, 250);
    private static final SpriteSheet ANSWER_SHEET_SHEET = new SpriteSheet("gameExamAnswer.png",230,250);
    private static final SpriteSheet TURN_PAGE_ARROW_SHEET = new SpriteSheet("turnPageArrow.png",24,24);
    private static final SpriteSheet CHECK_MARK_SHEET = new SpriteSheet("gameValidCheck.png",20,20);

    private Exam exam;
    private List<Pane> pages = new ArrayList<>();
    private List<AnimatedSprite> pageSprites = new ArrayList<>();
    private Sprite turnPageForwardSprite;
    private Sprite turnPageBackwardSprite;
    private Sprite backgroundSprite;
    private Sprite closeViewButton;
    private static final Font FONT_BOLD = Font.fromTtf("pixel_operator/PixelOperatorMono8-Bold.ttf",8,8,8);
    private static final Font FONT = Font.fromTtf("pixel_operator/PixelOperatorMono8.ttf",8,8,8);;

    public ExamView(Exam exam){
        fontBold = Font.fromTtf("pixel_operator/PixelOperatorMono8-Bold.ttf",8,8,8);
        font = Font.fromTtf("pixel_operator/PixelOperatorMono8.ttf",8,8,8); // 8px minsta möjliga
        this.exam = exam;
        createBackground();
        createCoverSheet(this.exam.getCoverSheet());
        createAnswerSheets(this.exam.getAnswerSheets());
        showPage(0); // First page on top.
        createTurnPageForwardArrow();
        createCloseButton();
        setPickOnBounds(false);
    }

    public void updateExam(Exam exam){
        this.exam = exam;
        getChildren().clear();
        pages.clear();
        pageSprites.clear();

        createBackground();
        createCoverSheet(this.exam.getCoverSheet());
        createAnswerSheets(this.exam.getAnswerSheets());
        showPage(0); // First page on top.
        createTurnPageForwardArrow();
        createCloseButton();
    }

    private void createBackground(){
        backgroundSprite = new Sprite(BACKGROUND_SHEET);
        backgroundSprite.setPosition(0,-GameSettings.getScreenHeightOffset());

        getChildren().add(backgroundSprite);
    }
    private void createCloseButton(){
        closeViewButton = new Sprite(CLOSE_BUTTON_SHEET);
        closeViewButton.setPosition(430,10);
        getChildren().add(closeViewButton);
    }

    private void createCoverSheet(CoverSheet coverSheet) {
        COVER_SHEET_SHEET.define("turnPage", 0, 100);
        Pane page = new Pane();
        AnimatedSprite cover = new AnimatedSprite(COVER_SHEET_SHEET, "turnPage");
        cover.setPosition(180, 40 - GameSettings.getScreenHeightOffset());

        page.getChildren().add(cover);

        pages.add(page);
        addInformationToCoverSheet(coverSheet);
        pageSprites.add(cover);
    }

    private void createAnswerSheets(List<AnswerSheet> answers){
        ANSWER_SHEET_SHEET.define("turnPage",0,100);
        for (AnswerSheet answer : answers) {
            Pane page = new Pane();

            AnimatedSprite paper = new AnimatedSprite(ANSWER_SHEET_SHEET, "turnPage");
            paper.setPosition(180, 40 - GameSettings.getScreenHeightOffset());
            page.getChildren().add(paper);

            pages.add(page);
            pageSprites.add(paper);
        }
        addTextToAnswerSheets(answers);

        getChildren().addAll(pages);
    }

    private void createTurnPageForwardArrow(){
        turnPageForwardSprite = new Sprite(TURN_PAGE_ARROW_SHEET);

        turnPageForwardSprite.setPosition(380,220);
        getChildren().add(turnPageForwardSprite);
    }
    private void addInformationToCoverSheet(CoverSheet coverSheet){
        // Adding StudentID to coverSheet

        TextSprite code = new TextSprite(FONT_BOLD,coverSheet.getStudentID());

        code.setFill(Color.BLACK);
        code.setPosition(280,40);
        pages.get(0).getChildren().add(code);

        // Student- and Invigilator-Approval adding to coverSheet
        Sprite checkIvigilatorSprite = new Sprite(CHECK_MARK_SHEET);
        checkIvigilatorSprite.setPosition(370,195);

        Sprite checkStudentSprite = new Sprite(CHECK_MARK_SHEET);
        checkStudentSprite.setPosition(370,181);

        if(coverSheet.getInvigilatorApproval()){
           pages.get(0).getChildren().add(checkIvigilatorSprite);
        }
        if(coverSheet.getStudentApproval()){
            pages.get(0).getChildren().add(checkStudentSprite);
        }
        // Date adding to coverSheet
        LocalDate date = coverSheet.getDate();
        TextSprite dateText = new TextSprite(FONT_BOLD, date.toString());
        dateText.setFill(Color.BLACK);
        dateText.setPosition(280,220);
        pages.get(0).getChildren().add(dateText);

        //Submitted pages adding to coverSheet
        TextSprite submittedPages = new TextSprite(FONT_BOLD, String.valueOf(coverSheet.getSheetsAmount()));
        submittedPages.setFill(Color.BLACK);
        submittedPages.setPosition(343,158);
        pages.get(0).getChildren().add(submittedPages);

        // Answered questions report adding to coverSheet
        double margin = 18;
        double posX = 245;
        List<Boolean> answeredQuestions = coverSheet.getAnsweredQuestions();
        SpriteSheet Cross = new SpriteSheet("gameChecklistViewCheckMark.png",15,15);

        for(int i = 0; i < answeredQuestions.size(); i++){
            if(answeredQuestions.get(i)){
                Sprite sCross = new Sprite(Cross);
                sCross.setPosition(posX,113);
                pages.get(0).getChildren().add(sCross);
            }
            posX = posX + margin;
        }

    }

    private void addTextToAnswerSheets(List<AnswerSheet> answerSheets){
        for (int i = 0; i<answerSheets.size(); i++){
            //Adding anonymousCode to answerSheet
            TextSprite code = new TextSprite(FONT_BOLD, answerSheets.get(i).getAnonymousCode());

            code.setFill(Color.BLACK);
            code.setPosition(270,45);
            pages.get(i+1).getChildren().add(code);

            //Adding answer to answerSheet
            String answerText = answerSheets.get(i).getAnswer().getAnswer();
            System.out.println(answerSheets.get(i).getAnswer().getAnswer());
            answerText = answerText.replace("=>", "\n=>");
            List<String> lines = textWrapper.wrapText(answerText, 480, font);
            double y = 80;
            for (String line : lines) {
                TextSprite answer = new TextSprite(font, line);
                answer.setFill(Color.BLACK);
                answer.setPosition(260, y);
                pages.get(i+1).getChildren().add(answer);

                y += 16;
            }

            // Adding pageNumber to answerSheet
            TextSprite pageNumber = new TextSprite(FONT,String.valueOf(answerSheets.get(i).getPageNumber()));
            pageNumber.setFill(Color.BLACK);
            pageNumber.setPosition(390,32);
            pages.get(i+1).getChildren().add(pageNumber);

            // Adding Question number to answerSheet
            TextSprite questionNr = new TextSprite(FONT, String.valueOf(answerSheets.get(i).getPageNumber()));
            TextSprite questionNr = new TextSprite(font,"Question nr: "+ String.valueOf(answerSheets.get(i).getQuestionNumber()));
            questionNr.setFill(Color.BLACK);
            questionNr.setPosition(240,32);
            pages.get(i+1).getChildren().add(questionNr);

        }
    }

    public void turnPageForward(int currentPage, Runnable onFinished) {
        AnimatedSprite paper = pageSprites.get(currentPage);
        Pane currentPagePane = pages.get(currentPage);
        Pane nextPagePane = pages.get(currentPage + 1);

        hidePageContent(currentPagePane, paper);

        nextPagePane.setVisible(true);
        currentPagePane.toFront();

        paper.play(1, () -> {
            currentPagePane.setVisible(false);
            turnPageForwardSprite.toFront();
            onFinished.run();
        });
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
    public Sprite getCloseViewButton() {
        return closeViewButton;
    }
}
