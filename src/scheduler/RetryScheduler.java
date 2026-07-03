package scheduler;

import service.RetryService;
import task.Task;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class RetryScheduler {

    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    private final RetryService retryService;

    public RetryScheduler(
            RetryService retryService) {

        this.retryService = retryService;

    }

    public void scheduleRetry(
            Task task,
            long delaySeconds) {

        scheduler.schedule(() -> {

            try {

                retryService.retry(task);

            }

            catch (InterruptedException e) {

                Thread.currentThread().interrupt();

            }

        }, delaySeconds, TimeUnit.SECONDS);

    }

}