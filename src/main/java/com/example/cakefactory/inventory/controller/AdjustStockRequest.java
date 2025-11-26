package com.example.cakefactory.inventory.controller;

import java.math.BigDecimal;

public class AdjustStockRequest {

    private BigDecimal amount;  // + или -
    private String reason;
    private Long orderId;       // опционально

    public AdjustStockRequest() {
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }
}
