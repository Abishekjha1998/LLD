package org.example;

public enum CarTypeEnum {
    THAR(4, "FOUR"),
    SAFARI(2, "TWO");
    private int code;
    private String numberOfWheelDrive;

    CarTypeEnum(int code, String numberOfWheelDrive) {
        this.code = code;
        this.numberOfWheelDrive = numberOfWheelDrive;
    }

    public int getCode() {
        return code;
    }

    public String getNumberOfWheelDrive() {
        return numberOfWheelDrive;
    }
}
