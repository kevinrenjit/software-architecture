/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.util;

/**
 * Centralised file path definitions.
 * Keeps all CSV locations in one place.
 * Author: Kevin
 */
public class FilePaths {

    // Base data directory
    public static final String DATA_DIR = "src/healthcare/data/";

    public static final String PATIENTS = DATA_DIR + "patients.csv";
    public static final String CLINICIANS = DATA_DIR + "clinicians.csv";
    public static final String FACILITIES = DATA_DIR + "facilities.csv";
    public static final String APPOINTMENTS = DATA_DIR + "appointments.csv";
    public static final String PRESCRIPTIONS = DATA_DIR + "prescriptions.csv";
    public static final String REFERRALS = DATA_DIR + "referrals.csv";
    public static final String STAFF = DATA_DIR + "staff.csv";
}
