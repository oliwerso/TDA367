package game.service;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;

public abstract class BaseSprite extends ImageView {
    protected BaseSprite(Image img){super(img);}
    public abstract void setOutline(Color color);
    public abstract void setPosition(double x, double y);
}
