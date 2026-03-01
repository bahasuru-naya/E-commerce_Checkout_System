import server.CheckoutServer;
import client.ClientSimulator;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        System.out.println("╔════════════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                                        ║");
        System.out.println("║  ███████╗      ██████╗ ██████╗ ███╗   ███╗███╗   ███╗███████╗██████╗  ██████╗███████╗  ║");
        System.out.println("║  ██╔════╝     ██╔════╝██╔═══██╗████╗ ████║████╗ ████║██╔════╝██╔══██╗██╔════╝██╔════╝  ║");
        System.out.println("║  █████╗       ██║     ██║   ██║██╔████╔██║██╔████╔██║█████╗  ██████╔╝██║     █████╗    ║");
        System.out.println("║  ██╔══╝       ██║     ██║   ██║██║╚██╔╝██║██║╚██╔╝██║██╔══╝  ██╔══██╗██║     ██╔══╝    ║");
        System.out.println("║  ███████╗     ╚██████╗╚██████╔╝██║ ╚═╝ ██║██║ ╚═╝ ██║███████╗██║  ██║╚██████╗███████╗  ║");
        System.out.println("║  ╚══════╝      ╚═════╝ ╚═════╝ ╚═╝     ╚═╝╚═╝     ╚═╝╚══════╝╚═╝  ╚═╝ ╚═════╝╚══════╝  ║");
        System.out.println("║                                                                                        ║");
        System.out.println("║   ██████╗██╗  ██╗███████╗ ██████╗██╗  ██╗ ██████╗ ██╗   ██╗████████╗                   ║");
        System.out.println("║  ██╔════╝██║  ██║██╔════╝██╔════╝██║ ██╔╝██╔═══██╗██║   ██║╚══██╔══╝                   ║");
        System.out.println("║  ██║     ███████║█████╗  ██║     █████╔╝ ██║   ██║██║   ██║   ██║                      ║");
        System.out.println("║  ██║     ██╔══██║██╔══╝  ██║     ██╔═██╗ ██║   ██║██║   ██║   ██║                      ║");
        System.out.println("║  ╚██████╗██║  ██║███████╗╚██████╗██║  ██╗╚██████╔╝╚██████╔╝   ██║                      ║");
        System.out.println("║   ╚═════╝╚═╝  ╚═╝╚══════╝ ╚═════╝╚═╝  ╚═╝ ╚═════╝  ╚═════╝   ╚═╝                       ║");
        System.out.println("║                                                                                        ║");
        System.out.println("║  ███████╗██╗   ██╗███████╗████████╗███████╗███╗   ███╗                                 ║");
        System.out.println("║  ██╔════╝╚██╗ ██╔╝██╔════╝╚══██╔══╝██╔════╝████╗ ████║                                 ║");
        System.out.println("║  ███████╗ ╚████╔╝ ███████╗   ██║   █████╗  ██╔████╔██║                                 ║");
        System.out.println("║  ╚════██║  ╚██╔╝  ╚════██║   ██║   ██╔══╝  ██║╚██╔╝██║                                 ║");
        System.out.println("║  ███████║   ██║   ███████║   ██║   ███████╗██║ ╚═╝ ██║                                 ║");
        System.out.println("║  ╚══════╝   ╚═╝   ╚══════╝   ╚═╝   ╚══════╝╚═╝     ╚═╝                                 ║");
        System.out.println("║                                                                                        ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ GROUP 1  |  MEMBERS                                                                    ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                                        ║");
        System.out.println("║ * B/BCE/23/0008  - P.H.D.B. Nayanakantha                                               ║");
        System.out.println("║                                                                                        ║");
        System.out.println("║ * D/BCE/23/0013  - J.A.R.N. Jayasinghe                                                 ║");
        System.out.println("║                                                                                        ║");
        System.out.println("╣════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ SIMULATION BACKGROUND                                                                  ║");
        System.out.println("╠════════════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║ This simulation models a high-concurrency e-commerce checkout environment              ║");
        System.out.println("║ where multiple clients attempt to purchase a limited-stock product                     ║");
        System.out.println("║ at the same time.                                                                      ║");
        System.out.println("║                                                                                        ║");
        System.out.println("║ Scenario Setup:                                                                        ║");
        System.out.println("║  • Inventory details : Product - Laptop                                                ║");
        System.out.println("║                      : Initial Stock - 10 units                                        ║");
        System.out.println("║  • Client Requests   : 20 concurrent checkout requests for laptop                      ║");
        System.out.println("║  • Server Threads    : 5 (Fixed Thread Pool)                                           ║");
        System.out.println("║                                                                                        ║");
        System.out.println("║ The server is intentionally limited to 5 worker threads to simulate                    ║");
        System.out.println("║ a real-world production server with constrained resources.                             ║");
        System.out.println("╚════════════════════════════════════════════════════════════════════════════════════════╝");


        System.out.println("\n========= BEST VERSION (No race condition Demo) =========================\n");
        CheckoutServer safeServer = new CheckoutServer(true, false, false);
        ClientSimulator.runSimulation(safeServer);

        safeServer.awaitCompletion();
        System.out.println("==========================================================================");
        System.out.println("Total Successful Checkouts: " + safeServer.inventory.getSuccessCount());
        System.out.println("Total Failed Checkouts: " + safeServer.inventory.getFailureCount());
        System.out.println("==========================================================================");

        System.out.println("\n========= UNSAFE VERSION (Race Condition Demo) =========================\n");
        CheckoutServer unsafeServer = new CheckoutServer(false,false,false);
        ClientSimulator.runSimulation(unsafeServer);

        unsafeServer.awaitCompletion();
        System.out.println("==========================================================================");
        System.out.println("Total Successful Checkouts: " + unsafeServer.inventory.getSuccessCount());
        System.out.println("Total Failed Checkouts: " + unsafeServer.inventory.getFailureCount());
        System.out.println("==========================================================================");

        System.out.println("\n========= RANDOM PAYMENT FAILURE THREAD (Fault Tolerance Demo) =========\n");
        CheckoutServer FTServer = new CheckoutServer(true,true,false);
        ClientSimulator.runSimulation(FTServer);

        FTServer.awaitCompletion();
        System.out.println("==========================================================================");
        System.out.println("Total Successful Checkouts: " + FTServer.inventory.getSuccessCount());
        System.out.println("Total Failed Checkouts: " + FTServer.inventory.getFailureCount());
        System.out.println("==========================================================================");

        System.out.println("\n========= SIMULATING BLOCKING I/O (Thread Exhaustion Demo) =============\n");
        CheckoutServer blockServer = new CheckoutServer(true,false,true);
        ClientSimulator.runSimulation(blockServer);

        blockServer.awaitCompletion();
        System.out.println("==========================================================================");
        System.out.println("Total Successful Checkouts: " + blockServer.inventory.getSuccessCount());
        System.out.println("Total Failed Checkouts: " + blockServer.inventory.getFailureCount());
        System.out.println("==========================================================================");

    }
}