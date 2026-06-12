
package com.mycompany.chatapp;

/**
 *
 * @author Tlangelani Nqobile Nxumalo 
 */
import java.util.Random;
import  java.io.IOException;
import java.io.FileWriter;
import org.json.simple.JSONObject;

public class Message {
  private String messageID;
  private int messageNumber;
  private String recipient;
  private String text;
  private String messageHash;
  private String flag;
  int totalSent = 0;

public Message(int messageNumber, String recipient, String text){
    this.messageNumber=messageNumber;
    this.recipient = recipient;
    this.text = text;
    this.messageHash = messageHash;
    this.flag = "";
    generateMessageID();
} 
public void generateMessageID(){
    Random random = new Random();
    messageID=String.valueOf(1000000L+(long)(random.nextDouble()*9000000));   
}
public boolean checkMessageID(){
    return messageID.length()==10;
}
public boolean checkRecipientCell(){
return recipient.matches("^\\+[0-9]{10,13}$");
}
public String sentMessage(){
    if(text.length()<=250){
    return"Message ready to send.";
    }else{
    int over = text.length()-250;
    return"Message exceeds 250 characters by"+over+".Please reduce size.";     
    }
    }
public String createMessageHash(){
    String[]words = text.trim().split("");
    String firstWord = words[0].toUpperCase();
    String lastWord = words[words.length-1].toUpperCase();
    return messageID.substring(0,2)+":"+firstWord+lastWord;    
}
public void storeMessage(){
    org.json.simple.JSONObject obj = new org.json.simple.JSONObject();
    
    obj.put("MessageID",messageID);
    obj.put("MessageNumber",messageNumber);
    obj.put("Recipient",recipient);
    obj.put("Message",text);
    obj.put("MessageHash",createMessageHash());
    
        
    try(FileWriter file = new FileWriter("message.json",true)){
        file.write(obj.toJSONString()+"\n");
    }catch(IOException e){
    System.out.println("Error saving message to JSON file");
    }
}

public void returnTotalMessages(){
    System.out.println("Total messages sent: " + totalSent);
   
    }
    
public String getMessageID(){
    return messageID;
}
public String getMessageHash(){
    return createMessageHash();
}
public String getTextMessage(){
    return text;
}
    public String getText() {
        return text;
}
public String getRecipient(){
    return recipient;
}
public String getSender(){
    return "Tlangelani";
}
}
