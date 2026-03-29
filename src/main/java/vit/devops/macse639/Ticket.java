package vit.devops.macse639;

class Ticket {
    private String  ticketNo;
    private String  startingLocation;
    private String  destinationLocation;
    private String  passengerNo;
    private double  paymentAmount;
    private boolean cancelled;
    private Train   assignedTrain;

    public Ticket(String ticketNo, String startingLocation,
                  String destinationLocation, String passengerNo,
                  double paymentAmount, Train train) {
        this.ticketNo             = ticketNo;
        this.startingLocation     = startingLocation;
        this.destinationLocation  = destinationLocation;
        this.passengerNo          = passengerNo;
        this.paymentAmount        = paymentAmount;
        this.assignedTrain        = train;
        this.cancelled            = false;
    }

    public double getPaymentAmount() { return paymentAmount; }

    public String cancelTicket() {
        if (cancelled) {
            return "Ticket " + ticketNo + " is already cancelled.";
        }
        cancelled = true;
        return "Ticket " + ticketNo + " cancelled. Refund: Rs." + paymentAmount;
    }

    public boolean isCancelled()            { return cancelled; }
    public String  getTicketNo()            { return ticketNo; }
    public String  getStartingLocation()    { return startingLocation; }
    public String  getDestinationLocation() { return destinationLocation; }
    public String  getPassengerNo()         { return passengerNo; }
    public Train   getAssignedTrain()       { return assignedTrain; }

    @Override
    public String toString() {
        return "Ticket { No: " + ticketNo
                + ", From: "      + startingLocation
                + ", To: "        + destinationLocation
                + ", Passenger: " + passengerNo
                + ", Amount: Rs." + paymentAmount
                + ", Train: "     + assignedTrain.getTrainId()
                + ", Status: "    + (cancelled ? "Cancelled" : "Active") + " }";
    }
}
