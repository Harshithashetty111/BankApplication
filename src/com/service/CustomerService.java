package com.service;

import java.util.ArrayList;

import com.model.Customer;

public class CustomerService {
	
	 private ArrayList<Customer> customer;
	 
	 public CustomerService(ArrayList<Customer> customer) {

		    this.customer = customer;

		}
	 
	 
	 public void deposit(int accountNumber, double amount) {

		    for (Customer c : customer) {

		        if (c.getaccountNumber() == accountNumber) {

		            double newBalance = c.getbalance() + amount;

		            c.setbalance(newBalance);

		            System.out.println("Amount Deposited Successfully!");
		            System.out.println("Updated Balance : " + c.getbalance());

		            return;
		        }
		    }

		    System.out.println("Account Not Found!");
		}
	 
	 
	 public void withdraw(int accountNumber, double amount) {

		    for (Customer c : customer) {

		        if (c.getaccountNumber() == accountNumber) {

		            if (amount <= c.getbalance()) {

		                double newBalance = c.getbalance() - amount;

		                c.setbalance(newBalance);

		                System.out.println("Amount Withdrawn Successfully!");
		                System.out.println("Updated Balance : " + c.getbalance());

		            } else {

		                System.out.println("Insufficient Balance!");

		            }

		            return;
		        }
		    }

		    System.out.println("Account Not Found!");
		}
	 
	 
	 public void displayAccount(int accountNumber) {

		    for (Customer c : customer) {

		        if (c.getaccountNumber() == accountNumber) {

		            System.out.println("Account Number : " + c.getaccountNumber());
		            System.out.println("Name : " + c.getName());
		            System.out.println("Phone Number : " + c.getphoneNumber());
		            System.out.println("Balance : " + c.getbalance());

		            return;
		        }
		    }

		    System.out.println("Account Not Found!");
		}

}
