package com.mycompany.chatapp;
/**
 *
 * @author Tlangelani Nqobile Nxumalo 
 */
import java.util.ArrayList;

public class MessageReports {
   
    private ArrayList<Message>storedMessages;
   

    public MessageReports(ArrayList<Message>storedMessages){
       this.storedMessages = storedMessages;
   }
   public void displaySendersAndRecipients(){
       if(storedMessages.isEmpty()){
           System.out.println("No stored Messages.");
           return;
       }
       for(Message msg: storedMessages){
           System.out.println("Sender:" + msg.getSender());
           System.out.println("Recipient:" + msg.getRecipient());
       }
   } 
    public void diplayLongestMessage(){
        if(storedMessages.isEmpty()){
            System.out.println("No stroed Messages.");
            return;
        }
        Message longest = storedMessages.get(0);
        for(Message msg : storedMessages){
            if(msg.getMessageText().length()>longest.getMessageText().length()){
                longest = msg;
            }
        }
        System.out.println("Longest Message.");
        System.out.println(longest.getMessageText());
    }
    public void searchMessageByID(String messageID){
        for(Message msg : storedMessages){
            if(msg.getMessageID().equals(messageID)){
                System.out.println("Recipient:"+ msg.getRecipient());
                System.out.println("Message" + msg.getMessageText());
                return;
            }
        }
        System.out.println("Message ID not found.");
    }
    public void searchRecipient(String recipient){
        boolean found = false;
        for(Message msg : storedMessages){
            if(msg.getRecipient().equals(recipient)){
                System.out.println(msg.validateMessage());
                found = true;
            }
        }
        if(!found){
            System.out.println("No Messages found for this recipient.");
        }
    }
    public void deleteMessageByHash(String hash){
        for(int i=0;i<storedMessages.size();i++){
            if(storedMessages.get(i).getMessageHash().equals(hash)){
                System.out.println("Message deleted: " + storedMessages.get(i).getMessageText());
                storedMessages.remove(i);
                return;
            }
        }
        System.out.println("Message hash not found.");
    }
    public void displayReport(){
        if(storedMessages.isEmpty()){
            System.out.println("No stored messages to report.");
            return;
        }
        System.out.println("Message Report");
        
        for(Message msg : storedMessages){
            System.out.println("Message Hash: " + msg.getMessageHash());
            System.out.println("Recipient: " + msg.getRecipient());
            System.out.println("Message: " + msg.getMessageText());
            
        }
    }
       }
       
       
   
    
   
        
    
    
    
    



