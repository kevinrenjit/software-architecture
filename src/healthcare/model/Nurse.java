/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/**
 * Nurse subclass of Clinician.
 * Author: Kevin
 */
public class Nurse extends Clinician {

    private String ward;

    public Nurse(String userId, String name, String email,
                 String clinicianId, String specialty, String ward) {
        super(userId, name, email, clinicianId, specialty);
        this.ward = ward;
    }

    public String getWard() {
        return ward;
    }
}
