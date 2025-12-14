
package com.yash.meditrack;

import com.yash.meditrack.util.DataStore;

public class Main {
    public static void main(String[] args) {
        System.out.println("===== MediTrack (Java 21) =====");
        DataStore.init();
        System.out.println("System initialized. Run TestRunner for manual tests.");
    }
}
