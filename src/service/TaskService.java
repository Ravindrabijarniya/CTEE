package service;

import queue.TaskQueue;
import task.Task;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TaskService {

    private final TaskQueue queue;

    private final Map<Long, Task> registry =
            new ConcurrentHashMap<>();

    public TaskService(TaskQueue queue) {

        this.queue = queue;

    }

    public void submit(Task task)
            throws InterruptedException {

        registry.put(task.getTaskId(), task);

        queue.submit(task);

    }

    public Task findById(long id) {

        return registry.get(id);

    }

}