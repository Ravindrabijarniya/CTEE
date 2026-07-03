package queue;

import task.Task;

import java.util.Objects;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class BlockingTaskQueue implements TaskQueue {

    private final BlockingQueue<Task> queue;

    public BlockingTaskQueue(int capacity) {
        if (capacity <= 0)
            throw new IllegalArgumentException("Capacity must be positive.");
        this.queue = new ArrayBlockingQueue<>(capacity);
    }

    @Override
    public void submit(Task task) throws InterruptedException {
        Objects.requireNonNull(task, "Task cannot be null.");
        task.markQueued();
        queue.put(task);
    }

    @Override
    public Task take() throws InterruptedException {
        return queue.take();
    }

    @Override
    public int size() {
        return queue.size();
    }

    @Override
    public boolean isEmpty() {
        return queue.isEmpty();
    }

    @Override
    public int remainingCapacity() {
        return queue.remainingCapacity();
    }
    
}
