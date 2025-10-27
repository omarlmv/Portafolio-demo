package com.portfolio.interfaces;

public class RebalancingOperation {
    public enum OperationType { BUY, SELL, HOLD }
    private final String symbol;
    private final OperationType type;
    private final int currentQuantity;
    private final int targetQuantity;
    private final double transactionValue;
    private final String reason;

    public RebalancingOperation(String symbol, OperationType type, int currentQuantity,
                                int targetQuantity, double transactionValue, String reason) {
        this.symbol = symbol;
        this.type = type;
        this.currentQuantity = currentQuantity;
        this.targetQuantity = targetQuantity;
        this.transactionValue = transactionValue;
        this.reason = reason;
    }

    public String getSymbol() { return symbol; }
    public OperationType getType() { return type; }
    public int getCurrentQuantity() { return currentQuantity; }
    public int getTargetQuantity() { return targetQuantity; }
    public double getTransactionValue() { return transactionValue; }
    public String getReason() { return reason; }

    @Override
    public String toString() {
        return String.format("%s: %s %d -> %d (value: $%.2f) - %s",
            symbol, type, currentQuantity, targetQuantity, transactionValue, reason);
    }
}

