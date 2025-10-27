package com.portfolio.strategies;

import com.portfolio.interfaces.*;
import java.util.*;

public class PercentageBasedRebalancingStrategy implements RebalancingStrategy {
    private static final double TOL = 0.01;

    @Override
    public RebalancingResult calculateRebalancing(Map<String,Integer> currentHoldings, Map<String,Double> targetAllocations, double totalValue) {
        List<RebalancingOperation> ops = new ArrayList<>();
        double totalTx = 0.0;
        boolean balanced = true;
        for (var e: targetAllocations.entrySet()) {
            String sym = e.getKey();
            double targetPct = e.getValue();
            int curQty = currentHoldings.getOrDefault(sym,0);
            double targetVal = totalValue * targetPct;
            double curVal = curQty * 100.0; // simplificación
            double diff = targetVal - curVal;
            int tgtQty = (int)Math.round(targetVal / 100.0);
            RebalancingOperation.OperationType type = diff > TOL ? RebalancingOperation.OperationType.BUY : (diff < -TOL ? RebalancingOperation.OperationType.SELL : RebalancingOperation.OperationType.HOLD);
            ops.add(new RebalancingOperation(sym, type, curQty, tgtQty, Math.abs(diff), "calculated"));
            totalTx += Math.abs(diff);
            if (Math.abs(diff) > TOL) balanced = false;
        }
        return new RebalancingResult(ops, totalTx, balanced);
    }
}

