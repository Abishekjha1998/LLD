package ParkingLot.vehicle;

public class Vehicle {
    private final VehicleType vehicleType;
    private final String vehicleNumber;

    public Vehicle(VehicleType vehicleType, String vehicleNumber){
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

}
