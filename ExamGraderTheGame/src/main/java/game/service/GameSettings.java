package game.service;

public class GameSettings {
    private static final int baseWidth = 480;
    private static final int baseHeight = 270;

    private static int screenWidth = baseWidth;
    private static int screenHeight = baseHeight;
    private static int screenScale = 1;
    private static int screenHeightOffset = 40;

    public static int getScreenWidth() {
        return screenWidth;
    }
    public static int getScreenHeight() {
        return screenHeight;
    }
    public static int getScreenScale() { return screenScale; }
    public static int getScreenHeightOffset(){return screenHeightOffset;}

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
        if (screenScale < 1) throw new IllegalArgumentException();
        GameSettings.screenScale = screenScale;
        setScreenWidth(baseWidth * screenScale);
        setScreenHeight(baseHeight * screenScale);
    }

    /** Biggest whole-number scale where the base size still fits the given area. */
    public static int fitScale(double availableWidth, double availableHeight) {
        int byWidth = (int) Math.ceil(availableWidth / baseWidth);
        int byHeight = (int) Math.ceil((availableHeight - screenHeightOffset) / baseHeight);
        return Math.max(1, Math.max(byWidth, byHeight));   // max, not min: must cover both directions
    }

    public static int getBaseWidth()  { return baseWidth; }
    public static int getBaseHeight() { return baseHeight; }
}