package metrics;

import java.util.concurrent.*;

public class MonitoringService {

    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public void start(
            DashboardRenderer renderer,
            EngineStatisticsSupplier supplier) {

        scheduler.scheduleAtFixedRate(() -> {

            renderer.render(supplier.statistics());

        }, 0, 5, TimeUnit.SECONDS);
    }
}