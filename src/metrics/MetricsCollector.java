package metrics;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.LongAdder;

public class MetricsCollector {

    private final AtomicInteger runningTasks = new AtomicInteger();

    private final LongAdder completedTasks = new LongAdder();

    private final LongAdder failedTasks = new LongAdder();

    private final LongAdder retriedTasks = new LongAdder();

    public void taskStarted() {
        runningTasks.incrementAndGet();
    }

    public void taskCompleted() {
        runningTasks.decrementAndGet();
        completedTasks.increment();
    }

    public void taskFailed() {
        runningTasks.decrementAndGet();
        failedTasks.increment();
    }

    public void taskRetried() {
        retriedTasks.increment();
    }

    public int getRunningTasks() {
        return runningTasks.get();
    }

    public long getCompletedTasks() {
        return completedTasks.sum();
    }

    public long getFailedTasks() {
        return failedTasks.sum();
    }

    public long getRetriedTasks() {
        return retriedTasks.sum();
    }
}