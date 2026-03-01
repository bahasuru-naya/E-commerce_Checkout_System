package server;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.atomic.AtomicInteger;

public class InventoryStore {

    private final Map<String, Integer> stock = new HashMap<>();
    private final boolean safeMode;
    private final boolean checkFT;
    private final boolean blocked;
    private final ReentrantLock lock = new ReentrantLock();

    private final AtomicInteger successCount = new AtomicInteger(0);
    private final AtomicInteger failureCount = new AtomicInteger(0);

    public InventoryStore(boolean safeMode, boolean checkFT, boolean blocked) {
        this.safeMode = safeMode;
        this.checkFT = checkFT;
        this.blocked = blocked;
        stock.put("Laptop", 10);
    }

    // UNSAFE VERSION (race condition state)
    public boolean purchaseUnsafe(String item,int requestId) {
        Integer current = stock.get(item);
        if (current == null) {
            LoggerUtil.log("[Request #" + requestId + "] Item not found!!!");
            return false;
        }
        LoggerUtil.log("[Request #" + requestId + "] Thread checks current stock. [Current "+item+" stock is - "+current+"]");
        if (current > 0) {
            sleep(100); // increase race condition chance
            try {
                PaymentService.processPayment(checkFT,blocked,requestId);
                stock.put(item, current - 1);
                return true;
            }catch (Exception e) {
                LoggerUtil.log(e.getMessage()+ " : ERROR !!!!!");
                return false;
            }
        }
        else{
            LoggerUtil.log("[Request " + requestId +"] Failed!. OUT OF STOCK!!!");
            return false;
        }

    }

    // SAFE VERSION
    public boolean purchaseSafe(String item, int requestId) {
        lock.lock();
        try {
            Integer current = stock.get(item);
            if (current == null) {
                LoggerUtil.log("[Request #" + requestId + "] Item not found!!!");
                return false;
            }
            LoggerUtil.log("[Request #" + requestId + "] Thread checks current stock. [Current "+item+" stock is - "+current+"]");
            if (current > 0) {
                try {
                    PaymentService.processPayment(checkFT,blocked,requestId);
                    stock.put(item, current - 1);
                    return true;
                }catch (Exception e) {
                    LoggerUtil.log( e.getMessage()+ " : ERROR !!!!!" );
                    return false;
                }
            }
            else{
                LoggerUtil.log("[Request #" + requestId +"] Failed!. OUT OF STOCK!!!");
                return false;
            }

        }
        finally {
            lock.unlock();
        }
    }

    public boolean purchase(String item, int requestId) {
        if (safeMode) {
            return purchaseSafe(item,requestId);
        } else {
            return purchaseUnsafe(item,requestId);
        }
    }

    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException ignored) {}
    }

    public void incrementSuccess() {
        successCount.incrementAndGet();
    }

    public void incrementFailure() {
        failureCount.incrementAndGet();
    }

    public int getSuccessCount() {
        return successCount.get();
    }

    public int getFailureCount() {
        return failureCount.get();
    }
}