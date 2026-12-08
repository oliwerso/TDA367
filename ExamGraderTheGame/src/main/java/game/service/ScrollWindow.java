package game.service;

import javafx.geometry.Bounds;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

public class ScrollWindow extends Sprite {
    private final Pane layer = new Pane();
    private final Pane content = new Pane();
    private final Rectangle thumb = new Rectangle();
    private final int viewW, viewH;
    private double offset = 0;

    public ScrollWindow(SpriteSheet background, int padding) {
        super(background);
        int s = GameSettings.getScreenScale();
        int pad = padding * s;
        viewW = (int) getViewport().getWidth() - 2 * pad;
        viewH = (int) getViewport().getHeight() - 2 * pad;

        setPickOnBounds(true);

        layer.setMinSize(viewW, viewH);
        layer.setPrefSize(viewW, viewH);
        layer.setMaxSize(viewW, viewH);
        layer.setClip(new Rectangle(viewW, viewH));
        layer.setPickOnBounds(false);
        content.setPickOnBounds(false);

        thumb.setWidth(2 * s);
        thumb.setFill(Color.WHITE);
        thumb.setMouseTransparent(true);

        layer.getChildren().addAll(content, thumb);

        // the layer follows the window, and hides with it
        layer.layoutXProperty().bind(layoutXProperty().add(pad));
        layer.layoutYProperty().bind(layoutYProperty().add(pad));
        layer.visibleProperty().bind(visibleProperty());

        setOnScroll(e -> { scrollBy(-e.getDeltaY()); e.consume(); });
        layer.setOnScroll(e -> { scrollBy(-e.getDeltaY()); e.consume(); });
    }

    /** Add this to the same parent as the window, right after it. */
    public Pane getLayer() { return layer; }

    @Override
    public void toFront() {
        super.toFront();
        layer.toFront();
    }

    public void add(BaseSprite sprite, double x, double y) {
        sprite.setPosition(x, y);
        content.getChildren().add(sprite);
    }

    public void clear() {
        content.getChildren().clear();
        scrollTo(0);
    }

    public void scrollBy(double realPixels) { scrollTo(offset + realPixels); }

    public void scrollTo(double realPixels) {
        int s = GameSettings.getScreenScale();
        offset = Math.max(0, Math.min(maxOffset(), realPixels));
        content.setLayoutY(-Math.round(offset / s) * s);
    }

    private double contentHeight() {
        Bounds b = content.getBoundsInLocal();
        return b.isEmpty() ? 0 : b.getMaxY();
    }

    private double maxOffset() { return Math.max(0, contentHeight() - viewH); }

}