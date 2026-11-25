package game.controller;

import game.service.Clickable;
import game.view.HomeView;

public class HomeController {

    private HomeView view;

    public HomeController(HomeView view){
        this.view= view;
        setUpListeners();
    }

    public void setUpListeners(){

        Clickable.enable(view.getPlayButton(),this::playGame);
//        view.getPlayButton().setOnMouseClicked(event -> playGame());
//
//
//        view.getPlayButton().setOnMouseEntered(event -> {
//            view.setPlayButtonGlow(true);
//        });
//
//        view.getPlayButton().setOnMouseExited(event -> {
//            view.setPlayButtonGlow(false);
//        });
    }

    public void playGame(){
        System.out.println("play GAme!!!!");
    }
}
