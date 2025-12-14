
package com.yash.meditrack.service;

import com.yash.meditrack.entity.Doctor;
import com.yash.meditrack.util.*;
import com.yash.meditrack.constants.Constants;
import java.util.*;

public class DoctorService {

    private List<Doctor> doctors = DataStore.get("doctors");

    public Doctor addDoctor(String name, int age, String phone, String specialization) {
        Validator.requireNonEmpty(name, "Name");
        Validator.requirePositive(age, "Age");

        Doctor d = new Doctor(IdGenerator.generateId(), name, age, phone, specialization);
        doctors.add(d);
        DataStore.save("doctors", doctors, Constants.DOCTOR_DATA_FILE);
        return d;
    }

    public List<Doctor> getAllDoctors() { return doctors; }

    public Doctor getDoctorById(String id) {
        return doctors.stream().filter(d -> d.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Doctor> search(String keyword) {
        return doctors.stream()
                .filter(d -> d.getName().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}
