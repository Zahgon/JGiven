package com.tngtech.jgiven.examples.coffeemachine;

public class CoffeeMachine {

    static final int DEFAULT_COFFEE_PRICE = 2;

    public int price = DEFAULT_COFFEE_PRICE;

    public boolean on;

    public int coffeeCount;

    public int dollars;

    public int coffees;

    public String message;

    public boolean pressButton() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void insertOneEuroCoin(int dollars) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
