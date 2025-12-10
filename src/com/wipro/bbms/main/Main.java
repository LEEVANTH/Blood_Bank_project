package com.wipro.bbms.main;

import java.util.ArrayList;

import com.wipro.bbms.entity.BloodStock;
import com.wipro.bbms.entity.Donation;
import com.wipro.bbms.entity.Donar;
import com.wipro.bbms.service.BloodBankService;
import com.wipro.bbms.util.DonationException;
import com.wipro.bbms.util.InsufficientBlood;
import com.wipro.bbms.util.InvalidDonar;

public class Main {

    public static void main(String[] args) {

        ArrayList<Donar> donors = new ArrayList<>();
        donors.add(new Donar("D001", "Arun Kumar", 25, "A+", "9876543210"));
        donors.add(new Donar("D002", "Neha Singh", 30, "O-", "9123456780"));

        ArrayList<BloodStock> stock = new ArrayList<>();
        stock.add(new BloodStock("A+", 10));
        stock.add(new BloodStock("O-", 5));

        ArrayList<Donation> donations = new ArrayList<>();

        BloodBankService service = new BloodBankService(donors, stock, donations);

        try {
            Donation d = service.recordDonation("D001", 25, "2025-01-10", 2);
            System.out.println("Donation Recorded Successfully");
            System.out.println("Donation ID : " + d.getDonationId());

            System.out.println("\n--- Current Stock ---");
            service.printStock();

            System.out.println("\nIssuing 3 units of O-...");
            service.issueBlood("O-", 3);

            System.out.println("\n--- Updated Stock ---");
            service.printStock();

            System.out.println("\n--- Donation History for D001 ---");
            service.printDonationHistory("D001");

        } catch (InvalidDonar ide) {
            System.out.println(ide);
        } catch (DonationException de) {
            System.out.println(de);
        } catch (InsufficientBlood ib) {
            System.out.println(ib);
        } catch (Exception ex) {
            System.out.println("Unexpected error: " + ex);
        }
    }
}
