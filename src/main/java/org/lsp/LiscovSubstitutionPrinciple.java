package org.lsp;

public class LiscovSubstitutionPrinciple{
    public static void main(String[] args) {
        Vehicle[] vehicle = {new Car(),new Motorcycle(),new Cycle()};
        for( Vehicle v: vehicle){
            System.out.println(v.vechcleName()+" has engine : "+ v.hasEngine()+" number of wheels "+v.numberOfWheels());
        }

    }
}

 