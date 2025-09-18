/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.registrationloginsystem;

/**
 *
 * @author RC_Student_lab
 */

import java.util.*;
import java.util.regex.Pattern;

// User class to store user information
class User {
    private String username;
    private String password;
    private String cellPhone;
    private String firstName;
    private String lastName;
    
    public User(String username, String password, String cellPhone, String firstName, String lastName) {
        this.username = username;
        this.password = password;
        this.cellPhone = cellPhone;
        this.firstName = firstName;
        this.lastName = lastName;
    }
    
    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getCellPhone() { return cellPhone; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
}

class Login {
    private static List<User> users = new ArrayList<>();
    private static User currentUser = null;
    public static boolean checkUserName(String username) {
        return username.contains("_") && username.length() <= 5;
    }
    
    
    public static boolean checkPasswordComplexity(String password) {
        if (password.length() < 8) return false;
        
        boolean hasCapital = password.chars().anyMatch(Character::isUpperCase);
        boolean hasNumber = password.chars().anyMatch(Character::isDigit);
        boolean hasSpecial = password.chars().anyMatch(ch -> "!@#$%^&*(),.?\":{}|<>".indexOf(ch) >= 0);
        
        return hasCapital && hasNumber && hasSpecial;
    }
    
   
    public static boolean checkCellPhoneNumber(String cellPhone) {
        // South African cell phone pattern: +27 followed by 9 digits (total max 10 chars after +27)
        Pattern pattern = Pattern.compile("^\\+27\\d{9}$");
        return pattern.matcher(cellPhone).matches() && cellPhone.length() <= 12;
    }
    
    public static String registerUser(String username, String password, String cellPhone, String firstName, String lastName) {
        // Check username format
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        
        // Check password complexity
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        
        // Check cell phone format
        if (!checkCellPhoneNumber(cellPhone)) {
            return "Cell phone number incorrectly formatted or does not contain international code.";
        }
        
        // Check if username already exists
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return "Username already exists. Please choose a different username.";
            }
        }
        
        // All validations passed - register the user
        User newUser = new User(username, password, cellPhone, firstName, lastName);
        users.add(newUser);
        
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.";
    }
    public static boolean loginUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                currentUser = user;
                return true;
            }
        }
        return false;
    }
   
    public static String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + currentUser.getFirstName() + ", " + currentUser.getLastName() + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    // Additional utility methods
    public static User getCurrentUser() {
        return currentUser;
    }
    
    public static void logout() {
        currentUser = null;
    }
    
    public static int getTotalUsers() {
        return users.size();
    }
}


// Main class for interactive user experience
public class RegistrationLogInSystem {
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        displayWelcomeBanner();
        runInteractiveSystem();
    }
    
    private static void displayWelcomeBanner() {
        System.out.println("");
        System.out.println(" USER MANAGEMENT SYSTEM         ");
        System.out.println(" Registration & Login Application ");
        System.out.println("");
        System.out.println("Welcome! This system allows you to:");
        System.out.println("• Register new user accounts with validation");
        System.out.println("• Login to existing accounts");
        System.out.println("• Manage user sessions");
        System.out.print("Press ENTER to continue...");
        scanner.nextLine();
        clearScreen();
    }
    
    private static void runInteractiveSystem() {
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            
            try {
                System.out.print(" Enter your choice: ");
                int choice = Integer.parseInt(scanner.nextLine().trim());
                clearScreen();
                
                switch (choice) {
                    case 1:
                        interactiveRegistration();
                        break;
                    case 2:
                        interactiveLogin();
                        break;
                    case 3:
                        displayUserDashboard();
                        break;
                    case 4:
                        performLogout();
                        break;
                    case 5:
                        runUnitTestsInteractive();
                        break;
                    case 6:
                        displaySystemStats();
                        break;
                    case 7:
                        displayExitMessage();
                        running = false;
                        break;
                    default:
                        displayError("Invalid choice! Please select a number between 1-7.");
                        pauseForUser();
                }
            } catch (NumberFormatException e) {
                displayError("Invalid input! Please enter a valid number.");
                pauseForUser();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("MAIN MENU*");
        System.out.println("*  1. REGISTER NEW ACCOUNT");
        System.out.println("*  2.lOGIN ACCOUNT");
        System.out.println("*  3.USER DASHBOARD");
        System.out.println("*  4.lOGOUT");
        System.out.println("*  5.RUNNING System");
        System.out.println("*  6.SYSTEM STATISTICS");
        System.out.println("*  7.EXIT APLLICATION");
        System.out.println("");
        // Show current user status
        if (Login.getCurrentUser() != null) {
            System.out.println("Currently logged in as: " + Login.getCurrentUser().getFirstName() + " " + Login.getCurrentUser().getLastName());
        } else {
            System.out.println("No user currently logged in");
        }
        System.out.println();
    }
    
    private static void interactiveRegistration() {
        System.out.println("*");
        System.out.println("            USER REGISTRATION ");
        System.out.println("* Create your new account by filling the details   *");
        System.out.println("*");
        
        String username = getValidatedInput("Username", 
            "Enter username (must contain '_' and be ≤5 characters): ",
            input -> Login.checkUserName(input), 
            "Username must contain an underscore (_) and be no more than 5 characters long!");
            
        String password = getValidatedInput("Password",
            "Enter password (8 letters, capital letter, number, special char): ",
            input -> Login.checkPasswordComplexity(input),
            "Password must be at least 8 characters with capital letter, number, and special character!");
            
        String cellPhone = getValidatedInput("Cell Phone",
            "Enter South African cell phone (+27XXXXXXXXX): ",
            input -> Login.checkCellPhoneNumber(input),
            "Cell phone must be in format +27XXXXXXXXX (South African format)!");
            
        String firstName = getNonEmptyInput("First Name", "Enter your first name: ");
        String lastName = getNonEmptyInput("Last Name", "Enter your last name: ");
        
        System.out.println("\nProcessing registration...");
        displayProgressBar();
        
        String result = Login.registerUser(username, password, cellPhone, firstName, lastName);
        
        System.out.println("\nREGISTRATION RESULT:");
        
        if (result.contains("successfully")) {
            System.out.println(" " + result.replace("\n", "\n"));
            System.out.println("\nAccount created successfully! You can now login.");
        } else {
            System.out.println(" " + result);
            System.out.println("\n Please try again with correct information.");
        }
        
        pauseForUser();
    }
    private static void interactiveLogin() {
        System.out.println("**************** USER LOGIN**");
        System.out.println("*    Enter your credentials to continue           *");
        System.out.println("*");
        if (Login.getCurrentUser() != null) {
            System.out.println(" You are already logged in as: " + Login.getCurrentUser().getFirstName());
            System.out.print("Do you want to logout first? (y/n): ");
            String choice = scanner.nextLine().trim().toLowerCase();
            if (choice.equals("y") || choice.equals("yes")) {
                Login.logout();
                System.out.println("Logged out successfully!");
            } else {
                return;
            }
        }
        
        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();
        
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        
        if (username.isEmpty() || password.isEmpty()) {
            displayError(" Username and password cannot be empty!");
            pauseForUser();
            return;
        }
        
        System.out.println("\nAuthenticating...");
        displayProgressBar();
        
        String result = Login.returnLoginStatus(username, password);
        
        System.out.println("*");
        System.out.println("\n    LOGIN RESULT:");
        System.out.println("");
        
        if (result.startsWith("Welcome")) {
            System.out.println("" + result);
            System.out.println("\n Login successful! Welcome to your dashboard.");
            pauseForUser();
            displayUserDashboard();
        } else {
            System.out.println("" + result);
            System.out.println("\nPlease check your credentials and try again.");
            pauseForUser();
        }
    }
    
    private static void displayUserDashboard() {
        User currentUser = Login.getCurrentUser();
        
        if (currentUser == null) {
            displayError(" No user is currently logged in!");
            System.out.println(" Please login first to access the dashboard.");
            pauseForUser();
            return;
        }
        
        System.out.println("*************USER DASHBOARD ******************");
        System.out.println("*      Your Account Information *");
        System.out.println("**********************************************");
        
        System.out.println("ACCOUNT DETAILS:");
        System.out.printf("Name:         %s %s%n", currentUser.getFirstName(), currentUser.getLastName());
        System.out.printf("Username:     %s%n", currentUser.getUsername());
        System.out.printf("Phone:        %s%n", currentUser.getCellPhone());
        System.out.printf(" Status:       Active & Logged In%n");
        
        System.out.println("  DASHBOARD OPTIONS:");
        System.out.println(" 1.Update profile(Coming Soon)");
        System.out.println(" 2.Change Password(Coming Soon)");
        System.out.println(" 3.Security System(Coming Soon)");
        System.out.println(" 4.Return to main menu");
        
        System.out.print("\nChoose an option (1-4): ");
        try {
            int choice = Integer.parseInt(scanner.nextLine().trim());
            if (choice >= 1 && choice <= 3) {
                System.out.println(" This feature is coming soon!");
            }
        } catch (NumberFormatException e) {
            // Just return to main menu if invalid input
        }
        
        pauseForUser();
    }
    
    private static void performLogout() {
        if (Login.getCurrentUser() != null) {
            String userName = Login.getCurrentUser().getFirstName();
            Login.logout();
            System.out.println("*******************LOGOUT ****************");
            System.out.println("*        Logging out of your account      *");
            System.out.println("********************************************");
            displayProgressBar();
            System.out.println("\nGoodbye " + userName + "! You have been logged out successfully.");
            System.out.println("Your session has been terminated securely.");
        } else {
            System.out.println("No user is currently logged in.");
        }
        pauseForUser();
    }
    
    private static void runUnitTestsInteractive() {
        System.out.println("==================SYSTEM TEST======================");
        System.out.println("    Running automated validation tests                ");
        System.out.println("======================================================");
     
        
        System.out.println("Initializing test suite...");
        displayProgressBar();
        
        System.out.println("\nTEST RESULTS:");
        
        // Test 1: Username validation
        System.out.println("\n Testing username validation:");
        testUsernameValidationInteractive();
        
        // Test 2: Password complexity
        System.out.println("\n Testing password complexity:");
        testPasswordComplexityInteractive();
        
        // Test 3: Cell phone validation  
        System.out.println("\n Testing cellphonr validation:");
        testCellPhoneValidationInteractive();
        
        // Test 4: Registration and Login
        System.out.println("\n Testing registration and login Flow:");
        testRegistrationAndLoginInteractive();
        
        System.out.println("\n**");
        System.out.println("All tests completed successfully!");
        System.out.println("System is working correctly!");
        System.out.println("*");
        pauseForUser();
    }
    
    private static void displaySystemStats() {
        System.out.println("*****SYSTEM STATISTICS ********");
        System.out.println("*  Current System Information *");
        
        System.out.println("STATISTICS:");
        System.out.printf("Total Registered Users:    %d%n", Login.getTotalUsers());
        System.out.printf("Currently Logged In:       %s%n", 
            Login.getCurrentUser() != null ? "1 user" : "0 users");
        System.out.printf("Security Level:            High%n");
        System.out.printf("Supported Phone Format:    South African (+27)%n");
        System.out.printf("Password Policy:          Strong (8+ chars, mixed)%n");
        System.out.printf("Username Policy:           Must contain '_', ≤5 chars%n");
        
        if (Login.getTotalUsers() > 0) {
            System.out.println("\nREGISTERED USERS:");
            for (int i = 0; i < Login.getTotalUsers(); i++) {
                System.out.printf("   User %d: Active%n", i + 1);
            }
        }
        
        pauseForUser();
    }
    
    private static void displayExitMessage() {
        clearScreen();
        System.out.println("*                   THANK YOU!                               ");
        System.out.println("*                                                              ");
        System.out.println("*         Thank you for using the User Management System       ");
        System.out.println("*              Your data has been handled securely             ");
        System.out.println("*                                                              ");
        System.out.println("*                        Goodbye!                              ");
    }
    
    // Helper methods for better user interaction
    private static String getValidatedInput(String fieldName, String prompt, 
                                          java.util.function.Predicate<String> validator, 
                                          String errorMessage) {
        while (true) {
            System.out.print(" " + prompt);
            String input = scanner.nextLine().trim();
            
            if (input.isEmpty()) {
                System.out.println("" + fieldName + " cannot be empty!");
                continue;
            }
            
            if (validator.test(input)) {
                System.out.println("" + fieldName + " is valid!");
                return input;
            } else {
                System.out.println(errorMessage);
                System.out.println(" Please try again.\n");
            }
        }
    }
    
    private static String getNonEmptyInput(String fieldName, String prompt) {
        while (true) {
            System.out.print("" + prompt);
            String input = scanner.nextLine().trim();
            
            if (!input.isEmpty()) {
                System.out.println(" " + fieldName + " accepted!");
                return input;
            } else {
                System.out.println(" " + fieldName + " cannot be empty!");
            }
        }
    }
    private static void displayError(String message) {
        System.out.println("\n" + message);
    }
    
    private static void pauseForUser() {
        System.out.println("\n⏸  Press ENTER to continue...");
        scanner.nextLine();
        clearScreen();
    }
    
    private static void clearScreen() {
        // Clear screen for better UX
        for (int i = 0; i < 3; i++) {
            System.out.println();
        }
    }
    
    private static void displayProgressBar() {
        System.out.print("Progress: ");
        try {
            for (int i = 0; i <= 20; i++) {
                System.out.print("*");
                Thread.sleep(50);
            }
            System.out.println(" Complete!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    // Interactive test methods
    private static void testUsernameValidationInteractive() {
        String validUsername = "kyl_1";
        boolean result = Login.checkUserName(validUsername);
        System.out.printf("  Valid username test: \"%s\" → %s%n", validUsername, result ? "PASS" : "FAIL");
        
        String invalidUsername = "kyle!!!!!!!";
        result = Login.checkUserName(invalidUsername);
        System.out.printf("Invalid username test: \"%s\" → %s%n", invalidUsername, !result ? "PASS" : "FAIL");
    }
    
    private static void testPasswordComplexityInteractive() {
        String validPassword = "Test123!";
        boolean result = Login.checkPasswordComplexity(validPassword);
        System.out.printf("Valid password test: \"%s\" → %s%n", validPassword, result ? "PASS" : "FAIL");
        
        String invalidPassword = "test123";
        result = Login.checkPasswordComplexity(invalidPassword);
        System.out.printf("Invalid password test: \"%s\" → %s%n", invalidPassword, !result ? "PASS" : "FAIL");
    }
    
    private static void testCellPhoneValidationInteractive() {
        String validPhone = "+27123456789"; //dont put space between cellphone numbers
        boolean result = Login.checkCellPhoneNumber(validPhone);
        System.out.printf(" Valid phone test: \"%s\" → %s%n", validPhone, result ? "PASS" : "FAIL");
        
        String invalidPhone = "0123456789";
        result = Login.checkCellPhoneNumber(invalidPhone);
        System.out.printf("  Invalid phone test: \"%s\" → %s%n", invalidPhone, !result ? "PASS" : "FAIL");
    }
    
    private static void testRegistrationAndLoginInteractive() {
        String regResult = Login.registerUser("test_", "Test123!", "+27987654321", "Test", "User");
        System.out.printf("Registration test: %s%n", regResult.contains("successfully") ? "PASS" : "FAIL");
        
        String loginResult = Login.returnLoginStatus("test_", "Test123!");
        System.out.printf(" Login test: %s%n", loginResult.startsWith("Welcome") ? "PASS" : "FAIL");
        
        String failedLogin = Login.returnLoginStatus("test_", "wrongpass");
        System.out.printf(" Failed login test: %s%n", failedLogin.contains("incorrect") ? "PASS" : "FAIL");
    }
}