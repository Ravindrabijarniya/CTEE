package metrics;

public class EngineStatistics {

    private final int runningTasks;
    private final long completedTasks;
    private final long failedTasks;
    private final long retriedTasks;

    private final int queueSize;
    private final int activeThreads;
    private final int poolSize;
    private final int largestPoolSize;

    private final double throughput;
    private final double failureRate;

    private final String status;

    public EngineStatistics(
            int runningTasks,
            long completedTasks,
            long failedTasks,
            long retriedTasks,
            int queueSize,
            int activeThreads,
            int poolSize,
            int largestPoolSize,
            double throughput,
            double failureRate,
            String status) {

        this.runningTasks = runningTasks;
        this.completedTasks = completedTasks;
        this.failedTasks = failedTasks;
        this.retriedTasks = retriedTasks;
        this.queueSize = queueSize;
        this.activeThreads = activeThreads;
        this.poolSize = poolSize;
        this.largestPoolSize = largestPoolSize;
        this.throughput = throughput;
        this.failureRate = failureRate;
        this.status = status;
    }

    public int runningTasks() {
        return runningTasks;
    }

    public long completedTasks() {
        return completedTasks;
    }

    public long failedTasks() {
        return failedTasks;
    }

    public long retriedTasks() {
        return retriedTasks;
    }

    public int queueSize() {
        return queueSize;
    }

    public int activeThreads() {
        return activeThreads;
    }

    public int poolSize() {
        return poolSize;
    }

    public int largestPoolSize() {
        return largestPoolSize;
    }

    public double throughput() {
        return throughput;
    }

    public double failureRate() {
        return failureRate;
    }

    public String status() {
        return status;
    }
}