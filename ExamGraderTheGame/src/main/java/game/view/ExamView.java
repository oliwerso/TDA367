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
    private Exam exam;
    private List<Pane> pages = new ArrayList<>();
    private List<AnimatedSprite> pageSprites = new ArrayList<>();
    private Sprite turnPageForwardSprite;
    private Sprite turnPageBackwardSprite;
    private Sprite backgroundSprite;
    private final Font fontBold;
    private final Font font;

    public ExamView(Exam exam){
        fontBold = Font.fromTtf("pixel_operator/PixelOperatorMono8-Bold.ttf",8,8,8);
        font = Font.fromTtf("pixel_operator/PixelOperatorMono8.ttf",8,8,8); // 8px minsta möjliga
        this.exam = exam;
        createBackground();
        createCoverSheet(this.exam.getCoverSheet());
        createAnswerSheets(this.exam.getAnswerSheets());
        showPage(0); // First page on top.
        createTurnPageForwardArrow();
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
        SpriteSheet answersSheet = new SpriteSheet("gameExamAnswer.png",230,250);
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

        getChildren().addAll(pages);
    }

    private void createTurnPageForwardArrow(){
        SpriteSheet turnPageArrowSheet = new SpriteSheet("turnPageArrow.png",24,24);
        turnPageForwardSprite = new Sprite(turnPageArrowSheet);

        turnPageForwardSprite.setPosition(380,220);
        getChildren().add(turnPageForwardSprite);
    }
    private void addInformationToCoverSheet(CoverSheet coverSheet){
        // Adding StudentID to coverSheet

        TextSprite code = new TextSprite(fontBold,coverSheet.getStudentID());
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
        LocalDate date = coverSheet.getDate();
        TextSprite dateText = new TextSprite(fontBold, date.toString());
        dateText.setFill(Color.BLACK);
        dateText.setPosition(280,220);
        pages.get(0).getChildren().add(dateText);

        //Submitted pages adding to coverSheet
        TextSprite submittedPages = new TextSprite(fontBold, String.valueOf(coverSheet.getSheetsAmount()));
        submittedPages.setFill(Color.BLACK);
        submittedPages.setPosition(343,158);
        pages.get(0).getChildren().add(submittedPages);

        // Answered questions report adding to coverSheet
        double margin = 18;
        double posX = 245;
        List<Boolean> answeredQuestions = List.of(true,false,false,true);
        System.out.println(coverSheet.getAnsweredQuestions());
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
            TextSprite code = new TextSprite(fontBold, answerSheets.get(i).getAnonymousCode());
            code.setFill(Color.BLACK);
            code.setPosition(270,45);
            pages.get(i+1).getChildren().add(code);

            //Adding answer to answerSheet
            String answerText = "mjsifjigkjarhngr uiogah wruign jaer ngje njae gjarneguinreognaeog                  aio ngo rjaogjieajaojiaj ipooj iojat jia jtjaoijtoijtioajtio";
            answerText = answerText.replace("=>", "\n=>");
            List<String> lines = wrapText(answerText, font,  400);
            double y = 80;
            for (String line : lines) {
                TextSprite answer = new TextSprite(font, line);
                answer.setFill(Color.BLACK);
                answer.setPosition(260, y);
                pages.get(i+1).getChildren().add(answer);

                y += 16;
            }

            // Adding pageNumber to answerSheet
            TextSprite pageNumber = new TextSprite(font,String.valueOf(answerSheets.get(i).getPageNumber()));
            pageNumber.setFill(Color.BLACK);
            pageNumber.setPosition(390,32);
            pages.get(i+1).getChildren().add(pageNumber);

            // Adding Question number to answerSheet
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
    public void turnPageBackward(int currentPage){
        //TODO lösa så att man kan göra animationen baklänges in i skärmen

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


    private List<String> wrapText(String text, Font font, double maxWidth) {

        List<String> lines = new ArrayList<>();
        String[] paragraphs = text.split("\\R");

        for (String paragraph : paragraphs) {
            String currentLine = "";
            for (String word : paragraph.split("\\s+")) {

                String candidate = currentLine.isEmpty() ? word : currentLine + " " + word;
                TextSprite measurement = new TextSprite(font, candidate);

                if (measurement.getLayoutBounds().getWidth() <= maxWidth) {
                    currentLine = candidate;
                }
                else {
                    if (!currentLine.isEmpty()) {lines.add(currentLine);}
                    currentLine = word;
                }
            }

            if (!currentLine.isEmpty()) {
                lines.add(currentLine);
            }
        }



        return lines;

    }

    private List<String> splitLongWord(String word, double maxWidth) {
        List<String> parts = new ArrayList<>();
        String currentPart = "";

        for (char c : word.toCharArray()) {
            String candidate = currentPart + c;

            if (getTextWidth(candidate) <= maxWidth) {
                currentPart = candidate;
            } else {
                if (!currentPart.isEmpty()) {
                    parts.add(currentPart);
                }

                currentPart = String.valueOf(c);
            }
        }

        if (!currentPart.isEmpty()) {
            parts.add(currentPart);
        }

        return parts;
    }
}
