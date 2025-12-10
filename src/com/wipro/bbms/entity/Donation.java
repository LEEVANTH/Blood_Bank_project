package com.wipro.bbms.entity;

public class Donation {
	private String donationId;
    private String donorId;
    private String dateOfDonation;
    private int unitsDonated;
    
    public Donation(){
    	
    }
    public Donation(String donationId, String donorId, String dateOfDonation, int unitsDonated) {
        this.donationId = donationId;
        this.donorId = donorId;
        this.dateOfDonation = dateOfDonation;
        this.unitsDonated = unitsDonated;
    }
	public String getDonationId() {
		return donationId;
	}
	public void setDonationId(String donationId) {
		this.donationId = donationId;
	}
	public String getDonorId() {
		return donorId;
	}
	public void setDonorId(String donorId) {
		this.donorId = donorId;
	}
	public String getDateOfDonation() {
		return dateOfDonation;
	}
	public void setDateOfDonation(String dateOfDonation) {
		this.dateOfDonation = dateOfDonation;
	}
	public int getUnitsDonated() {
		return unitsDonated;
	}
	public void setUnitsDonated(int unitsDonated) {
		this.unitsDonated = unitsDonated;
	}
	@Override
	public String toString() {
		return "Donation [donationId=" + donationId + ", donorId=" + donorId + ", dateOfDonation=" + dateOfDonation
				+ ", unitsDonated=" + unitsDonated + "]";
	}
    
}
