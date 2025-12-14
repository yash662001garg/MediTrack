
package com.yash.meditrack.entity;

public class Doctor extends Person {
    private static final long serialVersionUID = 1L;

    private String specialization;

    public Doctor(String id, String name, int age, String phone, String specialization) {
        super(id, name, age, phone);
        this.specialization = specialization;
    }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    @Override
    public String toString() {
        return "[Doctor] " + super.toString() + ", Specialization=" + specialization;
    }
}
