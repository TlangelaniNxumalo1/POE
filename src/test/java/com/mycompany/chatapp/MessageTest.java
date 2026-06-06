// Test unit for part 2
package com.mycompany.chatapp;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Tlangelani Nqobile Nxumalo
 */
public class MessageTest {
    
    public MessageTest() {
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
     * Test of generateMessageID method, of class Message.
     */
    @Test
    public void testGenerateMessageID() {
        System.out.println("generateMessageID");
        Message instance = null;
        instance.generateMessageID();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkMessageID method, of class Message.
     */
    @Test
    public void testCheckMessageID() {
        System.out.println("checkMessageID");
        Message instance = null;
        boolean expResult = false;
        boolean result = instance.checkMessageID();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of checkRecipientCell method, of class Message.
     */
    @Test
    public void testCheckRecipientCell() {
       
    }

    /**
     * Test of validateMessage method, of class Message.
     */
    @Test
    public void testValidateMessage() {
        System.out.println("validateMessage");
        Message instance = null;
        String expResult = "";
        String result = instance.validateMessage();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    //Test of createMessageHash method, of class Message.
    
    @Test
    public void testCreateMessageHash() {
    Message msg = new Message(5,"+27838884567","Did you get the cake");
    String hash = msg.createMessageHash();
    assertTrue(hash.contains(":DIDCAKE"));

    }

    //Test of storeMessage method, of class Message.
     
    @Test
    public void testStoreMessage() {
      
    }

    // Test of sentMessage method, of class Message.
     
    @Test
    public void testSentMessage() {
        
    }

    // Test of getMessageID method, of class Message.
     
    @Test
    public void testGetMessageID() {
        
    }

    // Test of getMessageHash method, of class Message.
     
    @Test
    public void testGetMessageHash() {
       
    }

    /**
     * Test of getRecipient method, of class Message.
     */
    @Test
    public void testGetRecipient() {
        
 
    }

    //Test of getMessageText method, of class Message.
     
    @Test
    public void testGetMessageText() {
      
    }

    //Test of getSender method, of class Message.
     
    @Test
    public void testGetSender() {
        
    }
    
}
