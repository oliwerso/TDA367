package game.controller;

import game.view.HomeView;

public class HomeController {

    private HomeView view;

    public HomeController(HomeView view){
        this.view= view;
        setUpListeners();
    }

    public void setUpListeners(){
        view.getPlayButton().setOnMouseClicked(event -> playGame());


        view.getPlayButton().setOnMouseEntered(event -> {
            view.setPlayButtonGlow(true);
        });

        view.getPlayButton().setOnMouseExited(event -> {
            view.setPlayButtonGlow(false);
        });
    }

    public void playGame(){
        System.out.println("play GAme!!!!");
    }
}
