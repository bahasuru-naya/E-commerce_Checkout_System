package server;

import java.util.concurrent.Executors;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class CheckoutServer {

    private final ThreadPoolExecutor executor;
    public final InventoryStore inventory;

    public CheckoutServer(boolean safeMode, boolean checkFT, boolean blocked) {
        this.executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(5); // 5 Limited threads
        this.inventory = new InventoryStore(safeMode, checkFT, blocked);
    }

    public synchronized void submitRequest(String item, int requestId) {
        long startTime = System.currentTimeMillis();
        executor.submit(new CheckoutTask(inventory, item, requestId,startTime));
        int queueSize = executor.getQueue().size();

        if (queueSize > 0) {
            LoggerUtil.log("[Request #" + requestId + "] Thread pool is full (5/5)!! Thread is waiting in queue.. [Current queue size: " + queueSize+"]");
        }
        else{
            LoggerUtil.log("[Request #" + requestId + "] Thread is assigning to thread in Thread pool");
        }

    }

    public void awaitCompletion() {
        try {
            executor.shutdown();
            boolean finished = executor.awaitTermination(60, TimeUnit.SECONDS);
            if (!finished) {
                LoggerUtil.log("[Server] Timeout reached! Force shutting down executor...");
                executor.shutdownNow();
            } else {
                LoggerUtil.log("[Server] Executor ran all tasks successfully....");
            }
        } catch (InterruptedException e) {
            LoggerUtil.log("[Server] Main thread interrupted while waiting for tasks to complete.");
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }

}