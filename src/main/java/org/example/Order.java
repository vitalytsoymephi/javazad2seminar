package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Order {
    private String name;
    private int price;
    private final LocalDateTime time;

    public Order(String name, int price) {
        this.name = name;
        this.price = price;
        this.time = LocalDateTime.now();
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public void addToName(String text) {
        name += text;
    }

    public void addToPrice(int value) {
        price += value;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss");
        return time.format(formatter) + " | " + name + " | " + price + " септимов";
    }
}