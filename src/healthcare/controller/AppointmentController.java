/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.controller;

import healthcare.model.Appointment;

import java.util.ArrayList;
import java.util.List;

/**
 * Controller responsible for appointment management.
 * Handles creation, cancellation, and retrieval.
 * Author: Kevin
 */
public class AppointmentController {

    private List<Appointment> appointments;

    public AppointmentController() {
        appointments = new ArrayList<>();
    }

    // Create a new appointment
    public void createAppointment(Appointment appointment) {
        appointments.add(appointment);
    }

    // Cancel an existing appointment
    public void cancelAppointment(String appointmentId) {
        for (Appointment a : appointments) {
            if (a.getAppointmentId().equals(appointmentId)) {
                a.cancel();
                break;
            }
        }
    }

    // Get all appointments
    public List<Appointment> getAllAppointments() {
        return appointments;
    }

    // Get appointments for a specific patient
    public List<Appointment> getAppointmentsForPatient(String patientId) {
        List<Appointment> result = new ArrayList<>();
        for (Appointment a : appointments) {
            if (a.getPatientId().equals(patientId)) {
                result.add(a);
            }
        }
        return result;
    }
}
