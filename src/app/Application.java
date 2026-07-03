package app;

import task.Task;
import task.TaskResult;
import task.TaskType;

public class Application {

    private final Bootstrap bootstrap;

    public Application() {

        bootstrap = new Bootstrap();

    }

    public void start() {

        bootstrap.getExecutionService().start();

        try {

            for (int i = 1; i <= 100; i++) {

                final int taskNumber = i;

                bootstrap.getTaskService().submit(

                        new Task(

                                taskNumber,

                                "Task-" + taskNumber,

                                TaskType.EMAIL,

                                () -> {

                                    if (taskNumber % 15 == 0) {

                                        throw new RuntimeException(
                                                "Simulated Failure");

                                    }

                                    Thread.sleep(1000);

                                    return new TaskResult(

                                            true,

                                            "Completed",

                                            null,

                                            null

                                );

                                }

                        )

                );

            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        }

    }

}