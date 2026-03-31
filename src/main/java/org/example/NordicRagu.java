package org.example;

public class NordicRagu implements Component {

    @Override
    public Order execute() {
        return new Order("Нордское рагу", 50);
    }
}