package executor;

import java.util.concurrent.*;

public final class ThreadPoolProvider {

    private ThreadPoolProvider() {
    }

    public static ThreadPoolExecutor create(
            int poolSize,
            int queueCapacity) {

        return new ThreadPoolExecutor(

                poolSize,

                poolSize,

                0L,

                TimeUnit.MILLISECONDS,

                new ArrayBlockingQueue<>(queueCapacity),

                new EngineThreadFactory(),

                new ThreadPoolExecutor.AbortPolicy()

        );
    }

}