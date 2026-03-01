package server;

import java.util.Random;

public class PaymentService {

    private static final Random random = new Random();

    public static void processPayment(boolean checkFT, boolean blocked, int requestId) throws Exception {

        LoggerUtil.log("[Request #" + requestId + "] Thread Processing payment...");
        if (blocked) {
            LoggerUtil.log("[Request #" + requestId + "] Blocked I/O - Thread waiting..................");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new Exception("[Request #" + requestId + "] Payment interrupted.");
            }
        }
        if (random.nextInt(2) == 0 && checkFT) { // simulate random failure
            throw new Exception("[Request #" + requestId +"] Payment Gateway Failure !!!!!");

        }
        LoggerUtil.log("[Request #" + requestId +"] *** Payment successful and completed. ***");

    }
}