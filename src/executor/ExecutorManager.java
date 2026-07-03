package executor;

import logger.EngineLogger;
import metrics.MetricsCollector;
import service.RetryService;
import task.Task;
import task.TaskResult;
import worker.Worker;

import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ExecutorManager implements TaskExecutor {

    private final ThreadPoolExecutor executor;

    private final Worker worker;

    private final MetricsCollector metrics;

    private final EngineLogger logger;

    private final RetryService retryService;

    public ExecutorManager(
            int poolSize,
            int queueCapacity,
            Worker worker,
            MetricsCollector metrics,
            EngineLogger logger,
            RetryService retryService) {

        this.worker = worker;
        this.metrics = metrics;
        this.logger = logger;
        this.retryService = retryService;

        executor = ThreadPoolProvider.create(
                poolSize,
                queueCapacity);
    }

    @Override
    public void execute(Task task) {

        executor.submit(() -> {

            metrics.taskStarted();

            logger.info("Task started: " + task.getTaskId());

            TaskResult result = worker.execute(task);

            if (result.isSuccessful()) {

                metrics.taskCompleted();

                logger.info("Task completed: " + task.getTaskId());

            } else {

                metrics.taskFailed();

                logger.error("Task failed: " + task.getTaskId());

                try {

                    retryService.retry(task);

                } catch (InterruptedException e) {

                    Thread.currentThread().interrupt();

                    logger.error("Retry interrupted for Task: " + task.getTaskId());

                }
            }

        });

    }

    @Override
    public void shutdown() {

        executor.shutdown();

        try {

            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {

                executor.shutdownNow();

            }

        } catch (InterruptedException ex) {

            executor.shutdownNow();

            Thread.currentThread().interrupt();

        }

    }

    @Override
    public int getActiveThreadCount() {

        return executor.getActiveCount();

    }

    public long getCompletedTaskCount() {

        return executor.getCompletedTaskCount();

    }

    public int getPoolSize() {

        return executor.getPoolSize();

    }

    public int getLargestPoolSize() {

        return executor.getLargestPoolSize();

    }

}