package config;

/**
 * Stores all engine configuration values.
 */
public class EngineConfiguration {

    private final int threadPoolSize;

    private final int queueCapacity;

    private final int retryCount;

    private final String logLevel;

    public EngineConfiguration(
            int threadPoolSize,
            int queueCapacity,
            int retryCount,
            String logLevel) {

        this.threadPoolSize = threadPoolSize;
        this.queueCapacity = queueCapacity;
        this.retryCount = retryCount;
        this.logLevel = logLevel;
    }

    public int getThreadPoolSize() {
        return threadPoolSize;
    }

    public int getQueueCapacity() {
        return queueCapacity;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public String getLogLevel() {
        return logLevel;
    }
}