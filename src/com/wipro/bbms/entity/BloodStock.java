package com.wipro.bbms.entity;

public class BloodStock {
           private String bloodGroup;
           private int unitsAvailable;
           
           public BloodStock() {
        	   
           }
           public BloodStock(String bloodGroup, int unitsAvailable) {
               this.bloodGroup = bloodGroup;
               this.unitsAvailable = unitsAvailable;
           }
		public String getBloodGroup() {
			return bloodGroup;
		}
		public void setBloodGroup(String bloodGroup) {
			this.bloodGroup = bloodGroup;
		}
		public int getUnitsAvailable() {
			return unitsAvailable;
		}
		public void setUnitsAvailable(int unitsAvailable) {
			this.unitsAvailable = unitsAvailable;
		}
		@Override
		public String toString() {
			return "BloodStock [bloodGroup=" + bloodGroup + ", unitsAvailable=" + unitsAvailable + "]";
		}
           
           
}
