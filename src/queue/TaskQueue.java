package queue;

import task.Task;

public interface TaskQueue {

    void submit(Task task) throws InterruptedException;

    Task take() throws InterruptedException;

    int size();

    boolean isEmpty();

    int remainingCapacity();
}
