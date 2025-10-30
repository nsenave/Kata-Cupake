package fr.nsenave.cupcake;

public class Cupcake implements Cake {
    @Override
    public String name() {
        return "Cupcake";
    }

    @Override
    public Double price() {
        return 1.0;
    }
}
