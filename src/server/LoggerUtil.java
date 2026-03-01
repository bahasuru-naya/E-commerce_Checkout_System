package server;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class LoggerUtil {

    // Format: HH:mm:ss.SSS  (milliseconds only)
    private static final DateTimeFormatter formatter =
            DateTimeFormatter.ofPattern("HH:mm:ss.SSS");

    public static void log(String message) {
        System.out.printf("[%s] [%s] %s%n",
                LocalTime.now().format(formatter),
                Thread.currentThread().getName(),
                message);
    }
}