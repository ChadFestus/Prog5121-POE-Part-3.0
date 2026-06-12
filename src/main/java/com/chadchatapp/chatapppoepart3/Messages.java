/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.chadchatapp.chatapppoepart3;

/**
 *
 * @author chadl
 */


import java.util.Random;

public class Messages {

    // Primary properties
    private String messageID;
    private int numMessagesSent;
    private String recipient;
    private String messageText;
    private String messageHash;

    //Parallel Arrays
    private String[] arrayRecipients;
    private String[] arrayMessageTexts;
    private String[] arrayMessageIDs;
    private String[] arrayMessageHashes;
    private String[] arrayStatusFlags; 

    private int totalMessagesCounter = 0;
    private int maxCapacity;

    // Default Constructor
    public Messages() {
        this(100); 
    }

    
    public Messages(int size) {
        this.maxCapacity = size + 5; 
        this.arrayRecipients    = new String[maxCapacity];
        this.arrayMessageTexts  = new String[maxCapacity];
        this.arrayMessageIDs    = new String[maxCapacity];
        this.arrayMessageHashes = new String[maxCapacity];
        this.arrayStatusFlags   = new String[maxCapacity];

        this.messageID       = "";
        this.numMessagesSent = 0;
        this.recipient       = "";
        this.messageText     = "";
        this.messageHash     = "";
    }

    
    public void populateTestData(String recipient, String message, String status, String msgID, String hash) {
        if (totalMessagesCounter < maxCapacity) {
            arrayRecipients[totalMessagesCounter]    = recipient;
            arrayMessageTexts[totalMessagesCounter]  = message;
            arrayMessageIDs[totalMessagesCounter]    = msgID;
            arrayMessageHashes[totalMessagesCounter] = hash;
            arrayStatusFlags[totalMessagesCounter]   = status;
            totalMessagesCounter++;
        }
    }

    private String generateMessageID() {
        Random random       = new Random();
        long   randomNumber = (long)(random.nextDouble() * 9000000000L) + 1000000000L;
        return String.valueOf(randomNumber);
    }

    public boolean checkMessageID() {
        return messageID.length() <= 10;
    }

    public String checkRecipientCell() {
        boolean countrycodeFormat = recipient.matches("^\\+27\\d{9}$");
        boolean localFormat       = recipient.matches("^0\\d{9}$");
        if (countrycodeFormat || localFormat) {
            return "Cell phone number successfully captured.";
        } else {
            return "Cell phone number is incorrectly formatted or does not contain "
                 + "an international code. Please correct the number and try again.";
        }
    }

    public String createMessageHash() {
        String firstTwoOfID = "";
        if (messageID.length() >= 2) {
            firstTwoOfID = messageID.substring(0, 2);
        } else {
            firstTwoOfID = messageID;
        }

        String trimmedMessage = messageText.trim();
        String[] words        = trimmedMessage.split("\\s+");

        String firstWord = "";
        String lastWord  = "";

        if (words.length == 1) {
            firstWord = words[0];
            lastWord  = words[0];
        } else if (words.length > 1) {
            firstWord = words[0];
            lastWord  = words[words.length - 1];
        }

        String hash = firstTwoOfID + ":" + totalMessagesCounter + ":" + firstWord + lastWord;
        return hash.toUpperCase();
    }

    public String sentMessage(String recipientCell, String messageText, java.util.Scanner scanner) {
        if (messageText.length() > 250) {
            int excess = messageText.length() - 250;
            return "Message exceeds 250 characters by " + excess + "; please reduce the size.";
        }

        this.recipient    = recipientCell;
        this.messageText  = messageText;
        this.messageID    = generateMessageID();
        this.messageHash  = createMessageHash();

        String cellCheck = checkRecipientCell();
        if (!cellCheck.equals("Cell phone number successfully captured.")) {
            return cellCheck;
        }

        if (!checkMessageID()) {
            return "Message ID is invalid.";
        }

        System.out.println("Message Details:");
        System.out.println("Message ID   : " + messageID);
        System.out.println("Message Hash : " + messageHash);
        System.out.println("Recipient    : " + recipient);
        System.out.println("Message      : " + messageText);
        System.out.println("What would you like to do?");
        System.out.println("1) Send Message");
        System.out.println("2) Disregard Message");
        System.out.println("3) Store Message to send later");
        System.out.print("Choose: ");

        String userChoice = scanner.nextLine().trim();

        if (totalMessagesCounter >= maxCapacity) {
            return "Cannot log actions; storage arrays are completely full!";
        }

        
        arrayRecipients[totalMessagesCounter]    = this.recipient;
        arrayMessageTexts[totalMessagesCounter]  = this.messageText;
        arrayMessageIDs[totalMessagesCounter]    = this.messageID;
        arrayMessageHashes[totalMessagesCounter] = this.messageHash;

        if (userChoice.equals("1")) {
            arrayStatusFlags[totalMessagesCounter] = "Sent";
            totalMessagesCounter++;
            return "Message successfully sent.";

        } else if (userChoice.equals("2")) {
            System.out.print("Press 0 to delete the message: ");
            String pressZero = scanner.nextLine().trim();

            if (pressZero.equals("0")) {
                arrayStatusFlags[totalMessagesCounter] = "Disregard";
                totalMessagesCounter++;
                return "Message was successfully disregarded.";
            } else {
                return "Action cancelled.";
            }

        } else if (userChoice.equals("3")) {
            arrayStatusFlags[totalMessagesCounter] = "Stored";
            totalMessagesCounter++;
            return "Message successfully stored.";
        } else {
            return "Invalid choice. Operation halted.";
        }
    }

    
    public String printMessages() {
        String result = "--- Recently Processed Active Log Entries ---";
        int count = 0;
        for (int i = 0; i < totalMessagesCounter; i++) {
            if (arrayStatusFlags[i] != null && arrayStatusFlags[i].equals("Sent")) {
                count++;
                result += count + ") ID: " + arrayMessageIDs[i] + " | Recipient: " + arrayRecipients[i] + " | Message: " + arrayMessageTexts[i] + "";
            }
        }
        if (count == 0) return "No messages have been officially sent yet.";
        return result;
    }

    public int returnTotalMessages() {
        int count = 0;
        for (int i = 0; i < totalMessagesCounter; i++) {
            if (arrayStatusFlags[i] != null && arrayStatusFlags[i].equals("Sent")) {
                count++;
            }
        }
        return count;
    }

    //shows user data and message information
    public void displayStoredSendersAndRecipients() {
        System.out.println("-- Recipient Target Profiles for Stored Tasks --");
        boolean matchesFound = false;
        for (int i = 0; i < totalMessagesCounter; i++) {
            if (arrayStatusFlags[i] != null && arrayStatusFlags[i].equalsIgnoreCase("Stored")) {
                System.out.println("Target Recipient Contact Info: " + arrayRecipients[i]);
                matchesFound = true;
            }
        }
        if (!matchesFound) System.out.println("No entries currently matched with a 'Stored' flag status.");
    }

    
    public String findLongestStoredMessage() {
        String longestStr = "";
        int trackingIdx = -1;

        for (int i = 0; i < totalMessagesCounter; i++) {
            if (arrayStatusFlags[i] != null && arrayStatusFlags[i].equalsIgnoreCase("Stored")) {
                if (arrayMessageTexts[i].length() > longestStr.length()) {
                    longestStr = arrayMessageTexts[i];
                    trackingIdx = i;
                }
            }
        }
        if (trackingIdx == -1) return "No stored records found to cross-reference text metrics.";
        return "Recipient: " + arrayRecipients[trackingIdx] + " (" + longestStr.length() + " characters)\nMessage: " + longestStr;
    }

    
    public String searchByMessageID(String targetID) {
        for (int i = 0; i < totalMessagesCounter; i++) {
            if (arrayMessageIDs[i] != null && arrayMessageIDs[i].equals(targetID)) {
                return "Match Found!Recipient: " + arrayRecipients[i] + "Status Level: " + arrayStatusFlags[i] + "Message: " + arrayMessageTexts[i];
            }
        }
        return "Message ID '" + targetID + "' was not found inside structural records.";
    }

    
    public void searchByRecipient(String targetRecipient) {
        System.out.println("--- Search Results for: " + targetRecipient + " ---");
        boolean trackingMatch = false;
        for (int i = 0; i < totalMessagesCounter; i++) {
            if (arrayRecipients[i] != null && arrayRecipients[i].contains(targetRecipient)) {
                System.out.println("[" + arrayStatusFlags[i] + "] ID: " + arrayMessageIDs[i] + " | Text: " + arrayMessageTexts[i]);
                trackingMatch = true;
            }
        }
        if (!trackingMatch) System.out.println("No matching message logs found for that recipient.");
    }

    
    public String deleteMessageByHash(String targetHash) {
        for (int i = 0; i < totalMessagesCounter; i++) {
            if (arrayMessageHashes[i] != null && arrayMessageHashes[i].equalsIgnoreCase(targetHash)) {
                String removedText = arrayMessageTexts[i];
                
                
                arrayRecipients[i]    = null;
                arrayMessageTexts[i]  = null;
                arrayMessageIDs[i]    = null;
                arrayMessageHashes[i] = null;
                arrayStatusFlags[i]   = null;

                return "Message containing unique Hash [" + targetHash + "] successfully dropped:\"" + removedText + "\"";
            }
        }
        return "Message Hash structural identity was not located.";
    }

    
    public void printFullReport() {
        System.out.println("=======================================================");
        System.out.println("               SYSTEM OPERATIONS TASK REPORT            ");
        System.out.println("=======================================================");
        for (int i = 0; i < totalMessagesCounter; i++) {
            if (arrayStatusFlags[i] != null) {
                System.out.println("Record Entry #" + (i + 1) + " [" + arrayStatusFlags[i].toUpperCase() + "]");
                System.out.println("  ID:   " + arrayMessageIDs[i]);
                System.out.println("  Hash: " + arrayMessageHashes[i]);
                System.out.println("  To:   " + arrayRecipients[i]);
                System.out.println("  Body: " + arrayMessageTexts[i]);
                System.out.println("-------------------------------------------------");
            }
        }
    }

    
    public String getMessageID() { return messageID; }
    public String getRecipient() { return recipient; }
    public String getMessageText() { return messageText; }
    public String getMessageHash() { return messageHash; }
}
