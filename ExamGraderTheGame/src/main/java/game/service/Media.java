
package game.service;

import javafx.scene.media.MediaPlayer;

import java.util.HashMap;
import java.util.Map;

public class Media {

    private static final Map<String, MediaPlayer> players = new HashMap<>();

    private Media() {}

    public static void play(String name){play(name, 1);}

    public static void loop(String name){play(name, MediaPlayer.INDEFINITE);}

    public static void play(String name, int cycleCount) {

        MediaPlayer player = players.get(name);
        if (player == null) {
            var resource = Media.class.getResource("/game/sounds/" + name);
            if (resource == null) {
                throw new IllegalArgumentException(
                        "Could not find music file: " + name
                );
            }
            javafx.scene.media.Media media = new javafx.scene.media.Media(resource.toExternalForm());
            player = new MediaPlayer(media);
            players.put(name, player);
        }

        player.stop();
        player.setCycleCount(cycleCount);
        player.play();
    }

    public static void stop(String name) {
        MediaPlayer player = players.get(name);

        if (player != null)
            player.stop();
    }

    public static void pause(String name) {
        MediaPlayer player = players.get(name);

        if (player != null)
            player.pause();
    }

    public static void resume(String name) {
        MediaPlayer player = players.get(name);

        if (player != null)
            player.play();
    }

    public static void setVolume(String name, double volume) {
        MediaPlayer player = players.get(name);

        if (player != null)
            player.setVolume(Math.clamp(volume, 0, 1));
    }

    public static void unload(String name) {
        MediaPlayer player = players.remove(name);

        if (player != null)
            player.dispose();
    }
}
