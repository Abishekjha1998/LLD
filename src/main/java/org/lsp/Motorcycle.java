package org.lsp;

public class Motorcycle implements  Vehicle{

    @Override
    public int numberOfWheels() {
        return 2;
    }
    
    public Boolean hasEngine() {
        return true;
    }

    @Override
    public String vechcleName() {
        return "Motorcycle";
    }

}
