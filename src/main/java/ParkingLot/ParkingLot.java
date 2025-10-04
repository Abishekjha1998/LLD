package ParkingLot;

import ParkingLot.Ticket.Ticket;
import ParkingLot.Ticket.TicketResponseDTO;
import ParkingLot.Ticket.TicketService;
import ParkingLot.parking.Location;
import ParkingLot.parking.LocationName;
import ParkingLot.payment.PaymentMethod;
import ParkingLot.vehicle.Vehicle;
import ParkingLot.vehicle.VehicleType;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ParkingLot {
    public static void main(String[] args) {
        System.out.println("Enter how many parking lots do you have");
        Scanner sc= new Scanner(System.in);
        int numberOfLots = sc.nextInt();
        Location location = new Location(1234, LocationName.BELLANDUR, LocationName.BENGALURU.toString());
        TicketService ticketService = new TicketService(numberOfLots, location);
        Vehicle vehicle = new Vehicle(VehicleType.FOUR_WHEELER,"BR 19D 1600");
        Vehicle vehicle2 = new Vehicle(VehicleType.FOUR_WHEELER,"BR 19D 1600");
        Vehicle vehicle3 = new Vehicle(VehicleType.FOUR_WHEELER,"BR 19D 1600");
        Vehicle vehicle4 = new Vehicle(VehicleType.FOUR_WHEELER,"BR 19D 1600");
        Vehicle vehicle5 = new Vehicle(VehicleType.FOUR_WHEELER,"BR 19D 1600");
        List<TicketResponseDTO> ticketResponseDTOS = new ArrayList<>();
        ticketResponseDTOS.add(ticketService.createTicket(vehicle));
        ticketResponseDTOS.add(ticketService.createTicket(vehicle2));
        ticketResponseDTOS.add(ticketService.createTicket(vehicle3));
        ticketResponseDTOS.add(ticketService.createTicket(vehicle4));
        ticketResponseDTOS.add(ticketService.createTicket(vehicle5));
        for(TicketResponseDTO ticketResponseDTO : ticketResponseDTOS){
            String ticket = ticketResponseDTO.toString();
            System.out.println(ticket);
        }

        System.out.println("closing ticket ");
        for(int i=0;i<numberOfLots;i++){
            System.out.print("Enter vehicle number to close the ticket : ");
            String vehicleNumber = sc.nextLine();
            Ticket ticket =  ticketService.getVehicleParkingSlot(vehicleNumber);
            System.out.println(ticket.toString());
            ticketService.closeTicket(PaymentMethod.UPI,vehicleNumber);
        }
    }
}
