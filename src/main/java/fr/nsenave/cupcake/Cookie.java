package fr.nsenave.cupcake;

public class Cookie implements Cake {
    @Override
    public String name() {
        return "Cookie";
    }

    @Override
    public Double price() {
        return 2.0;
    }
}
