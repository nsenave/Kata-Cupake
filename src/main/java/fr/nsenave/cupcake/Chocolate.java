package fr.nsenave.cupcake;

public class Chocolate extends CakeDecorator {
    public Chocolate(Cake cake) {
        super(cake);
        this.decoratorName = "chocolate";
        this.decoratorPrice = 0.1;
    }
}
