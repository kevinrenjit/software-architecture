/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.view;

import healthcare.controller.PatientController;
import healthcare.model.Patient;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * GUI panel for managing patients.
 * Author: Kevin
 */
public class PatientPanel extends JPanel {

    private PatientController controller;
    private DefaultTableModel tableModel;

    public PatientPanel() {
        controller = new PatientController();
        setLayout(new BorderLayout());

        // Table setup
        tableModel = new DefaultTableModel(
                new String[]{"User ID", "Name", "NHS Number", "DOB", "GP Surgery"}, 0);
        JTable table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        // Button panel
        JButton addBtn = new JButton("Add Sample Patient");
        JButton refreshBtn = new JButton("Refresh");

        addBtn.addActionListener(e -> {
            // Sample data for demonstration
            Patient p = new Patient(
                    "P001", "John Doe", "john@nhs.uk",
                    "NHS12345", "1990-01-01",
                    "0712345678", "City GP");
            controller.addPatient(p);
        });

        refreshBtn.addActionListener(e -> refreshTable());

        JPanel buttons = new JPanel();
        buttons.add(addBtn);
        buttons.add(refreshBtn);

        add(buttons, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Patient p : controller.getAllPatients()) {
            tableModel.addRow(new Object[]{
                    p.getUserId(),
                    p.getName(),
                    p.getNhsNumber(),
                    p.getDateOfBirth(),
                    p.getGpSurgery()
            });
        }
    }
}
