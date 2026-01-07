/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.controller;

import healthcare.model.Referral;
import healthcare.model.ReferralManager;

import java.util.List;

/**
 * Controller responsible for referral processing.
 * Delegates storage and management to the ReferralManager Singleton.
 * Author: Kevin
 */
public class ReferralController {

    private ReferralManager referralManager;

    public ReferralController() {
        // Obtain the singleton instance
        referralManager = ReferralManager.getInstance();
    }

    // Create and register a new referral
    public void createReferral(Referral referral) {
        referralManager.addReferral(referral);
    }

    // Retrieve all referrals
    public List<Referral> getAllReferrals() {
        return referralManager.getAllReferrals();
    }
}
