package ParkingLot.parking;

public class ParkingSlot {
    private final int parkingSlotId;
    private ParkingSlotStatus parkingSlotStatus;

    public ParkingSlot(int parkingSlotId, ParkingSlotStatus parkingSlotStatus){
        this.parkingSlotId = parkingSlotId;
        this.parkingSlotStatus = parkingSlotStatus;
    }

    public int getParkingSlotId() {
        return parkingSlotId;
    }

    public ParkingSlotStatus getParkingSlotStatus() {
        return parkingSlotStatus;
    }

    public void setParkingSlotStatus(ParkingSlotStatus parkingSlotStatus) {
        this.parkingSlotStatus = parkingSlotStatus;
    }
}
