package game.model.Generator;

import game.model.RandomizationType;

import java.time.LocalDate;
import java.util.Random;

public class DateGenerator {
    private final Random random = new Random();

    public LocalDate Generate(){
        //Alternativt, finns det en Date time formatter.
        // Den kan sätta ordningen på dag och månader,
        // så teknisk sätt skulle vi kunna använda oss av LocalDate.now(), aka. dagens datum.

        long minDay = LocalDate.of(2020, 1, 1).toEpochDay();
        long maxDay = LocalDate.of(2026, 12, 31).toEpochDay();

        long randomDay = minDay + random.nextLong(maxDay - minDay + 1);

        return LocalDate.ofEpochDay(randomDay);
    }

}
