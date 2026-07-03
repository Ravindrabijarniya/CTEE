package metrics;

public class DashboardRenderer {

    

    public void render(EngineStatistics stats) {

        System.out.println("\n======================================");
        System.out.println("        CTEE ENGINE DASHBOARD");
        System.out.println("======================================");

        System.out.println("Status           : " + stats.status());

        System.out.println("Running Tasks    : " + stats.runningTasks());
        System.out.println("Completed Tasks  : " + stats.completedTasks());
        System.out.println("Failed Tasks     : " + stats.failedTasks());
        System.out.println("Retried Tasks    : " + stats.retriedTasks());

        System.out.println("--------------------------------------");

        System.out.println("Queue Size       : " + stats.queueSize());
        System.out.println("Active Threads   : " + stats.activeThreads());
        System.out.println("Pool Size        : " + stats.poolSize());
        System.out.println("Largest Pool     : " + stats.largestPoolSize());

        System.out.println("--------------------------------------");

        System.out.println("Throughput (t/s) : " + stats.throughput());
        System.out.println("Failure Rate (%) : " + stats.failureRate());

        System.out.println("======================================\n");
    }
}