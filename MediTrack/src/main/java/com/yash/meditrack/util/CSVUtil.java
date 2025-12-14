
package com.yash.meditrack.util;

import java.io.*;
import java.util.*;

public class CSVUtil {

    public static List<String[]> readCSV(String file) {
        List<String[]> out = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null)
                out.add(line.split(","));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return out;
    }

    public static void writeCSV(String file, List<String[]> rows) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(file))) {
            for (String[] row : rows)
                pw.println(String.join(",", row));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
