/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.controller;

import healthcare.model.Patient;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller responsible for managing patient-related actions.
 * Acts as the intermediary between View and Model.
 * Author: Kevin
 */
public class PatientController {

    // In-memory list of patients (loaded from CSV in util layer)
    private List<Patient> patients;

    public PatientController() {
        patients = new ArrayList<>();
    }

    // Add a new patient
    public void addPatient(Patient patient) {
        patients.add(patient);
    }

    // Remove a patient by user ID
    public void removePatient(String userId) {
        patients.removeIf(p -> p.getUserId().equals(userId));
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return patients;
    }

    // Find a patient by NHS number
    public Patient findPatientByNhs(String nhsNumber) {
        for (Patient p : patients) {
            if (p.getNhsNumber().equals(nhsNumber)) {
                return p;
            }
        }
        return null;
    }
}
