
package com.yash.meditrack.test;

import com.yash.meditrack.service.*;
import com.yash.meditrack.entity.*;
import com.yash.meditrack.util.DataStore;

public class TestRunner {

    public static void main(String[] args) {

        System.out.println("=== Running MediTrack Manual Tests ===");

        DataStore.init();

        DoctorService doctorService = new DoctorService();
        PatientService patientService = new PatientService();
        AppointmentService appointmentService = new AppointmentService();

        // Add Doctors
        Doctor d1 = doctorService.addDoctor("Dr. John", 45, "9876543210", "Cardiology");
        Doctor d2 = doctorService.addDoctor("Dr. Emily", 38, "9876501234", "Dermatology");

        // Add Patients
        Patient p1 = patientService.addPatient("Alice", 30, "9991112222", "Allergies");
        Patient p2 = patientService.addPatient("Bob", 25, "8882223333", "Asthma");

        // Book Appointments
        appointmentService.bookAppointment(d1.getId(), p1.getId(), "25-01-2025 11:00", "Routine checkup");
        appointmentService.bookAppointment(d2.getId(), p2.getId(), "26-01-2025 14:00", "Skin rash");

        // Display Data
        System.out.println("\nDoctors:");
        doctorService.getAllDoctors().forEach(System.out::println);

        System.out.println("\nPatients:");
        patientService.getAllPatients().forEach(System.out::println);

        System.out.println("\nAppointments:");
        appointmentService.getAllAppointments().forEach(System.out::println);

        System.out.println("\n=== TestRunner Completed ===");
    }
}
