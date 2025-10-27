package com.portfolio.interfaces;

import java.util.Map;

public interface RebalancingStrategy {
    RebalancingResult calculateRebalancing(Map<String,Integer> currentHoldings,
                                           Map<String,Double> targetAllocations,
                                           double totalValue);
}

