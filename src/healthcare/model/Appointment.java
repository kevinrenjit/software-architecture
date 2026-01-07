/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/**
 * Represents a patient appointment.
 * Author: Kevin
 */
public class Appointment {

    private String appointmentId;
    private String patientId;
    private String clinicianId;
    private String date;
    private String time;
    private String status;
    private String reason;

    public Appointment(String appointmentId, String patientId,
                       String clinicianId, String date,
                       String time, String status, String reason) {
        this.appointmentId = appointmentId;
        this.patientId = patientId;
        this.clinicianId = clinicianId;
        this.date = date;
        this.time = time;
        this.status = status;
        this.reason = reason;
    }

    public String getAppointmentId() {
        return appointmentId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getClinicianId() {
        return clinicianId;
    }

    public String getDate() {
        return date;
    }

    public String getTime() {
        return time;
    }

    public String getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }

    public void cancel() {
        this.status = "Cancelled";
    }
}
