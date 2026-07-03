package executor;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class EngineThreadFactory
        implements ThreadFactory {

    private final AtomicInteger counter = new AtomicInteger(1);

    @Override
    public Thread newThread(Runnable runnable) {

        Thread thread = new Thread(runnable);

        thread.setName(

                "CTEE-Worker-"

                        + counter.getAndIncrement()

        );

        return thread;

    }

}