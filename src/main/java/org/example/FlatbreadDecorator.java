package org.example;

public class FlatbreadDecorator extends BaseDecorator {

    public FlatbreadDecorator(Component component) {
        super(component);
    }

    @Override
    public Order execute() {
        Order order = super.execute();
        order.addToName(" + нордская лепёшка");
        order.addToPrice(7);
        return order;
    }
}