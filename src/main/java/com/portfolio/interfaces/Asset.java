package com.portfolio.interfaces;

public interface Asset {
    String getSymbol();
    double getCurrentPrice();
    void updatePrice(double newPrice);
    double calculateValue(int quantity);
}

