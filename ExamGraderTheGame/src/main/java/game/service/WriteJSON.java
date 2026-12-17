package game.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class WriteJSON {
    private final ObjectMapper mapper = new ObjectMapper();

    public <T> void saveToFile(Path path, T object) throws IOException {
        Files.createDirectories(path.getParent());

        mapper.enable(SerializationFeature.INDENT_OUTPUT);
        mapper.writeValue(path.toFile(), object);
    }
}