package fr.nsenave.cupcake;

public class Sugar extends CakeDecorator {
    public Sugar(Cake cake) {
        super(cake);
        this.decoratorName = "sugar";
        this.decoratorPrice = 0.3;
    }
}
