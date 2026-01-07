/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/**
 * Represents a healthcare facility.
 * Author: Kevin
 */
public class Facility {

    private String facilityId;
    private String name;
    private String type;
    private String contactInfo;
    private int capacity;

    public Facility(String facilityId, String name, String type,
                    String contactInfo, int capacity) {
        this.facilityId = facilityId;
        this.name = name;
        this.type = type;
        this.contactInfo = contactInfo;
        this.capacity = capacity;
    }

    public String getFacilityId() {
        return facilityId;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public int getCapacity() {
        return capacity;
    }
}
