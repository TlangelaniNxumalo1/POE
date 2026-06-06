/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.chatapp;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.ArrayList;

/**
 *
 * @author Student
 */
public class MessageReportsTest {
    private ArrayList<Message>testMessages;
    private MessageReports report;
    
    public MessageReportsTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of displaySendersAndRecipients method, of class MessageReports.
     */
    @Test
    public void testDisplaySendersAndRecipients() {
        
    }

    /**
     * Test of diplayLongestMessage method, of class MessageReports.
     */
    @Test
    public void testDiplayLongestMessage() {
        String longest = "";
        for(Message msg : testMessages){
            if(msg.getTextMessage().length()>longest.length()){
                longest = msg.getTextMessage();
            }
        }
          
        
    }     

    /**
     * Test of searchMessageByID method, of class MessageReports.
     */
    @Test
    public void testSearchMessageByID() {
        String searchID = testMessages.get(3).getMessageID();
        Message found = null;
        for(Message msg : testMessages){
            if(msg.getMessageID().equals(searchID)){
                found = msg;
                break;
            }
        }
    assertNotNull(found);
    assertEquals("It is dinner time!",found.getTextMessage());
    assertEquals("08575975889",found.getRecipient());
    }

    /**
     * Test of searchRecipient method, of class MessageReports.
     */
    @Test
    public void testSearchRecipient() {
        String recipient = "+27838884567";
        ArrayList<Message>results = new ArrayList<>();
        
        for(Message msg : testMessages){
            if(msg.getRecipient().equals(recipient)){
                results.add(msg);
            }
        }
       assertEquals(2,results.size());
       assertEquals("Where are you?You are late!I have asked you to be on time",results.get(0).getTextMessage());
       assertEquals("Ok,I am leaving without you.",results.get(1).getTextMessage());
      
    }

    /**
     * Test of deleteMessageByHash method, of class MessageReports.
     */
    @Test
    public void testDeleteMessageByHash() {
        int originalSize = testMessages.size();
        String hashToDelete = testMessages.get(2).getMessageHash();
        boolean delete = false;
        for(int i=0;i<testMessages.size();i++){
            if(testMessages.get(i).getMessageHash().equals(hashToDelete)){
                testMessages.remove(i);
                delete = true;
                break;
            }
        }
     assertTrue(delete);
     assertEquals(originalSize-1,testMessages.size());
    }

    /**
     * Test of displayReport method, of class MessageReports.
     */
    @Test
    public void testDisplayReport() {
        int sentCount = 0;
        for(Message msg : testMessages){
           
            }
        }
        
    }
    

