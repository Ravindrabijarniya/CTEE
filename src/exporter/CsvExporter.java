package exporter;

import metrics.EngineStatistics;

import java.io.FileWriter;
import java.io.IOException;

import exception.EngineException;

public class CsvExporter {

    public void export(
            EngineStatistics statistics,
            String fileName) {

        try (FileWriter writer = new FileWriter(fileName)) {

            writer.write("Running,Completed,Failed,Queue,Threads\n");

            writer.write(

                    statistics.runningTasks() + "," +

                            statistics.completedTasks() + "," +

                            statistics.failedTasks() + "," +

                            statistics.queueSize() + "," +

                            statistics.activeThreads()

            );

        }

        catch (IOException e) {

            throw new EngineException(
        "Failed to export report.",
        e
);

        }

    }

}