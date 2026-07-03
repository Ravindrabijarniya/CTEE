package task;

import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;

public final class TaskFactory {

    private static final AtomicLong COUNTER = new AtomicLong(1);

    private TaskFactory() {
    }

    public static Task create(
            String name,
            TaskType type,
            Callable<TaskResult> executable) {

        return new Task(
                COUNTER.getAndIncrement(),
                name,
                type,
                executable);
    }
}