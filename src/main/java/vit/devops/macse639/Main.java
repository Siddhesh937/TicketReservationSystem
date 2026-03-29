package vit.devops.macse639;
import java.util.*;
//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("    TICKET RESERVATION SYSTEM     ");
        System.out.println("==========================================\n");

        // ── Setup ──────────────────────────────────────────────
        RailwayDatabase db         = new RailwayDatabase("DB_CENTRAL");
        TicketClerk     clerk      = new TicketClerk("Ravi Kumar", "Chennai Central", db);
        Passenger       passenger1 = new Passenger("Arjun Sharma", 28, "Chennai", db);
        Passenger       passenger2 = new Passenger("Priya Nair",   35, "Coimbatore", db);

        // ── 1. View Schedule ───────────────────────────────────
        System.out.println("--- 1. View Train Schedule ---");
        passenger1.viewSchedule();

        // ── 2. Search Trains ───────────────────────────────────
        System.out.println("\n--- 2. Search Trains ---");
        List<Train> trains = passenger1.searchTrains("Chennai", "Bangalore");
        System.out.println("Trains available: " + trains.size());

        // ── 3. Reserve Seat ────────────────────────────────────
        System.out.println("\n--- 3. Reserve Seat ---");
        System.out.println(passenger1.reserveSeat("Chennai", "Bangalore", "TN001"));

        // ── 4. Make Payment ────────────────────────────────────
        System.out.println("\n--- 4. Make Payment ---");
        Payment pay1 = passenger1.makePayment(650.0);
        System.out.println("Confirmed: " + pay1);

        // ── 5. Purchase Ticket ─────────────────────────────────
        System.out.println("\n--- 5. Purchase Ticket ---");
        Ticket t1 = passenger1.purchaseTicket("Chennai", "Bangalore", "TN001", 650.0);

        // ── 6. Clerk Issues Ticket ─────────────────────────────
        System.out.println("\n--- 6. Clerk Issues Ticket ---");
        Ticket t2 = clerk.reserveTicket(
                passenger2.getPassengerId(), "Coimbatore", "Chennai", "TN002", 480.0
        );

        // ── 7. All Issued Tickets ──────────────────────────────
        System.out.println("\n--- 7. All Issued Tickets ---");
        db.getAllTickets().forEach(System.out::println);

        // ── 8. Passenger Cancels Ticket ────────────────────────
        System.out.println("\n--- 8. Passenger Cancels Ticket ---");
        if (t1 != null) System.out.println(passenger1.cancelTicket(t1.getTicketNo()));

        // ── 9. Clerk Cancels Ticket ────────────────────────────
        System.out.println("\n--- 9. Clerk Cancels Ticket ---");
        System.out.println(clerk.cancelTicket(t2.getTicketNo()));

        // ── 10. Clerk Receives Payment ─────────────────────────
        System.out.println("\n--- 10. Clerk Receives Payment ---");
        System.out.println(clerk.receivePayment(t2.getTicketNo(), 480.0));

        // ── 11. Final Status ───────────────────────────────────
        System.out.println("\n--- 11. Final Ticket Status ---");
        db.getAllTickets().forEach(t -> System.out.println(
                t.getTicketNo() + " | " + (t.isCancelled() ? "CANCELLED" : "ACTIVE")
        ));

        System.out.println("\n========= Done Complete =========");
    }

}