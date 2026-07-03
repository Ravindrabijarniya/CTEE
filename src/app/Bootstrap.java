package app;

import config.ConfigurationLoader;
import config.EngineConfiguration;
import executor.ExecutorManager;
import logger.ConsoleLogger;
import logger.EngineLogger;
import metrics.DashboardRenderer;
import metrics.EngineStatisticsSupplier;
import metrics.MetricsCollector;
import metrics.MonitoringService;
import queue.BlockingTaskQueue;
import queue.TaskQueue;
import scheduler.RetryPolicy;
import scheduler.RetryScheduler;
import service.ExecutionService;
import service.RetryService;
import service.TaskService;
import worker.Worker;

public class Bootstrap {

    private final EngineConfiguration configuration;

    private final TaskQueue queue;

    private final ExecutorManager executor;

    private final MetricsCollector metrics;

    private final EngineLogger logger;

    private final TaskService taskService;

    private final ExecutionService executionService;

    private final RetryService retryService;

    private final RetryScheduler retryScheduler;

    private final MonitoringService monitoringService;

    private final DashboardRenderer dashboardRenderer;

    public Bootstrap() {


        configuration = new ConfigurationLoader().load();

        logger = new ConsoleLogger();

        metrics = new MetricsCollector();

        queue = new BlockingTaskQueue(
                configuration.getQueueCapacity());

        RetryPolicy retryPolicy = new RetryPolicy(
                configuration.getRetryCount());

        taskService = new TaskService(queue);

        retryService = new RetryService(
                retryPolicy,
                queue);


        Worker worker = new Worker();

        executor = new ExecutorManager(
                configuration.getThreadPoolSize(),
                configuration.getQueueCapacity(),
                worker,
                metrics,
                logger,
                retryService);

        executionService = new ExecutionService(
                queue,
                executor);


        retryScheduler = new RetryScheduler(
                retryService);

        dashboardRenderer = new DashboardRenderer();
                

        EngineStatisticsSupplier supplier = new EngineStatisticsSupplier(
                metrics,
                executor,
                queue);

        monitoringService = new MonitoringService();

        monitoringService.start(
                dashboardRenderer,
                supplier);
    }

    public TaskService getTaskService() {
        return taskService;
    }

    public ExecutionService getExecutionService() {
        return executionService;
    }

    public MonitoringService getMonitoringService() {
        return monitoringService;
    }

    public MetricsCollector getMetricsCollector() {
        return metrics;
    }

    public EngineLogger getLogger() {
        return logger;
    }
}