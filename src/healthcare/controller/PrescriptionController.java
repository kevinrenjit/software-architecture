/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.controller;

import healthcare.model.Prescription;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller responsible for prescription-related operations.
 * Simulates prescription creation and collection.
 * Author: Kevin
 */
public class PrescriptionController {

    private List<Prescription> prescriptions;

    public PrescriptionController() {
        prescriptions = new ArrayList<>();
    }

    // Create a new prescription
    public void createPrescription(Prescription prescription) {
        prescriptions.add(prescription);
    }

    // Mark prescription as collected
    public void markAsCollected(String prescriptionId) {
        for (Prescription p : prescriptions) {
            if (p.getPrescriptionId().equals(prescriptionId)) {
                p.markCollected();
                break;
            }
        }
    }

    // Retrieve all prescriptions
    public List<Prescription> getAllPrescriptions() {
        return prescriptions;
    }

    // Retrieve prescriptions for a specific patient
    public List<Prescription> getPrescriptionsForPatient(String patientId) {
        List<Prescription> result = new ArrayList<>();
        for (Prescription p : prescriptions) {
            if (p.getPatientId().equals(patientId)) {
                result.add(p);
            }
        }
        return result;
    }
}
