package logger;

import java.time.LocalDateTime;

public record LogEntry(

        LocalDateTime timestamp,

        String threadName,

        LogLevel level,

        String message

) {
}