package game.model.Generator;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Random;

public class NameGenerator {
    private final static Path First = Path.of("src/resources/FirstNames.txt");
    private final static Path Last = Path.of("src/resources/LastNames.txt");
    private static final Random random = new Random();
    static List<String> FirstNameList;

    static {
        try {
            FirstNameList = Files.readAllLines(First);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    static List<String> LastNameList;

    static {
        try {
            LastNameList = Files.readAllLines(Last);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String GenerateName(){
        int choiceF = random.nextInt(FirstNameList.size());
        int choiceL = random.nextInt(FirstNameList.size());
        String FirstName = FirstNameList.get(choiceF);
        String LastName = LastNameList.get(choiceL);

        return FirstName + " " + LastName;
    }
}
