/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

package com.chadchatapp.chatapppoepart3;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author chadl
 */



public class Part3Test {

    private Messages messageHandler;

    @BeforeEach
    public void setUp() {
        
        messageHandler = new Messages(10);

    
        messageHandler.populateTestData("+27834557896", "Did you get the cake?", "Sent", "0838884567", "08:0:DIDCAKE");
        messageHandler.populateTestData("+27838884567", "Where are you? You are late! I have asked you to be on time.", "Stored", "1234567890", "12:1:WHERETIME.");
        messageHandler.populateTestData("+27834448567", "Yohoooo, I am at your gate.", "Disregard", "9876543210", "98:2:YOHOOOGATE.");
        messageHandler.populateTestData("0838884567", "It is dinner time !", "Sent", "0838884567", "08:3:IT!");
        messageHandler.populateTestData("+27838884567", "Ok, I am leaving without you.", "Stored", "5555555555", "55:4:OKYOU.");
    }

    //Test: Sent Messages array correctly populated
    @Test
    public void testSentMessagesArrayCorrectlyPopulated() {
        String logOutput = messageHandler.printMessages();
        assertTrue(logOutput.contains("Did you get the cake?"));
        assertTrue(logOutput.contains("It is dinner time !"));
    }

    //Test: Display the longest Message
    @Test
    public void testDisplayLongestMessage() {
        String expectedLongest = "Where are you? You are late! I have asked you to be on time.";
        String actualLongestOutput = messageHandler.findLongestStoredMessage();

        assertTrue(actualLongestOutput.contains(expectedLongest));
    }

    //Test: Search for messageID
    @Test
    public void testSearchForMessageID() {
        String searchResult = messageHandler.searchByMessageID("0838884567");

        // Assignment requires message 4 to return "It is dinner time !"
        assertTrue(searchResult.contains("It is dinner time !"));
    }

    //Test: Search all messages regarding a particular recipient
    @Test
    public void testSearchAllMessagesRegardingParticularRecipient() {
      messageHandler.searchByRecipient("+27838884567");
        
        
        String msg2 = messageHandler.searchByMessageID("1234567890");
        String msg5 = messageHandler.searchByMessageID("5555555555");
        
        assertTrue(msg2.contains("Where are you?"));
        assertTrue(msg5.contains("Ok, I am leaving without you."));
    }

    //Test: Delete a message using a message hash
    @Test
    public void testDeleteMessageUsingMessageHash() {
        // Target Test Message 2 Hash
        String targetHash = "12:1:WHERETIME.";
        
        String deletionResponse = messageHandler.deleteMessageByHash(targetHash);
        
        
        assertTrue(deletionResponse.contains("successfully dropped") || deletionResponse.contains("deleted"));

        
        String searchAfterDelete = messageHandler.searchByMessageID("1234567890");
        assertTrue(searchAfterDelete.contains("not found"));
    }
}