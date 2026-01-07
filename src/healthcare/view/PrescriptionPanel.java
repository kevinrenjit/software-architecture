/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.view;

import healthcare.controller.PrescriptionController;
import healthcare.model.Prescription;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * GUI panel for managing prescriptions.
 * Author: Kevin
 */
public class PrescriptionPanel extends JPanel {

    private PrescriptionController controller;
    private DefaultTableModel tableModel;

    public PrescriptionPanel() {
        controller = new PrescriptionController();
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Patient ID", "Medication", "Dosage", "Collected"}, 0);
        JTable table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton addBtn = new JButton("Add Sample Prescription");
        JButton refreshBtn = new JButton("Refresh");

        addBtn.addActionListener(e -> {
            Prescription p = new Prescription(
                    "RX001", "P001", "C001",
                    "Amoxicillin", "500mg", false);
            controller.createPrescription(p);
        });

        refreshBtn.addActionListener(e -> refreshTable());

        JPanel buttons = new JPanel();
        buttons.add(addBtn);
        buttons.add(refreshBtn);

        add(buttons, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Prescription p : controller.getAllPrescriptions()) {
            tableModel.addRow(new Object[]{
                    p.getPrescriptionId(),
                    p.getPatientId(),
                    p.getMedication(),
                    p.getDosage(),
                    p.isCollected()
            });
        }
    }
}
