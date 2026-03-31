package org.example;

public abstract class BaseDecorator implements Component {
    protected Component component;

    public BaseDecorator(Component component) {
        this.component = component;
    }

    @Override
    public Order execute() {
        return component.execute();
    }
}