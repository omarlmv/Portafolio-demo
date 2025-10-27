package com.portfolio.app;

import com.portfolio.models.Stock;
import com.portfolio.models.Portfolio;
import com.portfolio.services.SimplePriceProvider;
import com.portfolio.strategies.PercentageBasedRebalancingStrategy;
import com.portfolio.interfaces.RebalancingResult;
import java.util.Map;
import java.util.HashMap;

public class Demo {
    public static void main(String[] args) {
        SimplePriceProvider priceProvider = new SimplePriceProvider();
        PercentageBasedRebalancingStrategy strat = new PercentageBasedRebalancingStrategy();
        Portfolio p = new Portfolio(priceProvider, strat);

        p.addAsset(new Stock("META",350.50), 100);
        p.addAsset(new Stock("AAPL",180.25), 200);
        p.setTargetAllocation("META",0.4);
        p.setTargetAllocation("AAPL",0.6);

        System.out.println(p.getPortfolioSummary());

        RebalancingResult res = p.calculateRebalancing();
        System.out.println(res);

        Map<String,Double> updates = new HashMap<>();
        updates.put("META",375.0);
        updates.put("AAPL",170.0);
        priceProvider.simulateMarketUpdate(updates);
        p.updateAllPrices();
        System.out.println(p.getPortfolioSummary());
    }
}
