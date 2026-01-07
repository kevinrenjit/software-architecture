/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.view;

import javax.swing.*;

/**
 * Main application window.
 * Hosts all feature panels using tabs.
 * Author: Kevin
 */
public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Healthcare Management System");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Tabbed layout for major system features
        JTabbedPane tabs = new JTabbedPane();
        tabs.addTab("Patients", new PatientPanel());
        tabs.addTab("Appointments", new AppointmentPanel());
        tabs.addTab("Prescriptions", new PrescriptionPanel());
        tabs.addTab("Referrals", new ReferralPanel());

        add(tabs);
    }
}
