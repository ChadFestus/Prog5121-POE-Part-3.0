/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.chadchatapp.chatapppoepart3;

/**
 *
 * @author chadl
 */


import java.util.Scanner;

public class ChatAppPOEpart3 {

    // Variables
    private String firstName;
    private String lastName;
    private String username;
    private String password;
    private String cellPhoneNumber;

    //Default Constructor
    public ChatAppPOEpart3() {
        this.firstName       = "";
        this.lastName        = "";
        this.username        = "";
        this.password        = "";
        this.cellPhoneNumber = "";
    }

    // Parameterised Constructor
    public ChatAppPOEpart3(String firstName, String lastName, String username,
                           String password, String cellPhoneNumber) {
        this.firstName       = firstName;
        this.lastName        = lastName;
        this.username        = username;
        this.password        = password;
        this.cellPhoneNumber = cellPhoneNumber;
    }

    //VALIDATION METHODS

    public boolean checkUserName() {
        return username.contains("_") && username.length() <= 5;
    }

    public boolean checkPasswordComplexity() {
        if (password.length() < 8) return false;

        boolean hasUpper   = false;
        boolean hasDigit   = false;
        boolean hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c))           hasUpper   = true;
            else if (Character.isDigit(c))          hasDigit   = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasUpper && hasDigit && hasSpecial;
    }

    public boolean checkCellPhoneNumber() {
        return cellPhoneNumber.matches("^\\+27\\d{9}$");
    }

    //REGISTRATION

    public String registerUser() {
        if (!checkUserName()) {
            return "Username is not correctly formatted; please ensure that your username contains an "
                 + "underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity()) {
            return "Password is not correctly formatted; please ensure that the password contains at "
                 + "least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber()) {
            return "Cell number is incorrectly formatted or does not contain international code; please "
                 + "correct the number and try again.";
        }
        return "Username successfully captured.\n"
             + "Password successfully captured.\n"
             + "Cell phone number successfully added.";
    }

    //LOGIN

    public boolean loginUser(String enteredUsername, String enteredPassword) {
        return this.username.equals(enteredUsername) && this.password.equals(enteredPassword);
    }

    public String returnLoginStatus(String enteredUsername, String enteredPassword) {
        if (loginUser(enteredUsername, enteredPassword)) {
            return "Welcome " + firstName + ", " + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

    //Getter for firstname
    public String getFirstName() {
        return firstName;
    }

    //Getter for lastname
    public String getLastName() {
        return lastName;
    }

    //Main
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println("        Welcome to the Chat Application   ");
        System.out.println("==========================================");

        //Registration
        System.out.println("-- Register a New Account ---");

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter a username (must contain _ and be max 5 characters): ");
        String username = scanner.nextLine();

        System.out.print("Enter a password: ");
        String password = scanner.nextLine();

        System.out.print("Enter your cell phone number with country code (e.g. +27838968976): ");
        String cellPhoneNumber = scanner.nextLine();

        ChatAppPOEpart3 newUser = new ChatAppPOEpart3(
                firstName, lastName, username, password, cellPhoneNumber);

        String registrationResult = newUser.registerUser();
        System.out.println("" + registrationResult);

        boolean registrationSuccess = newUser.checkUserName()
                                   && newUser.checkPasswordComplexity()
                                   && newUser.checkCellPhoneNumber();

        if (!registrationSuccess) {
            System.out.println("Registration failed. Please fix the errors and try again.");
            scanner.close();
            return;
        }

        //LOGIN LOOP
        System.out.println("-- Login to Your Account ---");
        boolean loggedIn = false;

        while (!loggedIn) {
            System.out.print("Enter your username: ");
            String loginUsername = scanner.nextLine();

            System.out.print("Enter your password: ");
            String loginPassword = scanner.nextLine();

            String loginResult = newUser.returnLoginStatus(loginUsername, loginPassword);
            System.out.println("" + loginResult);

            if (newUser.loginUser(loginUsername, loginPassword)) {
                loggedIn = true;
            } else {
                System.out.println("Please try again.");
            }
        }

        System.out.println("Welcome to ChatAPP.");

        
        System.out.print("How many total messages would you like to handle in this session? ");
        int maxMessages = Integer.parseInt(scanner.nextLine().trim());

        
        Messages messageHandler = new Messages(maxMessages);

        // Hardcoded Test Data
        messageHandler.populateTestData("0838884567", "Did you get the cake?", "Sent", "0838884567", "08:0:DIDCAKE");
        messageHandler.populateTestData("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored", "1234567890", "12:1:WHERETIME.");
        messageHandler.populateTestData("+27834448567", "Yohoooo, I am at your gate.", "Disregard", "9876543210", "98:2:YOHOOOGATE.");
        messageHandler.populateTestData("0838884567", "It is dinner time !", "Sent", "0838884568", "08:3:IT!");
        messageHandler.populateTestData("+27838884567", "Ok, I am leaving without you.", "Stored", "5555555555", "55:4:OKYOU.");

        boolean running = true;

        while (running) {
            //it Shows updated menu
            System.out.println("--- ChatAPP Menu ---");
            System.out.println("1) Send / Process a Message");
            System.out.println("2) Show recently sent messages");
            System.out.println("3) Display Stored Senders & Recipients");
            System.out.println("4) Find Longest Stored Message");
            System.out.println("5) Search Message by ID");
            System.out.println("6) Search Messages by Recipient");
            System.out.println("7) Delete Message by Hash Code");
            System.out.println("8) Print Full Message Status Report");
            System.out.println("9) Quit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();

            if (choice.equals("1")) {
                System.out.print("Enter recipient cell number: ");
                String recipientCell = scanner.nextLine().trim();

                System.out.print("Enter your message (max 250 characters): ");
                String messageText = scanner.nextLine().trim();

                String result = messageHandler.sentMessage(recipientCell, messageText, scanner);
                System.out.println(result);

            } else if (choice.equals("2")) {
                System.out.println(messageHandler.printMessages());

            } else if (choice.equals("3")) {
                messageHandler.displayStoredSendersAndRecipients();

            } else if (choice.equals("4")) {
                System.out.println("Longest Stored Message:" + messageHandler.findLongestStoredMessage());

            } else if (choice.equals("5")) {
                System.out.print("Enter Message ID to search: ");
                String searchID = scanner.nextLine().trim();
                System.out.println(messageHandler.searchByMessageID(searchID));

            } else if (choice.equals("6")) {
                System.out.print("Enter Recipient Number to search: ");
                String searchRecipient = scanner.nextLine().trim();
                messageHandler.searchByRecipient(searchRecipient);

            } else if (choice.equals("7")) {
                System.out.print("Enter Message Hash to delete: ");
                String searchHash = scanner.nextLine().trim();
                System.out.println(messageHandler.deleteMessageByHash(searchHash));

            } else if (choice.equals("8")) {
                messageHandler.printFullReport();

            } else if (choice.equals("9")) {
                running = false;
                System.out.println("Goodbye!");
            } else {
                System.out.println("Invalid option. Please choose a valid number.");
            }
        }

        System.out.println("==========================================");
        System.out.println("      Thank you for using ChatApp    ");
        System.out.println("==========================================");

        scanner.close();
    }
}
