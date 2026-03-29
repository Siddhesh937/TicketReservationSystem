package vit.devops.macse639;
import java.util.*;

class RailwayDatabase {
    private String id;
    private String response;

    private List<Train>  trains  = new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();

    public RailwayDatabase(String id) {
        this.id       = id;
        this.response = "OK";
        seedTrains();
    }

    private void seedTrains() {
        trains.add(new Train("TN001", "Express"));
        trains.add(new Train("TN002", "Superfast"));
        trains.add(new Train("TN003", "Mail"));
        trains.add(new Train("TN004", "Intercity"));
    }

    public List<Train> getAllTrains() { return trains; }

    public List<Train> searchTrains(String from, String to) {
        System.out.println("[DB] Searching trains: " + from + " -> " + to);
        response = "Found " + trains.size() + " trains";
        return trains;
    }

    public void storeTicket(Ticket ticket) {
        tickets.add(ticket);
        response = "Ticket " + ticket.getTicketNo() + " stored.";
    }

    public Ticket findTicket(String ticketNo) {
        for (Ticket t : tickets) {
            if (t.getTicketNo().equals(ticketNo)) return t;
        }
        return null;
    }

    public List<Ticket> getAllTickets() { return tickets; }
    public String getId()              { return id; }
    public String getResponse()        { return response; }

    @Override
    public String toString() {
        return "RailwayDatabase { ID: " + id + ", Response: " + response + " }";
    }
}