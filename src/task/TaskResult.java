package task;

import java.time.Duration;

public class TaskResult {


    private final boolean successful;
    private final String message;
    private final Throwable exception;
    private final Duration executionTime;

    public TaskResult(boolean successful, String message, Throwable exception, Duration executionTime) {
        this.successful = successful;
        this.message = message;
        this.exception = exception;
        this.executionTime = executionTime;
    }

    public boolean isSuccessful() {
        return successful;
    }
    
    public String getMessage() {
        return message;
    }

    public Throwable getException() {
        return exception;
    }

    public Duration getExecutionTime() {
        return executionTime;
    }

    
}
