package game.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import game.Game;
import game.model.progress.GameProgress;

import java.io.IOException;
import java.lang.runtime.ObjectMethods;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GameProgressService {
    private final ReadJSON readJSON = new ReadJSON();
    private final ObjectMapper mapper = new ObjectMapper();
    private final Path savePath = Paths.get(System.getProperty("user.home"), "the-examiner-saves",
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
        Files.createDirectories(savePath.getParent());
        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        mapper.writeValue(savePath.toFile(), progress);
    }
}
