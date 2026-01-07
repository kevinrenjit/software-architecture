/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/**
 * Represents non-clinical staff.
 * Author: Kevin
 */
public class Staff extends User {

    private String role;
    private String department;

    public Staff(String userId, String name, String email,
                 String role, String department) {
        super(userId, name, email);
        this.role = role;
        this.department = department;
    }

    public String getRole() {
        return role;
    }

    public String getDepartment() {
        return department;
    }
}
