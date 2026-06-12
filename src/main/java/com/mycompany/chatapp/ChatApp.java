
package com.mycompany.chatapp;

/**
 *
 * @author Tlangelani Nqobile Nxumalo
 */

import java.util.Scanner;
public class ChatApp {
    
    private static Message[] messages = new Message[100];
    private static int messageCount = 0;
    private static Scanner Input = new Scanner(System.in);

    public static void main(String[] args) {//part 1
      Scanner Input = new Scanner(System.in);
      UserManager manage = new UserManager();
      
      System.out.println("==User registration==");
      manage.register(Input);
      
      System.out.println("\n==User Login");
      
      //part2
      manage.login(Input);
      UserManager manager = new UserManager();
    
   
   boolean loggedIn = true;
       
    if(!loggedIn){
        System.out.println("Exiting");
        Input.close();
        return;
    }
    int menuChoice=0;
    while(menuChoice!=2){
        System.out.println("QuickChat");
        System.out.println("Enter choice "
                + "\n1.Send Messages "
                + "\n2.Show Reports"
                + "\n3.Quit");
        menuChoice = Input.nextInt();
        Input.nextLine();
        
        if(menuChoice==1){
            
            System.out.print("How many messages do you want to send?");
            int totalMessages = Input.nextInt();
            Input.nextLine();
            
            for(int i=1;i<=totalMessages;i++){
                System.out.println("message"+ i);
                System.out.print("Enter recipient cell number: ");
                String recipient = Input.nextLine();
                System.out.print("Enter message: ");
                String text = Input.nextLine();
                Message message = new Message(i,recipient,text);
                message.createMessageHash();
                
                System.out.println(message.sentMessage());
                
                message.generateMessageID();
            
            
                System.out.print("\n Choose an option:"
                        + "\n1.Send Message"
                        + "\n2.Store Message"
                        + "\n3.Discard Message");
                
                int option = Input.nextInt();
                Input.nextLine();
                
            switch(option){
                
                case 1:
                    messages[messageCount]=message;
                    messageCount++;
                    System.out.println("Message successfully sent.");
                    break;
                case 2:
                    messages[messageCount]=message;
                    messageCount++;
                    System.out.println("Message successfully stored");
                    break;
                case 3:
                    System.out.println("Message dicarded.");
                    break;
                default:
                    System.out.println("Invalid option.");
            }
            }
            
            }
            else if(menuChoice ==2){ 
             if(messageCount == 0){
                    System.out.println("No messages available.Send message first");
                    continue;
                    }
            MessageReports report = new MessageReports(messages,messageCount); 
               
            System.out.println("Report menu"
            + "\n1. Display senders and recipients"
            + "\n2. Display longest message"
            + "\n3. Search by MessagID"
            + "\n4. Search by recipient"
            + "\n5. Delete by message hash"
            + "\n6. Display full report");
            
            int choice = Input.nextInt();
            Input.nextLine();
            
            switch(choice){
                case 1:
                    report.displaySendersAndRecipients();
                    break;
                case 2:
                  
                    report.diplayLongestMessage();
                    break;
                case 3:
                    System.out.println("Enter messageID: ");
                    report.searchMessageByID(Input.nextLine());
                    break;
                case 4:
                    System.out.println("Enter recipient: ");
                    report.searchRecipient(Input.nextLine());
                    break;
                case 5:
                    System.out.println("Enter hash: ");
                    report.deleteMessageByHash(Input.nextLine());
                case 6:
                    report.displayReport();
                    break;
                default:
                    System.out.println("Invalid option.");
          
                }
            
            }
} 
    System.out.println("\nTotal messages stored:"+messageCount);
    System.out.println("Thank you for using QuickChat");
    Input.close();
    }
    }

