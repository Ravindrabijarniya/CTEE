package task;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.concurrent.Callable;

public class Task {

    private final long taskId;

    private final String taskName;

    private final TaskType taskType;

    private final Callable<TaskResult> executable;

    private TaskStatus status;

    private int retryCount =0;

    private final LocalDateTime createdTime;

    private LocalDateTime startedTime;

    private LocalDateTime completedTime;

    private TaskResult result;

    public Task(
            long taskId,
            String taskName,
            TaskType taskType,
            Callable<TaskResult> executable) {

        if (taskId <= 0)
            throw new IllegalArgumentException("Task ID must be positive.");

        if (taskName == null || taskName.isBlank())
            throw new IllegalArgumentException("Task name cannot be blank.");

        this.taskId = taskId;

        this.taskName = taskName;

        this.taskType = Objects.requireNonNull(taskType);

        this.executable = Objects.requireNonNull(executable);

        this.status = TaskStatus.CREATED;

        this.createdTime = LocalDateTime.now();
    }

    public long getTaskId() {
        return taskId;
    }

    public String getTaskName() {
        return taskName;
    }

    public TaskType getTaskType() {
        return taskType;
    }

    public Callable<TaskResult> getExecutable() {
        return executable;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public int getRetryCount() {
        return retryCount;
    }

    public void incrementRetryCount() {
        retryCount++;
    }

    public LocalDateTime getCreatedTime() {
        return createdTime;
    }

    public LocalDateTime getStartedTime() {
        return startedTime;
    }

    public LocalDateTime getCompletedTime() {
        return completedTime;
    }

    public TaskResult getResult() {
        return result;
    }



    public void markValidated() {
        this.status = TaskStatus.VALIDATED;
    }


    public void markQueued() {
        this.status = TaskStatus.QUEUED;
    }

  
    public void markRunning() {
        this.status = TaskStatus.RUNNING;
        this.startedTime = LocalDateTime.now();
    }

     
    public void markCompleted(TaskResult result) {

        Objects.requireNonNull(result, "TaskResult cannot be null.");

        this.status = TaskStatus.COMPLETED;
        this.completedTime = LocalDateTime.now();
        this.result = result;
    }

    public void markFailed(TaskResult result) {

        Objects.requireNonNull(result, "TaskResult cannot be null.");

        this.status = TaskStatus.FAILED;
        this.completedTime = LocalDateTime.now();
        this.result = result;
    }

    
    public void markCancelled() {
        this.status = TaskStatus.CANCELLED;
        this.completedTime = LocalDateTime.now();
    }
}