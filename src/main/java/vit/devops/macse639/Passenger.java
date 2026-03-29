package vit.devops.macse639;
import java.util.*;
class Passenger {
    private String          name;
    private int             age;
    private String          address;
    private String          passengerId;
    private RailwayDatabase database;
    private List<Ticket>    myTickets = new ArrayList<>();

    private static int idCounter = 1000;

    public Passenger(String name, int age, String address, RailwayDatabase database) {
        this.name        = name;
        this.age         = age;
        this.address     = address;
        this.database    = database;
        this.passengerId = "P" + (++idCounter);
    }

    public List<Train> searchTrains(String from, String to) {
        System.out.println("[" + name + "] Searching: " + from + " -> " + to);
        return database.searchTrains(from, to);
    }

    public void viewSchedule() {
        System.out.println("[" + name + "] Train Schedule:");
        database.getAllTrains().forEach(t -> System.out.println("  " + t));
    }

    public String reserveSeat(String from, String to, String trainId) {
        List<Train> available = database.searchTrains(from, to);
        boolean found = available.stream().anyMatch(t -> t.getTrainId().equals(trainId));
        if (!found) return "Train " + trainId + " is not available on this route.";
        return "Seat reserved on " + trainId + " for passenger " + passengerId;
    }

    public Ticket purchaseTicket(String from, String to, String trainId, double amount) {
        Train selected = database.getAllTrains().stream()
                .filter(t -> t.getTrainId().equals(trainId))
                .findFirst().orElse(null);
        if (selected == null) {
            System.out.println("Train " + trainId + " not found.");
            return null;
        }
        String ticketNo = "TKT" + (System.currentTimeMillis() % 10000);
        Ticket ticket   = new Ticket(ticketNo, from, to, passengerId, amount, selected);
        database.storeTicket(ticket);
        myTickets.add(ticket);
        System.out.println("[" + name + "] Purchased -> " + ticket);
        return ticket;
    }

    public String cancelTicket(String ticketNo) {
        for (Ticket t : myTickets) {
            if (t.getTicketNo().equals(ticketNo)) return t.cancelTicket();
        }
        return "Ticket " + ticketNo + " not found for passenger " + name;
    }

    public Payment makePayment(double amount) {
        Payment payment = new Payment(amount);
        System.out.println("[" + name + "] Payment -> " + payment);
        return payment;
    }

    public String getPassengerId()         { return passengerId; }
    public String getName()                { return name; }
    public int    getAge()                 { return age; }
    public String getAddress()             { return address; }
    public List<Ticket> getMyTickets()     { return myTickets; }

    @Override
    public String toString() {
        return "Passenger { ID: " + passengerId
                + ", Name: " + name
                + ", Age: "  + age
                + ", Addr: " + address + " }";
    }
}
