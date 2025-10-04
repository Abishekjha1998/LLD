package ParkingLot.Ticket;

import ParkingLot.parking.ParkingSlot;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class Ticket {
    private final ParkingSlot parkingSlot;
    private final LocalDateTime arrivalTime;
    private LocalDateTime departureTime;
    private final int entryGate;
    private int exitGate;
    private TicketStatus ticketStatus;

    public Ticket(ParkingSlot parkingSlot, int entryGate, TicketStatus ticketStatus) {
        this.parkingSlot = parkingSlot;
        this.entryGate = entryGate;
        this.ticketStatus = ticketStatus;
        this.arrivalTime = LocalDateTime.now();
        this.departureTime = null;
    }

    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    // Close the ticket when vehicle exits
    public void closeTicket() {
        this.departureTime = LocalDateTime.now();
    }

    public ParkingSlot getParkingSlot() {
        return parkingSlot;
    }

    public long getDurationMinutes() {
        if (departureTime == null) {
            return ChronoUnit.MINUTES.between(arrivalTime, LocalDateTime.now());
        }
        return ChronoUnit.MINUTES.between(arrivalTime, departureTime);
    }

    public int getEntryGate() {
        return entryGate;
    }

    public void setExitGate(int exitGate) {
        this.exitGate = exitGate;
    }

    public int getExitGate() {
        return exitGate;
    }

    public TicketStatus getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(TicketStatus ticketStatus) {
        this.ticketStatus = ticketStatus;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "parkingSlot=" + parkingSlot +
                ", arrivalTime=" + arrivalTime +
                ", departureTime=" + departureTime +
                ", entryGate=" + entryGate +
                ", exitGate=" + exitGate +
                ", ticketStatus=" + ticketStatus +
                '}';
    }
}
