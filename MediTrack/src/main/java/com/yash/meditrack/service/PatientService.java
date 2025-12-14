
package com.yash.meditrack.service;

import com.yash.meditrack.entity.Patient;
import com.yash.meditrack.util.*;
import com.yash.meditrack.constants.Constants;
import java.util.*;

public class PatientService {

    private List<Patient> patients = DataStore.get("patients");

    public Patient addPatient(String name, int age, String phone, String history) {
        Validator.requireNonEmpty(name, "Name");
        Validator.requirePositive(age, "Age");

        Patient p = new Patient(IdGenerator.generateId(), name, age, phone, history);
        patients.add(p);
        DataStore.save("patients", patients, Constants.PATIENT_DATA_FILE);
        return p;
    }

    public List<Patient> getAllPatients() { return patients; }

    public Patient getPatientById(String id) {
        return patients.stream().filter(p -> p.getId().equals(id)).findFirst().orElse(null);
    }

    public List<Patient> search(String keyword) {
        return patients.stream()
                .filter(p -> p.getName().toLowerCase().contains(keyword.toLowerCase()))
                .toList();
    }
}
