
package com.yash.meditrack.util;

import java.io.*;
import java.util.*;
import com.yash.meditrack.constants.Constants;

public class DataStore {

    private static Map<String, List<?>> db = new HashMap<>();

    public static void init() {
        db.put("doctors", load(Constants.DOCTOR_DATA_FILE));
        db.put("patients", load(Constants.PATIENT_DATA_FILE));
        db.put("appointments", load(Constants.APPOINTMENT_DATA_FILE));
    }

    @SuppressWarnings("unchecked")
    private static <T> List<T> load(String file) {
        File f = new File(file);
        if (!f.exists()) return new ArrayList<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            return (List<T>) ois.readObject();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    public static <T> void save(String key, List<T> data, String file) {
        db.put(key, data);
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(data);
        } catch (Exception ignored) {}
    }

    @SuppressWarnings("unchecked")
    public static <T> List<T> get(String key) {
        return (List<T>) db.get(key);
    }
}
