package game.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import game.model.QuestionList;

import java.io.IOException;
import java.io.InputStream;

public class readJSON {
    private final ObjectMapper mapper = new ObjectMapper();

    public <T> T load(String fileName, Class<T> type)
            throws IOException {

        try (InputStream input = getClass().getResourceAsStream("/" + fileName)) {
            if (input == null) {
                throw new IOException("File not found: " + fileName);
            }
            return mapper.readValue(input, type);
        }
    }
}

