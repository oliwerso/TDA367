package game.controller;

import game.service.Clickable;
import game.view.HomeView;

public class HomeController {

    private final HomeView view;
    private final ScreenNavigator screenNavigator;


    public HomeController( ScreenNavigator screenNavigator,HomeView view){
        this.view= view;
        this.screenNavigator = screenNavigator;

        setUpListeners();

    }


    public void setUpListeners(){

        Clickable.enable(view.getPlayButton(),() -> screenNavigator.showLevelScreen());

        //TODO: ändra action vid implementerad shop och settings sidor.
        Clickable.enable(view.getShopButton(), this::playGame);
        Clickable.enable(view.getSettings(),this:: playGame);

    }

    public void playGame(){
        System.out.println("play GAme!!!!");
    }
}
