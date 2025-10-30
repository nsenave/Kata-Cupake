package fr.nsenave.cupcake;

public class Nuts extends CakeDecorator {
    public Nuts(Cake cake) {
        super(cake);
        this.decoratorName = "nuts";
        this.decoratorPrice = 0.2;
    }
}
