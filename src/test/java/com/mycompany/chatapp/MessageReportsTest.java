//Test unit for part 3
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
 * @author Tlangelani Nqobile Nxumalo
 */
public class MessageReportsTest {
    private ArrayList<Message>testMessages;
    private MessageReports report;
   
    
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
    //Test of diplayLongestMessage method, of class MessageReports.
     
    @Test
    public void testDiplayLongestMessage() {
       String longest = "Where are you?You are late!I have asked you to be on time.";
       for(Message msg : testMessages){
           if(msg.getMessageText().length()>longest.length()){
               longest = msg.getMessageText();
           }
       }
       assertEquals("Where are you?You are late!I have asked you to be on time.",longest);
    }

    //Test of searchMessageByID method, of class MessageReports.
     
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
    assertEquals("It is dinner time!",found.getMessageText());
    assertEquals("08575975889",found.getRecipient());
        }

    //Test of searchRecipient method, of class MessageReports.
     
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
       assertEquals("Where are you?You are late!I have asked you to be on time.",results.get(0).getMessageText());
       assertEquals("Okay,I am leaving without you.",results.get(1).getMessageText());
    }

    // Test of deleteMessageByHash method, of class MessageReports.
     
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

    //Test of displayReport method, of class MessageReports.
    
    @Test
    public void testDisplayReport() {
       int sentCount = 0;
       for(Message msg : testMessages){
          
               sentCount++;
           }
       }

    /**
     * Test of displaySendersAndRecipients method, of class MessageReports.
     */
    @Test
    public void testDisplaySendersAndRecipients() {
        System.out.println("displaySendersAndRecipients");
        MessageReports instance = null;
        instance.displaySendersAndRecipients();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
      
    }
    

