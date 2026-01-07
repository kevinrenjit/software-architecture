/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

/**
 * Represents a referral between clinicians.
 * Author: Kevin
 */
public class Referral {

    private String referralId;
    private String patientId;
    private String fromClinician;
    private String toSpecialist;
    private String urgency;
    private String clinicalSummary;
    private String status;

    public Referral(String referralId, String patientId,
                    String fromClinician, String toSpecialist,
                    String urgency, String clinicalSummary) {
        this.referralId = referralId;
        this.patientId = patientId;
        this.fromClinician = fromClinician;
        this.toSpecialist = toSpecialist;
        this.urgency = urgency;
        this.clinicalSummary = clinicalSummary;
        this.status = "Pending";
    }

    public String getReferralId() {
        return referralId;
    }

    public String getPatientId() {
        return patientId;
    }

    public String getFromClinician() {
        return fromClinician;
    }

    public String getToSpecialist() {
        return toSpecialist;
    }

    public String getUrgency() {
        return urgency;
    }

    public String getClinicalSummary() {
        return clinicalSummary;
    }

    public String getStatus() {
        return status;
    }

    public void markCompleted() {
        this.status = "Completed";
    }
}
