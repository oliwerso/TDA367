package game.controller;

import game.model.GameModel;
import game.model.Exam;
import game.model.ExamStatus;
import game.model.StampType;
import game.service.Clickable;
import game.service.Draggable;
import game.service.Sprite;
import game.view.GameView;
import javafx.scene.paint.Color;

import java.util.List;

public class GameController {
    private final GameView view;
    private final ScreenNavigator screenNavigator;
    private final GameModel gameModel;
    private final ExamController examController;
    private final CheckListController checkListController;
    private final ComputerController computerController;
    private boolean stamped = false;

    public GameController(ScreenNavigator screenNavigator, GameModel gameModel, GameView view){
        this.screenNavigator = screenNavigator;
        this.gameModel = gameModel;
        this.view = view;
        examController = new ExamController(view.getExamView());
        checkListController = new CheckListController(view.getCheckListView());
        List<String> codes = List.of(
                "ABCDEF482-731M-56",
                "ABCDEF195-824X-39",
                "ABCDEF637-291P-84",
                "ABCDEF853-416R-27",
                "ABCDEF204-958L-63",
                "ABCDEF719-362N-45",
                "ABCDEF581-047T-92",
                "ABCDEF326-815K-18",
                "ABCDEF943-572D-71",
                "ABCDEF168-439V-25",
                "ABCDEF572-183A-47",
                "ABCDEF831-624B-91",
                "ABCDEF409-752C-36",
                "ABCDEF267-918D-54",
                "ABCDEF694-305E-82",
                "ABCDEF125-847F-19",
                "ABCDEF758-291G-63",
                "ABCDEF346-570H-28",
                "ABCDEF912-438J-75",
                "ABCDEF583-126K-41",
                "ABCDEF471-859L-32",
                "ABCDEF829-304M-67",
                "ABCDEF156-972N-83",
                "ABCDEF738-415P-29",
                "ABCDEF294-681Q-50",
                "ABCDEF615-237R-94",
                "ABCDEF903-568S-17",
                "ABCDEF427-193T-68",
                "ABCDEF861-745U-23",
                "ABCDEF350-926V-81",
                "ABCDEF782-514W-46",
                "ABCDEF139-867X-92",
                "ABCDEF546-320Y-15",
                "ABCDEF978-641Z-73",
                "ABCDEF213-795A-48",
                "ABCDEF684-152B-30",
                "ABCDEF395-827C-64",
                "ABCDEF720-469D-11",
                "ABCDEF148-953E-87",
                "ABCDEF567-214F-39",
                "ABCDEF832-670G-52",
                "ABCDEF406-318H-96",
                "ABCDEF951-742J-24",
                "ABCDEF278-536K-70",
                "ABCDEF643-189L-35",
                "ABCDEF517-864M-62",
                "ABCDEF390-251N-98",
                "ABCDEF764-923P-14",
                "ABCDEF185-407Q-56",
                "ABCDEF629-315R-83"
        );
        computerController = new ComputerController(view.getComputerView(), codes,view::closeComputerView);
        setUpListeners();
    }

    private void setUpListeners(){
        //Exam clicked
        Clickable.enable(view.getExamSprite(),()-> view.showExamAndCheckList(),Color.WHITE);
        //CheckList clicked
        Clickable.enable(view.getCheckListSprite(),()-> view.showExamAndCheckList(),Color.WHITE);
        // ExamView background clicked - close examView and checklistView
        Clickable.enable(view.getExamView().getBackgroundSprite(), ()-> view.closeExamAndCheckList());
        // Lamp clicked
        Clickable.enable(view.getToggleLightSprite(), ()-> view.toggleLight(), Color.WHITE);
        //Computer clicked
        Clickable.enable(view.getComputerSprite(),()-> view.createComputerView(), Color.WHITE);
        //Stamps Draggable
        Clickable.enable(view.getFailStampSprite(),()-> stampExam(StampType.FAILED),Color.WHITE);
        Clickable.enable(view.getPassStampSprite(),()->stampExam(StampType.PASSED),Color.WHITE);
        //Pen draggable
        Draggable.enable(view.getPenSprite(),Color.WHITE);
        //menu clicked
        Clickable.enable(view.getMenuButton(), ()->view.createMenuView(),Color.WHITE);
        // in menu, Continue clicked
        Clickable.enable(view.getMenuView().getContinueButton(),()-> view.closeMenuView(), Color.WHITE);
        // in menu, levels clicked
        Clickable.enable(view.getMenuView().getLevelButton(), ()-> screenNavigator.showLevelScreen(), Color.WHITE); // Behöver mer logik bakom
        // in menu, quit clicked
        Clickable.enable(view.getMenuView().getQuitButton(), ()-> screenNavigator.showHomeScreen(),Color.WHITE); // Behöver mer logik
    }

    private void updateCurrentExam(){
        gameModel.nextExam();
        view.getExamView().updateExam(gameModel.getCurrentExam());
        view.getCheckListView().updateCheckList(gameModel.getCurrentCheckList());

        checkListController.updateListners();
        examController.reset();
        examController.updateListener();

    }
    private void stampExam(StampType stampType){
        if(!stamped) {
            view.showStampAnimation(stampType);
            stamped=true;
            // TODO jämnför spelarens svar med exams examStatus- CheckListEvalution
        }
    }



}
