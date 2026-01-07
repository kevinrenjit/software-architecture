/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/**
 * Specialist doctor subclass.
 * Author: Kevin
 */
public class Specialist extends Clinician {

    private String hospital;

    public Specialist(String userId, String name, String email,
                      String clinicianId, String specialty, String hospital) {
        super(userId, name, email, clinicianId, specialty);
        this.hospital = hospital;
    }

    public String getHospital() {
        return hospital;
    }
}
