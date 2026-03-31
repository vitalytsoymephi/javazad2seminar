package org.example;

public class BerriesDecorator extends BaseDecorator {

    public BerriesDecorator(Component component) {
        super(component);
    }

    @Override
    public Order execute() {
        Order order = super.execute();
        order.addToName(" + нежные ягоды");
        order.addToPrice(6);
        return order;
    }
}