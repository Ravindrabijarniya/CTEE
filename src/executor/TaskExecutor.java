package executor;

import task.Task;

public interface TaskExecutor {

    void execute(Task task);

    void shutdown();

    int getActiveThreadCount();

}