package com.mycompany.chatapp;
/**
 *
 * @author Tlangelani Nqobile Nxumalo 
 */


public class MessageReports {
    private Message[]storedMessages;
    private int storedCount;
   
    public MessageReports(Message[]messages,int messageCount){
       this.storedMessages = messages;
       this.storedCount = storedCount;
       
   }
   public void displaySendersAndRecipients(){
       if(storedCount == 0){
           System.out.println("No stored Messages.");
           return;
       }
       for(int i=0;i<storedCount;i++){
           Message msg = storedMessages[i];
           System.out.println("Sender:" + msg.getSender());
           System.out.println("Recipient:" + msg.getRecipient());
       }
   } 
    public void diplayLongestMessage(){
        if(storedCount == 0){
            System.out.println("No stored Messages.");
            return;
        }else{
        Message longest = storedMessages[0];
        for(int i=1;i<storedCount;i++)
            if(storedMessages[i].getTextMessage().length()>longest.getTextMessage().length()){
                longest = storedMessages[i];   
            System.out.println("Text: " +longest.getTextMessage());
            } 
    }        
    } 
    public void searchMessageByID(String messageID){
        for(int i =0;i<storedCount;i++){
            if(storedMessages[i].getMessageID().equals(messageID)){
              System.out.println(storedMessages[i].toString());
                return;
            }
        }
        System.out.println("Message ID not found.");
    }
    public void searchRecipient(String recipient){
        boolean found = false;
        for(Message msg : storedMessages){
            if(msg.getRecipient().equals(recipient)){
                System.out.println(msg.sentMessage());
                found = true;
            }
        }
        if(!found){
            System.out.println("No Messages found for this recipient.");
        }
    }
    public void deleteMessageByHash(String hash){
        for(int i=0;i<storedCount;i++){
            if(storedMessages[i].getMessageHash().equals(hash)){
                System.out.println("Message deleted: " + storedMessages[1].getText());
                
               
            }
        }
        System.out.println("Message hash not found.");
    }
    public void displayReport(){
        if(storedCount==0){
            System.out.println("No stored messages to report.");
            return;
        }
        System.out.println("Message Report");
        
        for(int i=0;i<storedCount;i++){
            Message msg = storedMessages[i];
            System.out.println(storedMessages[i].toString());
           System.out.println("ID" + msg.getMessageID());
           System.out.println("Hash"+ msg.getMessageHash());
           System.out.println("TO: "+msg.getRecipient());
           System.out.println("Text: "+msg.getText());
        }
    }
    public int getStoredCount(){
        return storedCount;
    }
}
       
       
   
    
   
        
    
    
    
    



