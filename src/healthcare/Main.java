/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

package healthcare;

import healthcare.controller.*;
import healthcare.model.*;
import healthcare.util.CSVReader;
import healthcare.util.FilePaths;
import healthcare.view.MainFrame;

import javax.swing.*;
import java.util.List;

/**
 * Application entry point.
 * Loads CSV data and launches the GUI.
 * Author: Kevin
 */
public class Main {

    public static void main(String[] args) {

        // Controllers
        PatientController patientController = new PatientController();
        AppointmentController appointmentController = new AppointmentController();
        PrescriptionController prescriptionController = new PrescriptionController();
        ReferralController referralController = new ReferralController();

        /* =======================
           Load Patients
           ======================= */
        List<String[]> patientRows = CSVReader.readCSV(FilePaths.PATIENTS);
        for (String[] row : patientRows) {
            Patient p = new Patient(
                row[0],                             // patient_id
                row[1] + " " + row[2],              // name
                row[7],                             // email
                row[4],                             // nhs_number
                row[3],                             // date_of_birth
                row[6],                             // phone_number
                row[13]                             // gp_surgery_id
            );
            patientController.addPatient(p);
        }


        List<String[]> appointmentRows = CSVReader.readCSV(FilePaths.APPOINTMENTS);
        for (String[] row : appointmentRows) {
            Appointment a = new Appointment(
                row[0],     // appointment_id
                row[1],     // patient_id
                row[2],     // clinician_id
                row[4],     // appointment_date
                row[5],     // appointment_time
                row[8],     // status
                row[9]      // reason_for_visit
            );
            appointmentController.createAppointment(a);
        }

        List<String[]> prescriptionRows = CSVReader.readCSV(FilePaths.PRESCRIPTIONS);
        for (String[] row : prescriptionRows) {
            Prescription p = new Prescription(
                row[0],                 // prescription_id
                row[1],                 // patient_id
                row[2],                 // clinician_id
                row[5],                 // medication_name
                row[6],                 // dosage
                "Collected".equalsIgnoreCase(row[12]) // status
            );
            prescriptionController.createPrescription(p);
        }


        List<String[]> referralRows = CSVReader.readCSV(FilePaths.REFERRALS);
        for (String[] row : referralRows) {
            Referral r = new Referral(
                "REF-" + row[0],        // generated referral ID
                "",                     // patientId (not mandatory)
                row[0],                 // from clinician
                row[0],                 // to specialist
                row[4],                 // urgency_level
                row[6]                  // clinical_summary
            );
            referralController.createReferral(r);
        }

        SwingUtilities.invokeLater(() -> {
            MainFrame frame = new MainFrame();
            frame.setVisible(true);
        });
    }
}
