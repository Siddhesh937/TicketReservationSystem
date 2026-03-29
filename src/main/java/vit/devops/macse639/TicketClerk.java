package vit.devops.macse639;
import java.util.*;
class TicketClerk {
    private String          name;
    private String          location;
    private RailwayDatabase database;
    private int             ticketCounter = 200;

    public TicketClerk(String name, String location, RailwayDatabase database) {
        this.name     = name;
        this.location = location;
        this.database = database;
    }

    public String reserveSeat(String passengerNo, String from,
                              String to, String trainId) {
        List<Train> available = database.searchTrains(from, to);
        boolean found = available.stream()
                .anyMatch(t -> t.getTrainId().equals(trainId));
        if (!found) return "Train " + trainId + " not available on route " + from + "->" + to;
        return "Seat reserved for " + passengerNo + " on Train " + trainId;
    }

    public Ticket reserveTicket(String passengerNo, String from,
                                String to, String trainId, double amount) {
        String ticketNo = "TKT" + (++ticketCounter);
        Train selected  = database.getAllTrains().stream()
                .filter(t -> t.getTrainId().equals(trainId))
                .findFirst()
                .orElse(database.getAllTrains().get(0));

        Ticket ticket = new Ticket(ticketNo, from, to, passengerNo, amount, selected);
        database.storeTicket(ticket);
        System.out.println("[Clerk: " + name + "] Issued -> " + ticket);
        return ticket;
    }

    public String cancelTicket(String ticketNo) {
        Ticket ticket = database.findTicket(ticketNo);
        if (ticket == null) return "Ticket " + ticketNo + " not found.";
        return ticket.cancelTicket();
    }

    public String receivePayment(String ticketNo, double amount) {
        Ticket ticket = database.findTicket(ticketNo);
        if (ticket == null) return "Invalid ticket number: " + ticketNo;
        return "Payment Rs." + amount + " received for " + ticketNo + " by Clerk " + name;
    }

    public String getName()     { return name; }
    public String getLocation() { return location; }

    @Override
    public String toString() {
        return "TicketClerk { Name: " + name + ", Location: " + location + " }";
    }
}

