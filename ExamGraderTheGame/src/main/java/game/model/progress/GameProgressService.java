package game.model.progress;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import game.service.ReadJSON;
import game.service.WriteJSON;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GameProgressService {
    private final ReadJSON readJSON = new ReadJSON();
    private final WriteJSON writeJSON = new WriteJSON();

    private final Path savePath = Paths.get(System.getProperty("user.home"), "the-examiner-savefile",
            "game-progress.json");

    public GameProgress loadProgress() throws IOException {
        if (!Files.exists(savePath)) {
            GameProgress newProgress = new GameProgress();
            saveProgress(newProgress);
            return newProgress;
        }
        return readJSON.loadFromFile(savePath, GameProgress.class);
    }

    public void saveProgress(GameProgress progress) throws IOException {
        writeJSON.saveToFile(savePath, progress);
    }
}
