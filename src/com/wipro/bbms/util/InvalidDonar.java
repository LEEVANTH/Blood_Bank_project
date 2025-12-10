package com.wipro.bbms.util;

public class InvalidDonar extends Exception{
          public InvalidDonar() {
        	  super("Donar not present");
          }
          public InvalidDonar(String msg) {
        	  super(msg);
          }
		@Override
		public String toString() {
			return "InvalidDonar "+getMessage();
		}
          
}
