package client;

import server.CheckoutServer;
import server.LoggerUtil;
import java.util.ArrayList;
import java.util.List;

public class ClientSimulator {

    public static void runSimulation(CheckoutServer server) {
        List<Thread> threads = new ArrayList<>();

        for (int i = 1; i <= 20; i++) {
            int requestId = i;
            String itemname = "Laptop" ;

            Thread t = new Thread(() -> {
                LoggerUtil.log("Client " + requestId + " Requests " +itemname+ " to buy. [Request #" + requestId + "] submitted to server.... " );
                server.submitRequest("Laptop", requestId);
            });
            threads.add(t);
            t.start();
        }
        // Wait for ALL client threads to finish submitting before returning
        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}