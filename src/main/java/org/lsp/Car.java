package org.lsp;

public class Car implements Vehicle {

    @Override
    public int numberOfWheels() {
        return 4;
    }

    @Override
    public Boolean hasEngine(){
        return true;
    }

    @Override
    public String vechcleName() {
        return "Car";
    }
}
