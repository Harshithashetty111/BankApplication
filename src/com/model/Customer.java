package com.model;

public class Customer {
	
	private int accountNumber;
	private String Name;
	private String phoneNumber;
	private double balance;
	private int customerId;
	
	public Customer() {
		
	}
	
	public Customer(int accountNumber, String Name, String phoneNumber, double balance, int customerId) {
		this.accountNumber = accountNumber;
		this.Name = Name;
		this.phoneNumber = phoneNumber;
		this.balance=balance;
		this.customerId=customerId;
		
		}
	
	    public void setaccountNumber(int accountNumber) {
		this.accountNumber=accountNumber;
	    }
	    
		public int getaccountNumber() {
			return accountNumber;
		}
		
		public void setName(String Name) {
			this.Name=Name;
		}
		
		public String getName() {
			return Name;
		
	}
		
		public void phoneNumber(String phoneNumber) {
			this.phoneNumber=phoneNumber;
		}
		
		public String getphoneNumber() {
			return phoneNumber;
		}
		
		public void setbalance(double balance) {
			this.balance=balance;
		}
		
		public double getbalance() {
			return balance;
		}
		
		public void setcustomerId(int customerId) {
			this.customerId=customerId;
		}
		
		public int getcustomerId() {
			return customerId;
		}
		

}
