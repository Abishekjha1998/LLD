package org.lsp;

public class Cycle implements Vehicle{

    @Override
    public int numberOfWheels() {
        return 2;
    }

    @Override
    public Boolean hasEngine() {
        return false;
    }

    @Override
    public String vechcleName() {
        return "Cycle";
    }

}
