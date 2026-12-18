package game.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;

public class ReadJSON {
    private final ObjectMapper mapper = new ObjectMapper();

    public <T> T load(String fileName, TypeReference<T> type)
            throws IOException {

        try (InputStream input = getClass().getResourceAsStream("/" + fileName)) {
            if (input == null) {
                throw new IOException("File not found: " + fileName);
            }
            return mapper.readValue(input, type);
        }
    }

    public <T> T loadFromFile(Path path, Class<T> type)
            throws IOException {
        return mapper.readValue(path.toFile(), type);
    }
}

