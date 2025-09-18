/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package com.mycompany.registrationloginsystem;
/**
 *
 * @author RC_Student_lab
 */

import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTestsNGTest {

    @Test
    public void testUsernameValidation() {
        String validUsername = "kyl_1";
        Assert.assertTrue(Login.checkUserName(validUsername), "Valid username should pass");

        String invalidUsername = "kyle!!!!!!!";
        Assert.assertFalse(Login.checkUserName(invalidUsername), "Invalid username should fail");
    }

    @Test
    public void testPasswordComplexity() {
        String validPassword = "Test123!";
        Assert.assertTrue(Login.checkPasswordComplexity(validPassword), "Valid password should pass");

        String invalidPassword = "test123";
        Assert.assertFalse(Login.checkPasswordComplexity(invalidPassword), "Invalid password should fail");
    }

    @Test
    public void testCellPhoneValidation() {
        String validPhone = "+27123456789";
        Assert.assertTrue(Login.checkCellPhoneNumber(validPhone), "Valid phone number should pass");

        String invalidPhone = "0123456789";
        Assert.assertFalse(Login.checkCellPhoneNumber(invalidPhone), "Invalid phone number should fail");
    }

    @Test
    public void testRegistrationAndLogin() {
        String regResult = Login.registerUser("test_", "Test123!", "+27987654321", "Test", "User");
        Assert.assertTrue(regResult.contains("successfully"), "Registration should be successful");

        String loginResult = Login.returnLoginStatus("test_", "Test123!");
        Assert.assertTrue(loginResult.startsWith("Welcome"), "Login should succeed with correct credentials");

        String failedLogin = Login.returnLoginStatus("test_", "wrongpass");
        Assert.assertTrue(failedLogin.contains("incorrect"), "Login should fail with incorrect password");
    }

}
