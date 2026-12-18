package game.controller;

import game.service.Clickable;
import game.service.Media;
import game.view.HomeView;
import javafx.scene.paint.Color;

public class HomeController {
    private final HomeView view;
    private final ScreenNavigator screenNavigator;

    public HomeController( ScreenNavigator screenNavigator,HomeView view){
        this.view = view;
        this.screenNavigator = screenNavigator;

        setUpListeners();
    }
    public void setUpListeners(){
        Clickable.enable(view.getPlayButton(),() -> screenNavigator.showLevelScreen(), Color.WHITE);

        //TODO: ändra action vid implementerad shop och settings sidor.
        Clickable.enable(view.getShopButton(), this::playGame, Color.WHITE);
        Clickable.enable(view.getSettings(),this:: playGame, Color.WHITE);
    }
    public void playGame(){
        Media.play("click.mp3");
        System.out.println("play GAme!!!!");
    }
}