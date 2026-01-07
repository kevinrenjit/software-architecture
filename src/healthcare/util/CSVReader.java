/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.util;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Utility class for reading CSV files.
 * Returns rows as String arrays.
 * Author: Kevin
 */
public class CSVReader {

    /**
     * Reads a CSV file and skips the header row.
     *
     * @param filePath path to CSV file
     * @return list of rows (each row as String[])
     */
    public static List<String[]> readCSV(String filePath) {
        List<String[]> rows = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;

            // Skip header line
            br.readLine();

            // Read remaining lines
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");
                rows.add(values);
            }

        } catch (IOException e) {
            System.err.println("Error reading CSV: " + filePath);
            e.printStackTrace();
        }

        return rows;
    }
}
