package com.wipro.bbms.util;

public class InsufficientBlood extends Exception{
     public InsufficientBlood() {
    	 super("not enough blood available");
     }
     public InsufficientBlood(String msg) {
    	 super(msg);
     }
	@Override
	public String toString() {
		return "InsufficientBlood"+getMessage();
	}
     
}
