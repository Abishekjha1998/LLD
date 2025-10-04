package ParkingLot.Ticket;


import ParkingLot.vehicle.VehicleType;
import ParkingLot.parking.Location;
import ParkingLot.parking.LocationName;
import ParkingLot.parking.ParkingSlot;
import ParkingLot.parking.ParkingSlotStatus;
import ParkingLot.vehicle.Vehicle;
import ParkingLot.payment.*;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.*;

public class TicketService {
    private final List<ParkingSlot> parkingSlots;
    private final int numberOfSlot;
    private Map<String, Ticket> vehicleNumberToTicketMap;
    private Map<String,VehicleType> vehilceNumberVehicleTypeMap;
    private final Location location;
    private Ticket ticket;

    public TicketService(int numberOfSlot, Location location) {
        this.numberOfSlot = numberOfSlot;
        this.parkingSlots = new ArrayList<>(numberOfSlot);
        this.location = location;
        this.ticket = null;
        this.vehicleNumberToTicketMap = new HashMap<>();
        this.vehilceNumberVehicleTypeMap = new HashMap<>();
        for (int i = 0; i < numberOfSlot; i++) {
            this.parkingSlots.add(new ParkingSlot(i, ParkingSlotStatus.AVAILABLE));
        }
    }

    // create the ticket and return the slot number
    public TicketResponseDTO createTicket(Vehicle vehicle) {
        // check active slot
        if (vehicleNumberToTicketMap.size() == numberOfSlot) {
            throw new RuntimeException("All the slots are occupied ");
        }
        TicketResponseDTO ticketResponseDTO = new TicketResponseDTO();
        // if slot available assign the slot to the vehicle
        for (ParkingSlot slot : parkingSlots) {
            if (slot.getParkingSlotStatus() == ParkingSlotStatus.AVAILABLE) {
                //validate if vehicle slot already allotted
                if (vehicleNumberToTicketMap.containsKey(vehicle.getVehicleNumber())) {
                    throw new RuntimeException("This vehicle is already mapped inside parking area");
                }
                slot.setParkingSlotStatus(ParkingSlotStatus.OCCUPIED);
                this.ticket = new Ticket(slot, 1, TicketStatus.OPEN);
                vehicleNumberToTicketMap.put(vehicle.getVehicleNumber(), ticket);
                vehilceNumberVehicleTypeMap.put(vehicle.getVehicleNumber(), vehicle.getVehicleType());
                ticketResponseDTO.setAmount(this.calculateParkingPrice(location.getParkingAreaName(), vehicle.getVehicleType(), ticket));
                ticketResponseDTO.setSlotId(slot.getParkingSlotId());
                ticketResponseDTO.setMessage("This amount is only valid for 1hr post that you will get extra charge");
                System.out.println("Successfully ticket created for vehicle number : " + vehicle.getVehicleNumber() + " slot is :" + slot.getParkingSlotId());
                return ticketResponseDTO;
            }
        }

        throw new RuntimeException("No available slot found (unexpected state)");
    }

    private Double calculateParkingPrice(LocationName locationName, VehicleType vehicleType, Ticket ticket) {
        double basePrice = 0.0;

        // get base price depending on area and vehicle
        if (vehicleType.equals(VehicleType.FOUR_WHEELER)) {
            basePrice = switch (locationName) {
                case BELLANDUR -> PricingConfig.BELLANDUR_CAR_PARKING_PRICE;
                case DELHI -> PricingConfig.DELHI_CAR_PRAKING_PRICE;
                case KORAMANGLA -> PricingConfig.KORAMANGLA_CAR_PARKING_PRICE;
                case BENGALURU -> PricingConfig.BENGALURU_CAR_PARKING_PRICE;
            };
        } else if (vehicleType.equals(VehicleType.TWO_WHEELER)) {
            basePrice = switch (locationName) {
                case BELLANDUR -> PricingConfig.BELLANDUR_BIKE_PARKING_PRICE;
                case DELHI -> PricingConfig.DELHI_BIKE_PARKING_PRICE;
                case KORAMANGLA -> PricingConfig.KORAMANGLA_BIKE_PARKING_PRICE;
                case BENGALURU -> PricingConfig.BENGALURU_BIKE_PARKING_PRICE;
            };
        }
        return  basePrice;
    }


    public Double calculateFinalAmount(LocationName locationName, VehicleType vehicleType, Ticket ticket) {
        double basePrice = calculateParkingPrice(locationName, vehicleType, ticket);

        // get base price depending on area and vehicle
        if (vehicleType.equals(VehicleType.FOUR_WHEELER)) {
            basePrice = switch (locationName) {
                case BELLANDUR -> PricingConfig.BELLANDUR_CAR_PARKING_PRICE;
                case DELHI -> PricingConfig.DELHI_CAR_PRAKING_PRICE;
                case KORAMANGLA -> PricingConfig.KORAMANGLA_CAR_PARKING_PRICE;
                case BENGALURU -> PricingConfig.BENGALURU_CAR_PARKING_PRICE;
            };
        } else if (vehicleType.equals(VehicleType.TWO_WHEELER)) {
            basePrice = switch (locationName) {
                case BELLANDUR -> PricingConfig.BELLANDUR_BIKE_PARKING_PRICE;
                case DELHI -> PricingConfig.DELHI_BIKE_PARKING_PRICE;
                case KORAMANGLA -> PricingConfig.KORAMANGLA_BIKE_PARKING_PRICE;
                case BENGALURU -> PricingConfig.BENGALURU_BIKE_PARKING_PRICE;
            };
        }

        // Calculate overcharge
        double overcharge = 0.0;
        if (LocalDateTime.now().isAfter(ticket.getDepartureTime())) {
            Duration extraTime = Duration.between(ticket.getDepartureTime(), LocalDateTime.now());
            long extraMinutes = extraTime.toHours();

            overcharge = extraMinutes * 10;
        }

        // Step 3: Return total amount
        return basePrice + overcharge;
    }

    public TicketStatus closeTicket(PaymentMethod paymentMethod, String vehicleNumber) {
        if(!vehilceNumberVehicleTypeMap.containsKey(vehicleNumber) || !vehicleNumberToTicketMap.containsKey(vehicleNumber)){
            throw new RuntimeException("No vehicle record found");
        }
        Ticket ticket = vehicleNumberToTicketMap.get(vehicleNumber);
        if (ticket == null) throw new RuntimeException("Ticket not found for vehicle Number: " + vehicleNumber);
        double amount = this.calculateFinalAmount(this.location.getParkingAreaName(),
                this.vehilceNumberVehicleTypeMap.get(vehicleNumber), ticket );
        Payment payment = PaymentStrategy.paymentMethod(paymentMethod);
        payment.validatePayment(amount);
        PaymentStatus paymentStatus = payment.initiatePayment(amount);
        if (paymentStatus.equals(PaymentStatus.SUCCESS)) {
            this.ticket.closeTicket();
            this.ticket.setTicketStatus(TicketStatus.CLOSED);
            vehicleNumberToTicketMap.remove(vehicleNumber);
            return TicketStatus.CLOSED;
        }
        throw new RuntimeException("Exception occurred while closing the ticket");
    }

    public Ticket getVehicleParkingSlot(String vehicleNumber) {
        if (!this.vehicleNumberToTicketMap.containsKey(vehicleNumber)) {
            throw new RuntimeException("This vehicle number : " + vehicleNumber + " not parked with us");
        }
        return this.vehicleNumberToTicketMap.get(vehicleNumber);
    }
}
