package com.airtribe.meditrack.util;

import java.io.*;
import java.util.*;

public class CSVUtil {

    public static void writeToCSV(String filePath, List<String> dataLines) {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter(filePath))) {

            for (String line : dataLines) {
                writer.write(line);
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error writing to CSV: " + e.getMessage());
        }
    }

    public static List<String> readFromCSV(String filePath) {

        List<String> lines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {
                lines.add(line);
            }

        } catch (IOException e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }

        return lines;
    }
}
