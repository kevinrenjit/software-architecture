/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/**
 * Represents a patient in the healthcare system.
 * Author: Kevin
 */
public class Patient extends User {

    private String nhsNumber;
    private String dateOfBirth;
    private String contactNumber;
    private String gpSurgery;

    public Patient(String userId, String name, String email,
                   String nhsNumber, String dateOfBirth,
                   String contactNumber, String gpSurgery) {
        super(userId, name, email);
        this.nhsNumber = nhsNumber;
        this.dateOfBirth = dateOfBirth;
        this.contactNumber = contactNumber;
        this.gpSurgery = gpSurgery;
    }

    public String getNhsNumber() {
        return nhsNumber;
    }

    public String getDateOfBirth() {
        return dateOfBirth;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public String getGpSurgery() {
        return gpSurgery;
    }
}
