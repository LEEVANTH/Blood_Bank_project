package com.wipro.bbms.entity;

public class Donar {
     private String donorId;
     private String donorName;
     private int age;
     private String bloodGroup;
     private String contactNumber;

     public Donar() {
     }
     public Donar(String donorId, String donorName, int age, String bloodGroup, String contactNumber) {
    	 this.donorId = donorId;
         this.donorName = donorName;
         this.age = age;
         this.bloodGroup = bloodGroup;
         this.contactNumber = contactNumber;
     }
	public String getDonorId() {
		return donorId;
	}
	public void setDonorId(String donorId) {
		this.donorId = donorId;
	}
	public String getDonorName() {
		return donorName;
	}
	public void setDonorName(String donorName) {
		this.donorName = donorName;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getBloodGroup() {
		return bloodGroup;
	}
	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}
	public String getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(String contactNumber) {
		this.contactNumber = contactNumber;
	}
	@Override
	public String toString() {
		return "Donar [donorId=" + donorId + ", donorName=" + donorName + ", age=" + age + ", bloodGroup=" + bloodGroup
				+ ", contactNumber=" + contactNumber + "]";
	}
     
     
     
}
