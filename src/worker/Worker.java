// package worker;

// import task.Task;
// import task.TaskResult;

// public class Worker {

//     public void execute(Task task) {

//         try {

//             task.markRunning();

//             TaskResult result = task.getExecutable().call();

//             if (result == null) {

//                 result = new TaskResult(

//                         true,

//                         "Task completed.",

//                         null,

//                         null

//                 );

//             }

//             task.markCompleted(result);

//         } catch (Exception ex) {

//             TaskResult result = new TaskResult(
//                     false,
//                     ex.getMessage(),
//                     ex,
//                     null);

//             task.markFailed(result);

//         }

//     }

// }

package worker;

import task.Task;
import task.TaskResult;

public class Worker {

    public TaskResult execute(Task task) {

        try {

            task.markRunning();

            TaskResult result = task.getExecutable().call();

            task.markCompleted(result);

            return result;

        } catch (Exception ex) {

            TaskResult result = new TaskResult(
                    false,
                    ex.getMessage(),
                    ex,
                    null);

            task.markFailed(result);

            return result;
        }
    }
}