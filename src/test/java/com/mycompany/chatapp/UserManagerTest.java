/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package com.mycompany.chatapp;

import java.util.Scanner;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Student
 */
public class UserManagerTest {
    
    public UserManagerTest() {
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

    //Test of checkUsername method, of class UserManager.
    @Test
    public void testCheckUsername() {
        assertTrue(UserManager.checkUsername("kyl_1"));
        assertFalse(UserManager.checkUsername("kyle"));
    }

    // Test of checkPassword method, of class UserManager.
     
    @Test
    public void testCheckPassword() {
       assertTrue(UserManager.checkPassword("Pass@123"));
       assertFalse(UserManager.checkPassword("pass@123"));
    }

     // Test of checkPhoneNumber method, of class UserManager.
    @Test
    public void testCheckPhoneNumber() {
        assertTrue(UserManager.checkPhoneNumber("821234567"));
        assertFalse(UserManager.checkPhoneNumber("0821234567"));
    }

    // Test of register method, of class UserManager.
     
    @Test
    public void testRegister() {
      
    }

    /**
     * Test of userExists method, of class UserManager.
     */
    @Test
    public void testUserExists() {
    }

    /**
     * Test of login method, of class UserManager.
     */
    @Test
    public void testLogin() {
      
    }
    
}
