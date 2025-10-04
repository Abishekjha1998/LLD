package ParkingLot.parking;

import ParkingLot.Ticket.TicketStatus;
import ParkingLot.vehicle.VehicleType;

public class ParkingTicket {
    private final VehicleType vehicleType;
    private final int vehicleNumber;
    private TicketStatus ticketStatus;

    public ParkingTicket(VehicleType vehicleType, int vehicleNumber){
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.ticketStatus = TicketStatus.OPEN;
    }

    public int getVehicleNumber() {
        return vehicleNumber;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public TicketStatus getTicketStatus() {
        return ticketStatus;
    }

    public void setTicketStatus(TicketStatus ticketStatus) {
        this.ticketStatus = ticketStatus;
    }
}
