package game.model.Generator;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;

public class NameGenerator {

    private static final Random random = new Random();

    private static final List<String> FirstNameList =
            loadNames("/FirstNames.txt");

    private static final List<String> LastNameList =
            loadNames("/LastNames.txt");



    private static List<String> loadNames(String resource) {
        try (InputStream stream =
                     NameGenerator.class.getResourceAsStream(resource)) {

            if (stream == null) {
                throw new IllegalStateException(
                        "Resource not found: " + resource);
            }

            return new String(stream.readAllBytes(), StandardCharsets.UTF_8)
                    .lines()
                    .toList();

        } catch (IOException e) {
            throw new RuntimeException("Failed to load " + resource, e);
        }
    }


    public String generateName() {
        int choiceF = random.nextInt(FirstNameList.size());
        int choiceL = random.nextInt(LastNameList.size());

        String firstName = FirstNameList.get(choiceF);
        String lastName = LastNameList.get(choiceL);

        return firstName + " " + lastName;
    }
}
