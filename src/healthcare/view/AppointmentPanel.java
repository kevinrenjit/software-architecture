/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.view;

import healthcare.controller.AppointmentController;
import healthcare.model.Appointment;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * GUI panel for managing appointments.
 * Author: Kevin
 */
public class AppointmentPanel extends JPanel {

    private AppointmentController controller;
    private DefaultTableModel tableModel;

    public AppointmentPanel() {
        controller = new AppointmentController();
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Patient ID", "Clinician ID", "Date", "Time", "Status"}, 0);
        JTable table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton addBtn = new JButton("Add Sample Appointment");
        JButton refreshBtn = new JButton("Refresh");

        addBtn.addActionListener(e -> {
            Appointment a = new Appointment(
                    "A001", "P001", "C001",
                    "2026-01-10", "10:00", "Scheduled", "Checkup");
            controller.createAppointment(a);
        });

        refreshBtn.addActionListener(e -> refreshTable());

        JPanel buttons = new JPanel();
        buttons.add(addBtn);
        buttons.add(refreshBtn);

        add(buttons, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Appointment a : controller.getAllAppointments()) {
            tableModel.addRow(new Object[]{
                    a.getAppointmentId(),
                    a.getPatientId(),
                    a.getClinicianId(),
                    a.getDate(),
                    a.getTime(),
                    a.getStatus()
            });
        }
    }
}
