package game.model.generator;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import game.model.generator.NameGenerator;
class NameGeneratorTest {

    @Test
    void generateName_returnsFirstAndLastNameFromResources() throws IOException {
        List<String> firstNames = readNames("/game/FirstNames.txt");
        List<String> lastNames = readNames("/game/LastNames.txt");

        String generated = new NameGenerator().generateName();
        String[] parts = generated.split(" ");

        assertEquals(2, parts.length);
        assertTrue(firstNames.contains(parts[0]));
        assertTrue(lastNames.contains(parts[1]));
    }

    @Test
    void generateName_returnsNonBlankName() {
        String name = new NameGenerator().generateName();

        assertNotNull(name);
        assertFalse(name.isBlank());
    }

    private List<String> readNames(String resource) throws IOException {
        try (InputStream stream = getClass().getResourceAsStream(resource)) {
            assertNotNull(stream, "Missing test resource: " + resource);

            return new String(stream.readAllBytes(), StandardCharsets.UTF_8)
                    .lines()
                    .toList();
        }
    }
}
