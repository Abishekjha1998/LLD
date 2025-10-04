package org.example;

public abstract class LuxuryCar implements Car {
    private boolean isLuxuryCar(LuxuryCarEnum carName) {
        return switch (carName) {
            case BMW, AUDI, FORTUNER, MERCEDES -> true;
            default -> false;
        };
    }
}
