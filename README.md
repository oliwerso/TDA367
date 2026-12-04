# ExamGraderTheGame

A pixel-art game where you play as an exam grader. This is not yet done!
What is currently possible in the game is only an estimation of what it will look and feel like. It os not possble to grade an exam yet, however, you can click
in check boxes and you can scroll through pages.

Built with **Java** and **JavaFX** as a group project


## Features

- Pixel-art graphics that stay sharp at any screen size (whole-number scaling)
- Draggable and clickable sprites, with a hover outline
- Sprite sheet animations
- Bitmap text rendered from a pixel font (TTF or PNG sheet)
- Level selection screen with horizontal scrolling
- Sound and music with a master volume

## Requirements

- **JDK 27** with JavaFX included (we use **Liberica Full JDK**)
- Maven
- IntelliJ IDEA is recommended


Run `Launcher`, not `Game`. `Launcher` only calls `Game.main`, which avoids the "JavaFX runtime components are missing" error when the project is run as a packaged JAR.


## Project structure

```
src/main/java/game/
├── Game.java            Entry point: sets the screen scale and starts the app
├── Launcher.java        Calls Game.main
├── model/               Game data and rules, no drawing code
├── view/                Screens and what is drawn (HomeView, LevelView, ...)
├── controller/          Input handling and navigation (ScreenController, ...)
└── service/             Helpers: sprites, fonts, settings, audio

src/main/resources/game/
├── sprites/             PNG sprite sheets
├── fonts/               TTF pixel fonts
└── sounds/              Music and sound effects
```

The project follows a model, view, controller split. Controllers react to clicks and update the model, and views display it.
