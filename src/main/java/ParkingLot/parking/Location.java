package ParkingLot.parking;

public class Location {
    private final int pinCode;
    private final String city;
    private final LocationName locationName;

    public Location(int pinCode, LocationName locationName, String city){
        this.pinCode = pinCode;
        this.locationName = locationName;
        this.city = city;
    }

    public int getPinCode() {
        return pinCode;
    }

    public LocationName getParkingAreaName() {
        return locationName;
    }

    public String getCity() {
        return city;
    }
}
