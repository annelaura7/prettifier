import java.time.OffsetDateTime;
import java.time.ZoneOffset;

public class Example {

    public static void main(String[] args) {

        OffsetDateTime departure = OffsetDateTime.of(
            2026, 2, 1,
            14, 30, 0, 0,
            ZoneOffset.of("+02:00")
        );

        System.out.println(departure);
        // 2026-02-01T14:30+02:00
    }
}