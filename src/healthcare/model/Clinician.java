/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/**
 * Base class for clinicians (GPs, Nurses, Specialists).
 * Author: Kevin
 */
public class Clinician extends User {

    private String clinicianId;
    private String specialty;

    public Clinician(String userId, String name, String email,
                     String clinicianId, String specialty) {
        super(userId, name, email);
        this.clinicianId = clinicianId;
        this.specialty = specialty;
    }

    public String getClinicianId() {
        return clinicianId;
    }

    public String getSpecialty() {
        return specialty;
    }
}
