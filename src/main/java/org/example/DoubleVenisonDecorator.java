package org.example;

public class DoubleVenisonDecorator extends BaseDecorator {

    public DoubleVenisonDecorator(Component component) {
        super(component);
    }

    @Override
    public Order execute() {
        Order order = super.execute();
        order.addToName(" + двойная порция оленины");
        order.addToPrice(12);
        return order;
    }
}