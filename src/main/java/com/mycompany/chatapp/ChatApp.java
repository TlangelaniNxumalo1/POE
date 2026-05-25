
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
    while(menuChoice!=2){
        System.out.println("QuickChat");
        System.out.println("Enter choice "
                + "\n1.Send Messages "
                + "\n2.Quit");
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
                
                System.out.print("\n Choose an option:"
                        + "1.Send Message"
                        +"2. Discard Message"
                        +"3.Store Message to JSON");
                
                int option = Input.nextInt();
                Input.nextLine();
                
               String results;
               
               switch(option){
                   case 1: 
                       results=message.sentMessage(option);
                       messages.add(message);
                       break;
                       
                   case 2:
                       results=message.sentMessage(option);
                       break;
                   case 3:
                       results =message.sentMessage(option);
                       break;
                   default:
                       results="Invalid option.Please choose 1,2,3";
                       
               
            }
                System.out.println(message.sentMessage(option));
                
                if(option==1||option==3){
                    messages.add(message);
                }
            }
        }

} 
    System.out.println("\nTotal messages stored:"+messages.size());
    System.out.println("Thank you for using QuickChat");
    Input.close();
    }
}
