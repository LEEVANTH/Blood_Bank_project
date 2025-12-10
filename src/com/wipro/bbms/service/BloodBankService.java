package com.wipro.bbms.service;

import java.util.ArrayList;
import com.wipro.bbms.entity.BloodStock;
import com.wipro.bbms.entity.Donation;
import com.wipro.bbms.entity.Donar;
import com.wipro.bbms.util.DonationException;
import com.wipro.bbms.util.InsufficientBlood;
import com.wipro.bbms.util.InvalidDonar;

public class BloodBankService {

    private ArrayList<Donar> donors;
    private ArrayList<BloodStock> stock;
    private ArrayList<Donation> donations;

    public BloodBankService(ArrayList<Donar> donors, ArrayList<BloodStock> stock, ArrayList<Donation> donations) {
        this.donors = donors;
        this.stock = stock;
        this.donations = donations;
    }

    public boolean validateDonor(String donorId) throws InvalidDonar {
        for (Donar d : donors) {
            if (d.getDonorId().equalsIgnoreCase(donorId)) {
                return true;
            }
        }
        throw new InvalidDonar("Donor ID not found: " + donorId);
    }

    public boolean checkDonorEligibility(int age) throws DonationException {
        if (age < 18) {
            throw new DonationException("Donor age is less than 18");
        }
        return true;
    }

    private String generateDonationId() {
        int n = donations.size() + 1;
        return "DON" + n;
    }

    private Donar getDonor(String donorId) {
        for (Donar d : donors) {
            if (d.getDonorId().equalsIgnoreCase(donorId)) {
                return d;
            }
        }
        return null;
    }

    private BloodStock getStock(String bg) {
        for (BloodStock bs : stock) {
            if (bs.getBloodGroup().equalsIgnoreCase(bg)) {
                return bs;
            }
        }
        return null;
    }

    public Donation recordDonation(String donorId, int age, String date, int units) throws Exception {
        validateDonor(donorId);
        checkDonorEligibility(age);

        Donar d = getDonor(donorId);
        BloodStock bs = getStock(d.getBloodGroup());

        if (bs == null) {
            bs = new BloodStock(d.getBloodGroup(), 0);
            stock.add(bs);
        }

        bs.setUnitsAvailable(bs.getUnitsAvailable() + units);

        String id = generateDonationId();
        Donation don = new Donation(id, donorId, date, units);
        donations.add(don);

        return don;
    }

    public void issueBlood(String bg, int units) throws InsufficientBlood {
        BloodStock bs = getStock(bg);

        if (bs == null) {
            throw new InsufficientBlood("No stock found for: " + bg);
        }

        if (bs.getUnitsAvailable() < units) {
            throw new InsufficientBlood("Available: " + bs.getUnitsAvailable() + ", Requested: " + units);
        }

        bs.setUnitsAvailable(bs.getUnitsAvailable() - units);
    }

    public void printStock() {
        for (BloodStock bs : stock) {
            System.out.println(bs.getBloodGroup() + " -> " + bs.getUnitsAvailable() + " units");
        }
    }

    public void printDonationHistory(String donorId) {
        boolean found = false;

        for (Donation d : donations) {
            if (d.getDonorId().equalsIgnoreCase(donorId)) {
                System.out.println(d);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No donation history for: " + donorId);
        }
    }
}
