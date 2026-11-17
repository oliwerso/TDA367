package game.service;

public class GameSettings {
    private static int screenWidth = 320;
    private static int screenHeight = 180;
    private static int screenScale = 1;

    public static int getScreenWidth() {
        return screenWidth;
    }
    public static int getScreenHeight() {
        return screenHeight;
    }
    public static int getScreenScale() { return screenScale; }

    public static void setScreenWidth(int width){
        if(width > 0){
            screenWidth = width;
        } else{
            throw new IllegalArgumentException();
        }
    }

    public static void setScreenHeight(int height){
        if(height > 0){
            screenHeight = height;
        } else{
            throw new IllegalArgumentException();
        }
    }

    public static void setScreenScale(int screenScale){
        GameSettings.screenScale = screenScale;
        setScreenHeight(screenHeight * screenScale);
        setScreenWidth(screenWidth * screenScale);
    }

}
