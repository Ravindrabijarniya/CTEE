package logger;

import java.time.LocalDateTime;

public class ConsoleLogger
        implements EngineLogger {

    private final LogFormatter formatter = new LogFormatter();

    private void log(
            LogLevel level,
            String message) {

        LogEntry entry =

                new LogEntry(

                        LocalDateTime.now(),

                        Thread.currentThread().getName(),

                        level,

                        message

                );

        System.out.println(

                formatter.format(entry)

        );

    }

    @Override
    public void trace(String message) {

        log(LogLevel.TRACE, message);

    }

    @Override
    public void debug(String message) {

        log(LogLevel.DEBUG, message);

    }

    @Override
    public void info(String message) {

        log(LogLevel.INFO, message);

    }

    @Override
    public void warn(String message) {

        log(LogLevel.WARN, message);

    }

    @Override
    public void error(String message) {

        log(LogLevel.ERROR, message);

    }

}