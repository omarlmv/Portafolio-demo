package com.portfolio.models;

import com.portfolio.interfaces.Asset;

public class Stock implements Asset {
    private final String symbol;
    private double currentPrice;

    public Stock(String symbol, double price) {
        if (symbol == null || symbol.trim().isEmpty()) throw new IllegalArgumentException("symbol");
        if (price < 0) throw new IllegalArgumentException("price");
        this.symbol = symbol;
        this.currentPrice = price;
    }

    @Override public String getSymbol() { return symbol; }
    @Override public double getCurrentPrice() { return currentPrice; }
    @Override public void updatePrice(double newPrice) { this.currentPrice = newPrice; }
    @Override public double calculateValue(int quantity) { return currentPrice * quantity; }

    @Override public String toString() { return symbol + "@" + currentPrice; }
}

