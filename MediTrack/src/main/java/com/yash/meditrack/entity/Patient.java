
package com.yash.meditrack.entity;

public class Patient extends Person {
    private static final long serialVersionUID = 1L;

    private String medicalHistory;

    public Patient(String id, String name, int age, String phone, String medicalHistory) {
        super(id, name, age, phone);
        this.medicalHistory = medicalHistory;
    }

    public String getMedicalHistory() { return medicalHistory; }

    public void setMedicalHistory(String medicalHistory) {
        this.medicalHistory = medicalHistory;
    }

    @Override
    public String toString() {
        return "[Patient] " + super.toString() + ", History=" + medicalHistory;
    }
}
