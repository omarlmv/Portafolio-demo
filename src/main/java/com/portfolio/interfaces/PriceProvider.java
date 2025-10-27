package com.portfolio.interfaces;

public interface PriceProvider {
    double getCurrentPrice(String symbol);
    void updateAllPrices(Asset[] assets);
}

