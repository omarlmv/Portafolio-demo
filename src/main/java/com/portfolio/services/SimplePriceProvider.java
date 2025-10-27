package com.portfolio.services;

import com.portfolio.interfaces.*;
import java.util.*;

public class SimplePriceProvider implements PriceProvider {
    private final Map<String, Double> prices = new HashMap<>();

    public SimplePriceProvider() {
        prices.put("META",350.50);
        prices.put("AAPL",180.25);
        prices.put("GOOGL",140.75);
    }

    @Override
    public double getCurrentPrice(String symbol) {
        Double p = prices.get(symbol);
        if (p==null) throw new IllegalArgumentException("no price");
        return p;
    }

    @Override
    public void updateAllPrices(Asset[] assets) {
        for (Asset a: assets) {
            Double p = prices.get(a.getSymbol());
            if (p!=null) a.updatePrice(p);
        }
    }

    public void simulateMarketUpdate(Map<String,Double> updates) {
        prices.putAll(updates);
    }

    public Map<String,Double> getAllPrices() { return new HashMap<>(prices); }
}

