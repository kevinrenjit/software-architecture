/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package healthcare.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Singleton manager for referrals.
 * Ensures only one referral manager exists.
 * Author: Kevin
 */
public class ReferralManager {

    private static ReferralManager instance;
    private List<Referral> referrals;

    // Private constructor prevents external instantiation
    private ReferralManager() {
        referrals = new ArrayList<>();
    }

    // Thread-safe singleton access
    public static synchronized ReferralManager getInstance() {
        if (instance == null) {
            instance = new ReferralManager();
        }
        return instance;
    }

    public void addReferral(Referral referral) {
        referrals.add(referral);
    }

    public List<Referral> getAllReferrals() {
        return referrals;
    }
}
