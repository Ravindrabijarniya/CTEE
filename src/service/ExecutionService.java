package service;

import executor.ExecutorManager;
import queue.TaskQueue;
import task.Task;

public class ExecutionService {

    private final TaskQueue queue;
    private final ExecutorManager executor;

    private Thread dispatcherThread;
    private volatile boolean running;

    public ExecutionService(
            TaskQueue queue,
            ExecutorManager executor) {

        this.queue = queue;
        this.executor = executor;
    }

    public void start() {

        if (running) {
            throw new IllegalStateException("ExecutionService already running");
        }

        running = true;

        dispatcherThread = new Thread(this::dispatchLoop);
        dispatcherThread.setName("CTEE-Dispatcher");
        dispatcherThread.start();
    }

    private void dispatchLoop() {

        while (running) {

            try {

                Task task = queue.take();

                executor.execute(task);

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public void stop() {

        running = false;

        if (dispatcherThread != null) {
            dispatcherThread.interrupt();
        }

        executor.shutdown();
    }
}