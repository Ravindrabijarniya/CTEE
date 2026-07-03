package exporter;

import metrics.EngineStatistics;

import java.io.FileWriter;
import java.io.IOException;

import exception.EngineException;

public class TxtExporter {

    public void export(
            EngineStatistics statistics,
            String fileName) {

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("Concurrent Task Execution Engine\n");

            writer.write("-------------------------------\n");

            writer.write("Running Tasks : "
                    + statistics.runningTasks() + "\n");

            writer.write("Completed     : "
                    + statistics.completedTasks() + "\n");

            writer.write("Failed        : "
                    + statistics.failedTasks() + "\n");

            writer.write("Queue Size    : "
                    + statistics.queueSize() + "\n");

            writer.write("Active Threads: "
                    + statistics.activeThreads() + "\n");

        }

        catch (IOException e) {

            throw new EngineException(
        "Failed to export report.",
        e
);

        }

    }

}