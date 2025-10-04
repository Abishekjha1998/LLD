package org.example;

public class BMW extends LuxuryCar {
    @Override
    public int wheelsDrive(CarTypeEnum name) {
        return switch (name) {
            case THAR, SAFARI -> name.getCode();
            default -> 2;
        };
    }

    @Override
    public boolean automatic(CarTypeEnum carTypeEnum) {
        return true;
    }

    public void printMethod(){
        System.out.println("print successfully");
    }
}
