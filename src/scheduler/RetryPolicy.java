package scheduler;

public class RetryPolicy {

    private final int maxRetries;

    public RetryPolicy(int maxRetries) {

        if (maxRetries < 0)
            throw new IllegalArgumentException();

        this.maxRetries = maxRetries;
    }

    public boolean canRetry(int retryCount) {

        return retryCount < maxRetries;

    }

    public int getMaxRetries() {

        return maxRetries;

    }

}