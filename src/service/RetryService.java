package service;

import queue.TaskQueue;
import scheduler.RetryPolicy;
import task.Task;

public class RetryService {

    private final RetryPolicy policy;

    private final TaskQueue queue;

    public RetryService(
            RetryPolicy policy,
            TaskQueue queue) {

        this.policy = policy;
        this.queue = queue;

    }

    public boolean retry(Task task)
        throws InterruptedException {

    if (!policy.canRetry(task.getRetryCount())) {

        return false;

    }

    task.incrementRetryCount();

    queue.submit(task);

    return true;

    }

}