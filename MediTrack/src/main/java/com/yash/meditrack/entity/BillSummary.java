
package com.yash.meditrack.entity;

import java.io.Serializable;

public final class BillSummary implements Serializable {
    private static final long serialSerialVersionUID = 1L;

    private final String billId;
    private final double subtotal;
    private final double taxAmount;
    private final double totalAmount;

    public BillSummary(String billId, double subtotal, double taxAmount, double totalAmount) {
        this.billId = billId;
        this.subtotal = subtotal;
        this.taxAmount = taxAmount;
        this.totalAmount = totalAmount;
    }

    public String getBillId() { return billId; }
    public double getSubtotal() { return subtotal; }
    public double getTaxAmount() { return taxAmount; }
    public double getTotalAmount() { return totalAmount; }

    @Override
    public String toString() {
        return "[BillSummary] BillID=" + billId +
                ", Subtotal=" + subtotal +
                ", Tax=" + taxAmount +
                ", Total=" + totalAmount;
    }
}
