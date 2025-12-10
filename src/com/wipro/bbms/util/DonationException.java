package com.wipro.bbms.util;

public class DonationException extends Exception {
           public DonationException() {
        	   super("Invalid donation ");
           }
           public DonationException(String msg) {
        	   super(msg);
           }
		@Override
		public String toString() {
			return "DonationException"+getMessage();
		}
           
}
