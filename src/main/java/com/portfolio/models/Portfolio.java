package com.portfolio.models;

import com.portfolio.interfaces.*;
import java.util.*;

public class Portfolio {
    private final PriceProvider priceProvider;
    private final RebalancingStrategy strategy;
    private final Map<String, Asset> assets = new HashMap<>();
    private final Map<String, Integer> holdings = new HashMap<>();
    private final Map<String, Double> targets = new HashMap<>();

    public Portfolio(PriceProvider priceProvider, RebalancingStrategy strategy) {
        this.priceProvider = priceProvider;
        this.strategy = strategy;
    }

    public void addAsset(Asset asset, int qty) {
        assets.put(asset.getSymbol(), asset);
        holdings.merge(asset.getSymbol(), qty, Integer::sum);
    }

    public void setTargetAllocation(String symbol, double percentage) {
        if (percentage < 0 || percentage > 1) throw new IllegalArgumentException("percentage");
        targets.put(symbol, percentage);
    }

    public Map<String, Double> getTargetAllocations() { return new HashMap<>(targets); }

    public double calculateTotalValue() {
        return assets.entrySet().stream()
            .mapToDouble(e -> e.getValue().calculateValue(holdings.getOrDefault(e.getKey(),0)))
            .sum();
    }

    public RebalancingResult calculateRebalancing() {
        double total = calculateTotalValue();
        return strategy.calculateRebalancing(new HashMap<>(holdings), new HashMap<>(targets), total);
    }

    public void updateAllPrices() {
        Asset[] arr = assets.values().toArray(new Asset[0]);
        priceProvider.updateAllPrices(arr);
    }

    public String getPortfolioSummary() {
        StringBuilder sb = new StringBuilder();
        double total = calculateTotalValue();
        sb.append("=== RESUMEN DEL PORTAFOLIO ===\n");
        sb.append(String.format("Valor Total: $%.2f\n\n", total));
        for (var e: assets.entrySet()) {
            String s = e.getKey();
            Asset a = e.getValue();
            int q = holdings.getOrDefault(s,0);
            sb.append(String.format("- %s: %d acciones @ $%.2f = $%.2f\n", s, q, a.getCurrentPrice(), a.calculateValue(q)));
        }
        return sb.toString();
    }
}

