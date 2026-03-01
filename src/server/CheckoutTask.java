package server;

public class CheckoutTask implements Runnable {

    private final InventoryStore inventory;
    private final String item;
    private final int requestId;
    private final long startTime;

    public CheckoutTask(InventoryStore inventory, String item, int requestId,long startTime) {
        this.inventory = inventory;
        this.item = item;
        this.requestId = requestId;
        this.startTime = startTime;
    }

    @Override
    public void run() {
            long endTime = System.currentTimeMillis();
            long waitingTimems = (endTime - startTime);
            LoggerUtil.log("[Request #" + requestId +"] Thread assigned to Thread pool. Thread started checkout ... [Thread waiting time - "+waitingTimems+" ms]");

            boolean success = inventory.purchase(item,requestId);

            if (!success) {
                inventory.incrementFailure();
                LoggerUtil.log("[Request #" + requestId + "] ------- Checkout Failed -------");
            }
            else{
                inventory.incrementSuccess();
                LoggerUtil.log("[Request #" + requestId +"] ******* Checkout Successful and completed *******");
            }

    }
}