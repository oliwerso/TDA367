
package game.service;

import javafx.scene.media.MediaPlayer;

import java.util.HashMap;
import java.util.Map;

public class Media {

    private static double masterVolume = 1;
    private static final Map<String, MediaPlayer> players = new HashMap<>();
    private static final Map<String, Double> baseVolumes = new HashMap<>();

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

        player.setVolume(baseVolumes.getOrDefault(name, 1.0) * masterVolume);   // new sounds respect the master volume
        player.stop();
        player.setCycleCount(cycleCount);
        player.play();
    }

    // stop, pause and resume stay as they are

    public static void setVolume(String name, double volume) {
        double base = Math.clamp(volume, 0, 1);
        baseVolumes.put(name, base);

        MediaPlayer player = players.get(name);
        if (player != null)
            player.setVolume(base * masterVolume);
    }

    public static void unload(String name) {
        MediaPlayer player = players.remove(name);
        baseVolumes.remove(name);

        if (player != null)
            player.dispose();
    }

    public static void setMasterVolume(double volume){
        masterVolume = Math.clamp(volume, 0, 1);

        for (Map.Entry<String, MediaPlayer> entry : players.entrySet()) {
            double base = baseVolumes.getOrDefault(entry.getKey(), 1.0);
            entry.getValue().setVolume(base * masterVolume);
        }
    }

    public static double getMasterVolume(){
        return masterVolume;
    }
}