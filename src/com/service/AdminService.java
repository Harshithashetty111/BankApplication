package com.service;

import java.util.ArrayList;

import com.model.Customer;
public class AdminService {
	
	private ArrayList<Customer> customer = new ArrayList<>();
	
	public void createAccount(int accountNumber, String Name, String phoneNumber, double balance, int customerId) {
		
		customer.add(
				new Customer(accountNumber, Name, phoneNumber, balance, customerId));
		
		System.out.println("Account Created Successfully");
		
		
	}
	
	
	public void deleteAccount(int accountNumber) {

	    for (Customer c : customer) {

	        if (c.getaccountNumber() == accountNumber) {

	            customer.remove(c);

	            System.out.println("Account Deleted Successfully!");
	            return;
	        }
	    }

	    System.out.println("Account Not Found!");
	}
	
	
	public void displayAccount() {

	    if (customer.isEmpty()) {

	        System.out.println("No Account Available!");

	    } else {

	        for (Customer c : customer) {

	            System.out.println("Account Number : " + c.getaccountNumber());
	            System.out.println("Name : " + c.getName());
	            System.out.println("Phone Number : " + c.getphoneNumber());
	            System.out.println("Balance : " + c.getbalance());
	            System.out.println("--------------------------");
	        }
	    }
	}
	
	public ArrayList<Customer> getCustomers() {
	    return customer;
	}

}
