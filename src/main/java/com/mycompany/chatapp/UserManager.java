
package com.mycompany.chatapp;

/**
 *
 * @author Tlangelani Nqobile Nxumalo
 */
import java.util.ArrayList;
import java.util.Scanner;
import java.util.regex.Pattern;
public class UserManager {
 private ArrayList<User>users = new ArrayList<>();
 
 public static boolean checkUsername(String username){
        return username.contains("_")&&username.length()>=5;
    }
    public static boolean checkPassword(String password){
        String regex = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!].{8,}$";
        return Pattern.matches(password,regex);
    }
    public static  boolean checkPhoneNumber(String phoneNumber){
        String regex = ("^\\+27|0\\d{9}$");
        return Pattern.matches(regex,phoneNumber);
    }      
    public void register(Scanner Input){
        String username,password,phoneNumber;
     
         //username
         while(true){
             System.out.println("Enter username: ");
             username = Input.nextLine();
             if(!checkUsername(username)){
                 System.out.println("Invalid username,must contain'_' and be at least 5 characters");
                 continue;
             }else{
                 System.out.println("Username sucessfully captured.");
                 break;
             } 
         }
         while(true){
             System.out.println("Enter password: ");
             password = Input.nextLine();
             
             if(!checkPassword(password)){
                 System.out.println("Password successfully captured.");
                 break;
             }else{
                 System.out.println("Password is not correctly formatted,please ensure that the password contains at least eight characters,a capital letter,a number and special character.");
                 continue;
             }    
         }
         while(true){
             System.out.println("Enter phone number(+27):");
             phoneNumber = Input.nextLine();
             if(checkPhoneNumber(phoneNumber)){
                 System.out.println("Cell phone number incorrectly formatted or does not contain international code.");
                continue;
             }else{
                 System.out.println("Cellphone number successfully added.");
                 break;
             }
         }
         users.add(new User(username,password,phoneNumber));
         System.out.println("User successfully registered\n");
         }
        public boolean userExists(String username){
            for(User u:users){
                if(u.getUsername().equals(username)){
                    return true;
             }
         }
            return false;
         }
        public boolean login(Scanner Input){
            System.out.println("Enter username: ");
            String username = Input.nextLine();
            System.out.println("Enter password: ");
            String password = Input.nextLine();
            
            for(User u:users){
                if(u.getUsername().equals(username)&& u.getPassword().equals(password)){
                    System.out.println("Welcome"+username+"great to see you again\n");
                    return true;
                }
            }
            System.out.println("Incorrect username or password.\n");
            return false;
  }
}         
         
     

