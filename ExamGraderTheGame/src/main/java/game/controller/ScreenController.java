package game.controller;

import game.view.HomeView;

public class ScreenController {

    private HomeController homeController;

    public ScreenController(){
        homeController = new HomeController(new HomeView());
    }
}
