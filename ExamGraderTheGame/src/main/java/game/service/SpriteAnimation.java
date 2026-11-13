package game.service;

import javafx.geometry.Rectangle2D;

import java.util.ArrayList;
import java.util.List;

public class SpriteAnimation {
    private ArrayList<Rectangle2D> frames = new ArrayList<>();
    private double duration;

    public SpriteAnimation (double duration) {
        this.duration = duration;
    }

    public SpriteAnimation (ArrayList<Rectangle2D> frames, double duration) {
        this.frames = frames;
        this.duration = duration;
    }

    public void addFrame(Rectangle2D frame){
        if (frame == null)
            throw new RuntimeException("Trying to add empty frame");
        frames.add(frame);
    }

    public void removeFrame(int index) {
        if (index < 0 || index >= getFrameCount())
            throw new RuntimeException("Frame index out of range");
        frames.remove(index);
    }

    public ArrayList<Rectangle2D> getFrames(){
        return frames;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public double getDuration() {
        return duration;
    }

    public int getFrameCount() { return getFrames().size(); }

    public Rectangle2D getFrame(int i) {
        if (i > getFrameCount())
            throw new IndexOutOfBoundsException();
        return frames.get(i);
    }
}
