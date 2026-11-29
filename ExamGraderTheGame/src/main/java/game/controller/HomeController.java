package game.controller;

import game.service.Clickable;
import game.view.HomeView;

public class HomeController {

    private HomeView view;

    public HomeController(HomeView view){
        this.view= view;
        setUpListeners();
    }

    public HomeView getView(){return view;}

    public void setUpListeners(){

        Clickable.enable(view.getPlayButton(),this::playGame);
        Clickable.enable(view.getShopButton(), this::playGame);
        Clickable.enable(view.getSettings(),this:: playGame);

    }

    public void playGame(){
        System.out.println("play GAme!!!!");
    }
}
