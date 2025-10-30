package fr.nsenave.cupcake;

public abstract class CakeDecorator implements Cake {
    private final Cake cake;
    String decoratorName;
    Double decoratorPrice;

    protected CakeDecorator(Cake cake) {
        this.cake = cake;
    }

    public String name() {
        return cake.name() + nameJunction() + decoratorName;
    }
    public Double price() {
        return cake.price() + decoratorPrice;
    }

    private String nameJunction() {
        if (cake instanceof CakeDecorator)
            return " and ";
        return " with ";
    }

}
