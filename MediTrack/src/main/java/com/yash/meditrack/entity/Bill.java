
package com.yash.meditrack.entity;

import java.io.Serializable;

public class Bill implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String appointmentId;
    private double consultationFee;
    private double medicineCost;
    private double taxPercent;

    public Bill(String id, String appointmentId, double consultationFee, double medicineCost, double taxPercent) {
        this.id = id;
        this.appointmentId = appointmentId;
        this.consultationFee = consultationFee;
        this.medicineCost = medicineCost;
        this.taxPercent = taxPercent;
    }

    public String getId() { return id; }
    public String getAppointmentId() { return appointmentId; }

    public double calculateTotal() {
        double subtotal = consultationFee + medicineCost;
        return subtotal + (subtotal * taxPercent / 100);
    }

    @Override
    public String toString() {
        return "[Bill] ID=" + id + ", Appointment=" + appointmentId +
                ", Total=" + calculateTotal();
    }
}
