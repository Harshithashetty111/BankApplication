package com.main;

import java.util.Scanner;

import com.service.AdminService;
import com.service.CustomerService;

public class Mainmi {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        AdminService adminService = new AdminService();

        CustomerService customerService =
                new CustomerService(adminService.getCustomers());

        int choice;

        do {

            System.out.println("\n========== BANK APPLICATION ==========");
            System.out.println("1. Admin");
            System.out.println("2. Customer");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

            case 1:

                int adminChoice;

                do {

                    System.out.println("\n========== ADMIN MENU ==========");
                    System.out.println("1. Create Account");
                    System.out.println("2. Delete Account");
                    System.out.println("3. Display Accounts");
                    System.out.println("4. Back");
                    System.out.print("Enter your choice: ");

                    adminChoice = sc.nextInt();

                    switch (adminChoice) {

                    case 1:

                        System.out.print("Enter Customer ID: ");
                        int customerId = sc.nextInt();

                        System.out.print("Enter Account Number: ");
                        int accountNumber = sc.nextInt();

                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String Name = sc.nextLine();

                        System.out.print("Enter Phone Number: ");
                        String phoneNumber = sc.nextLine();

                        System.out.print("Enter Initial Balance: ");
                        double balance = sc.nextDouble();

                        adminService.createAccount(
                                accountNumber,
                                Name,
                                phoneNumber,
                                balance,
                                customerId);

                        break;

                    case 2:

                        System.out.print("Enter Account Number to Delete: ");
                        int deleteAccountNumber = sc.nextInt();

                        adminService.deleteAccount(deleteAccountNumber);

                        break;

                    case 3:

                        adminService.displayAccount();

                        break;

                    case 4:

                        System.out.println("Returning to Main Menu...");

                        break;

                    default:

                        System.out.println("Invalid Choice!");

                    }

                } while (adminChoice != 4);

                break;

            case 2:

                int customerChoice;

                do {

                    System.out.println("\n========== CUSTOMER MENU ==========");
                    System.out.println("1. Deposit");
                    System.out.println("2. Withdraw");
                    System.out.println("3. Display Account");
                    System.out.println("4. Back");
                    System.out.print("Enter your choice: ");

                    customerChoice = sc.nextInt();

                    switch (customerChoice) {

                    case 1:

                        System.out.print("Enter Account Number: ");
                        int depositAccountNumber = sc.nextInt();

                        System.out.print("Enter Amount to Deposit: ");
                        double depositAmount = sc.nextDouble();

                        customerService.deposit(
                                depositAccountNumber,
                                depositAmount);

                        break;

                    case 2:

                        System.out.print("Enter Account Number: ");
                        int withdrawAccountNumber = sc.nextInt();

                        System.out.print("Enter Amount to Withdraw: ");
                        double withdrawAmount = sc.nextDouble();

                        customerService.withdraw(
                                withdrawAccountNumber,
                                withdrawAmount);

                        break;

                    case 3:

                        System.out.print("Enter Account Number: ");
                        int displayAccountNumber = sc.nextInt();

                        customerService.displayAccount(
                                displayAccountNumber);

                        break;

                    case 4:

                        System.out.println("Returning to Main Menu...");

                        break;

                    default:

                        System.out.println("Invalid Choice!");

                    }

                } while (customerChoice != 4);

                break;

            case 3:

                System.out.println("Thank You for using Bank Application!");

                break;

            default:

                System.out.println("Invalid Choice!");

            }

        } while (choice != 3);

        sc.close();
    }
}


