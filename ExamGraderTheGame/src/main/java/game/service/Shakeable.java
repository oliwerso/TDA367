package game.service;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.Node;
import javafx.util.Duration;

public final class Shakeable {

    private Shakeable() {}

    public static void shake(Node... nodes) {

        Timeline shake = new Timeline();

        double[] offsets = {-3, 3, -1, 0};
        double[] times = {30, 60, 90, 120};

        for (Node node : nodes) {

            double originalY = node.getTranslateY();

            for (int i = 0; i < offsets.length; i++) {
                shake.getKeyFrames().add(
                        new KeyFrame(
                                Duration.millis(times[i]),
                                new KeyValue(
                                        node.translateYProperty(),
                                        originalY + offsets[i]
                                )
                        )
                );
            }
        }

        shake.play();
    }
}
