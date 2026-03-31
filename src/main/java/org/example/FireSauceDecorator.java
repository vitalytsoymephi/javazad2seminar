package org.example;

public class FireSauceDecorator extends BaseDecorator {

    public FireSauceDecorator(Component component) {
        super(component);
    }

    @Override
    public Order execute() {
        Order order = super.execute();
        order.addToName(" + огненный соус");
        order.addToPrice(8);
        return order;
    }
}