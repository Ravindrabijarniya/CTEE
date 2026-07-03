package logger;

import java.time.format.DateTimeFormatter;

public class LogFormatter {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern(
            "yyyy-MM-dd HH:mm:ss");

    public String format(LogEntry entry) {

        return String.format(

                "%s [%s] %-5s %s",

                FORMATTER.format(entry.timestamp()),

                entry.threadName(),

                entry.level(),

                entry.message()

        );

    }

}