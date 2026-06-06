
package com.mycompany.chatapp;

/**
 *
 * @author Tlangelani Nqobile Nxumalo
 */
import java.util.ArrayList;
import java.util.Scanner;
public class ChatApp {

    public static void main(String[] args) {//part 1
      Scanner Input = new Scanner(System.in);
      UserManager manage = new UserManager();
      
      System.out.println("==User registration==");
      manage.register(Input);
      
      System.out.println("\n==User Login");
      
      //part2
      manage.login(Input);
      UserManager manager = new UserManager();
    ArrayList<Message>messages = new ArrayList<>();
   
   boolean loggedIn = true;
       
    if(!loggedIn){
        System.out.println("Exiting");
        Input.close();
        return;
    }
    int menuChoice=0;
    while(menuChoice!=3){
        System.out.println("QuickChat");
        System.out.println("Enter choice "
                + "\n1.Send Messages "
                + "\n2.Show reports"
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
                
                System.out.println(message.validateMessage());
                
                message.generateMessageID();
                
                System.out.println("\n Choose an option: "
                        + "\n1.Send Message."
                        + "\n2.Store message."
                        + "\n3.Discard message.");
                
                int option = Input.nextInt();
                Input.nextLine();
                
               switch(option){
                    case 1: 
                      System.out.println("Message successfully sent.");
                      messages.add(message);
                      break;
                    case 2:
                     System.out.println("Message successfully stored.");
                     messages.add(message);
                     break;
                     case 3:
                      System.out.println("Message discarded.");
                      break;
               default:
                     System.out.println("Invalid option.Please choose 1,2 or 3");
                      
                }
            }
        }
        else if(menuChoice==2){
            MessageReports report = new MessageReports(messages);
            
            System.out.println("Report menu.");
            System.out.println("\n Choose option: "
            + "\n1. Display senders and recipient."
            + "\n2. Display longest Message"
            + "\n3.Search by Message ID"
            +"\n4. Search by Recipient "
            + "\n5. Delete by hash"
            + "\n6.Display full report");
            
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
                     System.out.println("Enter Recipient: ");
                     report.searchRecipient(Input.nextLine());
                    break;
                case 5:
                    System.out.println("Enter Hash: ");
                    report.deleteMessageByHash(Input.nextLine());
                    break;
                case 6:
                    report.displayReport();
                    break;
                    
                default:
                    System.out.println("Invalid option");
                    
            }
        }
        
} 
    System.out.println("Thank you for using QuickChat");
    Input.close();
    }
}

