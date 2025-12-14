
package com.yash.meditrack.service;

import com.yash.meditrack.entity.Appointment;
import com.yash.meditrack.util.*;
import com.yash.meditrack.constants.Constants;
import java.time.LocalDateTime;
import java.util.*;

public class AppointmentService {

    private List<Appointment> appointments = DataStore.get("appointments");

    public Appointment bookAppointment(String doctorId, String patientId, String dateTime, String notes) {
        LocalDateTime dt = DateUtil.parseDateTime(dateTime);

        Appointment a = new Appointment(IdGenerator.generateId(), doctorId, patientId, dt, notes);
        appointments.add(a);
        DataStore.save("appointments", appointments, Constants.APPOINTMENT_DATA_FILE);
        return a;
    }

    public Appointment getAppointmentById(String id) {
        return appointments.stream().filter(a -> a.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Appointment> getAppointmentsByDoctor(String docId) {
        return appointments.stream()
                .filter(a -> a.getDoctorId().equals(docId))
                .toList();
    }

    public List<Appointment> getAppointmentsByPatient(String patId) {
        return appointments.stream()
                .filter(a -> a.getPatientId().equals(patId))
                .toList();
    }

    public List<Appointment> getAllAppointments() { return appointments; }
}
