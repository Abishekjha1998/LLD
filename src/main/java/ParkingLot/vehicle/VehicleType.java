package ParkingLot.vehicle;

public enum VehicleType {
    TWO_WHEELER(1), FOUR_WHEELER(2);
    private int vehicleTypeId;
    VehicleType(int id){
        this.vehicleTypeId = id;
    }
    public int getVehicleTypeId() {
        return vehicleTypeId;
    }
}
