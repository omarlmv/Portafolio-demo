package com.portfolio.interfaces;

import java.util.List;

public class RebalancingResult {
    private final List<RebalancingOperation> operations;
    private final double totalTransactionValue;
    private final boolean balanced;

    public RebalancingResult(List<RebalancingOperation> operations, double totalTransactionValue, boolean balanced) {
        this.operations = operations;
        this.totalTransactionValue = totalTransactionValue;
        this.balanced = balanced;
    }

    public List<RebalancingOperation> getOperations() { return operations; }
    public double getTotalTransactionValue() { return totalTransactionValue; }
    public boolean isBalanced() { return balanced; }

    @Override
    public String toString() {
        return String.format("RebalancingResult{ops=%d, total=%.2f, balanced=%s}",
            operations == null ? 0 : operations.size(), totalTransactionValue, balanced);
    }
}

