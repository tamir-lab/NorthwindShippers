package com.pluralsight;

import com.pluralsight.db.DataManager;
import org.apache.commons.dbcp2.BasicDataSource;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        if (args.length != 2) {
            System.out.println("Application needs two arguments username and password to run!");
            System.exit(0);
        }
        String username = args[0];
        String password = args[1];


        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setUrl("jdbc:mysql://localhost:3306/northwind");
        dataSource.setUsername(username);
        dataSource.setPassword(password)
        ;
        DataManager dataManager = new DataManager(dataSource);

        Scanner scanner = new Scanner(System.in);

        while(true) {
            System.out.println("Menu:");
            System.out.println("1. Insert WIth Generated Keys ");
            System.out.println("2. Update Phone Number");
            System.out.println("3. Delete record");
            System.out.println("4. Exit");
            System.out.println("Choose an option");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.println("Enter shipper's company name:");
                    String companyName = scanner.nextLine();
                    System.out.println("Enter shipper's phone number:");
                    String phoneNumber = scanner.nextLine();
                    dataManager.insertIntoWithGeneratedKeys(companyName,phoneNumber);
                    dataManager.displayAllShippers();
                }
                case 2 -> {
                    System.out.println("Enter shipper's id:");
                    int shipperId;
                    while(true) {
                        if (scanner.hasNextInt()) {
                            shipperId = scanner.nextInt();
                            scanner.nextLine();
                            break;
                        } else {
                            System.out.println("Invalid input. Enter a number");
                        }
                    }
                    System.out.println("Enter new phone number");
                    String phoneNumber = scanner.nextLine();
                    dataManager.updatePhoneNumber(phoneNumber,shipperId);
                    dataManager.displayAllShippers();
                }
                case 3 -> {
                    System.out.println("Enter name of the shipper:");
                    String companyName = scanner.nextLine();
                    dataManager.deleteRecord(companyName);
                    dataManager.displayAllShippers();
                }
                case 4 -> {
                    System.out.println("Exiting...");
                    System.exit(0);
                }
            }
        }
    }
}
