package vit.devops.macse639;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class TicketReservationSystemTest {

    private RailwayDatabase db;
    private TicketClerk clerk;
    private Passenger passenger;

    @BeforeEach
    void setUp() {
        db        = new RailwayDatabase("DB_TEST");
        clerk     = new TicketClerk("Ravi Kumar", "Chennai", db);
        passenger = new Passenger("Arjun", 25, "Chennai", db);
    }

    @Test
    @DisplayName("TC01 - Payment amount is stored correctly")
    void testPaymentAmount() {
        Payment payment = new Payment(500.0);
        assertEquals(500.0, payment.getAmount());
    }

    @Test
    @DisplayName("TC02 - New ticket is not cancelled")
    void testTicketNotCancelled() {
        Train train   = new Train("TN001", "Express");
        Ticket ticket = new Ticket("TKT001", "Chennai",
                "Bangalore", "P001", 650.0, train);
        assertFalse(ticket.isCancelled());
    }

    @Test
    @DisplayName("TC03 - Ticket is cancelled successfully")
    void testCancelTicket() {
        Train train   = new Train("TN001", "Express");
        Ticket ticket = new Ticket("TKT002", "Chennai",
                "Bangalore", "P001", 650.0, train);
        ticket.cancelTicket();
        assertTrue(ticket.isCancelled());
    }

    @Test
    @DisplayName("TC04 - Clerk can issue a ticket")
    void testClerkIssuesTicket() {
        Ticket ticket = clerk.reserveTicket(
                "P001", "Chennai", "Bangalore", "TN001", 650.0
        );
        assertNotNull(ticket);
        assertEquals("Chennai", ticket.getStartingLocation());
    }

    @Test
    @DisplayName("TC05 - Passenger can purchase a ticket")
    void testPassengerPurchaseTicket() {
        Ticket ticket = passenger.purchaseTicket(
                "Chennai", "Bangalore", "TN001", 650.0
        );
        assertNotNull(ticket);
        assertFalse(ticket.isCancelled());
    }
}