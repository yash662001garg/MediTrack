
package com.yash.meditrack.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Appointment implements Serializable {
    private static final long serialVersionUID = 1L;

    private String id;
    private String doctorId;
    private String patientId;
    private LocalDateTime appointmentTime;
    private String notes;

    public Appointment(String id, String doctorId, String patientId, LocalDateTime appointmentTime, String notes) {
        this.id = id;
        this.doctorId = doctorId;
        this.patientId = patientId;
        this.appointmentTime = appointmentTime;
        this.notes = notes;
    }

    public String getId() { return id; }
    public String getDoctorId() { return doctorId; }
    public String getPatientId() { return patientId; }
    public LocalDateTime getAppointmentTime() { return appointmentTime; }
    public String getNotes() { return notes; }

    public void setNotes(String notes) { this.notes = notes; }

    @Override
    public String toString() {
        return "[Appointment] ID=" + id + ", DoctorID=" + doctorId +
                ", PatientID=" + patientId + ", Time=" + appointmentTime +
                ", Notes=" + notes;
    }
}
