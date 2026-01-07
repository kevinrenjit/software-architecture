/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.view;

import healthcare.controller.ReferralController;
import healthcare.model.Referral;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/**
 * GUI panel for managing referrals.
 * Uses the ReferralManager Singleton via controller.
 * Author: Kevin
 */
public class ReferralPanel extends JPanel {

    private ReferralController controller;
    private DefaultTableModel tableModel;

    public ReferralPanel() {
        controller = new ReferralController();
        setLayout(new BorderLayout());

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Patient ID", "From", "To", "Urgency", "Status"}, 0);
        JTable table = new JTable(tableModel);

        add(new JScrollPane(table), BorderLayout.CENTER);

        JButton addBtn = new JButton("Create Sample Referral");
        JButton refreshBtn = new JButton("Refresh");

        addBtn.addActionListener(e -> {
            Referral r = new Referral(
                    "R001", "P001",
                    "GP001", "SPEC001",
                    "High", "Requires specialist review");
            controller.createReferral(r);
        });

        refreshBtn.addActionListener(e -> refreshTable());

        JPanel buttons = new JPanel();
        buttons.add(addBtn);
        buttons.add(refreshBtn);

        add(buttons, BorderLayout.SOUTH);
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Referral r : controller.getAllReferrals()) {
            tableModel.addRow(new Object[]{
                    r.getReferralId(),
                    r.getPatientId(),
                    r.getFromClinician(),
                    r.getToSpecialist(),
                    r.getUrgency(),
                    r.getStatus()
            });
        }
    }
}
