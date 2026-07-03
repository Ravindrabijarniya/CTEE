package metrics;

import executor.ExecutorManager;
import queue.TaskQueue;

public class EngineStatisticsSupplier {

    private final MetricsCollector metrics;
    private final ExecutorManager executor;
    private final TaskQueue queue;

    private final long startTime = System.currentTimeMillis();

    public EngineStatisticsSupplier(
            MetricsCollector metrics,
            ExecutorManager executor,
            TaskQueue queue) {

        this.metrics = metrics;
        this.executor = executor;
        this.queue = queue;
    }

    public EngineStatistics statistics() {

        long uptimeSec = (System.currentTimeMillis() - startTime) / 1000;

        long completed = metrics.getCompletedTasks();
        long failed = metrics.getFailedTasks();

        double throughput = uptimeSec == 0 ? 0 : (double) completed / uptimeSec;

        double failureRate = (completed + failed) == 0 ? 0 : (failed * 100.0) / (completed + failed);

        String status;

        if (failureRate < 5) {
            status = "HEALTHY";
        } else if (failureRate < 15) {
            status = "DEGRADED";
        } else {
            status = "CRITICAL";
        }

        return new EngineStatistics(
                metrics.getRunningTasks(),
                completed,
                failed,
                metrics.getRetriedTasks(),
                queue.size(),
                executor.getActiveThreadCount(),
                executor.getPoolSize(),
                executor.getLargestPoolSize(),
                throughput,
                failureRate,
                status);
    }
}