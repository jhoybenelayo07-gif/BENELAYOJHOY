/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package benelayojhoy1;

import java.util.Scanner;

/**
 *
 * @author BED
 */
public class BenelayoJhoy1 {

    /**
     * @param args the command line arguments
     */
    private static final int MAX_USERS = 10;
    private static String[][] users = new String[MAX_USERS][2];
    private static int userCount = 0; 

    public static void main(String[] args) {
        // Initialize Scanner for user input
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            // Display Menu (Inlined from displayMenu())
            System.out.println("\n==== LOGIN SYSTEM ====");
            System.out.println("[1] Login");
            System.out.println("[2] Register");
            System.out.println("[3] Exit");
            System.out.print("Choose an option: ");
            
            if (scanner.hasNextInt()) {
                choice = scanner.nextInt();
                scanner.nextLine();
            } else {
                scanner.nextLine();
                choice = 0;
            }

            switch (choice) {
                case 1:
                    if (userCount == 0) {
                        System.out.println("\nLogin failed: No users are currently registered.");
                        break;
                    }

                    System.out.println("\n--- LOGIN ---");
                    System.out.print("Enter username: ");
                    String inputUsername = scanner.nextLine().trim();
                    System.out.print("Enter password: ");
                    String inputPassword = scanner.nextLine();

                    boolean loggedIn = false;
                    
                    for (int i = 0; i < userCount; i++) {
                        String storedUsername = users[i][0];
                        String storedPassword = users[i][1];

                        if (inputUsername.equals(storedUsername) && inputPassword.equals(storedPassword)) {
                            System.out.println("\nHello, " + storedUsername + "! You have successfully logged in.");
                            loggedIn = true;
                            break;
                        }
                    }

                    if (!loggedIn) {
                        System.out.println("\nInvalid username or password!");
                    }
                    break;
                    
                case 2:
                    if (userCount >= MAX_USERS) {
                        System.out.println("\nRegistration failed: User capacity reached.");
                        break;
                    }

                    System.out.println("\n--- REGISTRATION ---");
                    String username;
                    boolean usernameTaken;
                    
                    while (true) {
                        System.out.print("Enter desired username: ");
                        username = scanner.nextLine().trim();
                        
                        if (username.isEmpty()) {
                            System.out.println("Username cannot be empty.");
                            continue;
                        }

                        usernameTaken = false;
                        for (int i = 0; i < userCount; i++) {
                            if (users[i][0].equals(username)) {
                                usernameTaken = true;
                                break;
                            }
                        }
                        
                        if (usernameTaken) {
                            System.out.println("Username '" + username + "' already exists. Please choose a different one.");
                        } else {
                            break;
                        }
                    }

                    String password;
                    String confirmPassword;

                    while (true) {
                        System.out.print("Enter password: ");
                        password = scanner.nextLine();
                        System.out.print("Confirm password: ");
                        confirmPassword = scanner.nextLine();

                        if (!password.equals(confirmPassword)) {
                            System.out.println("Password and confirmed password do not match. Try again.");
                        } else if (password.isEmpty()) {
                            System.out.println("Password cannot be empty.");
                        } else {
                            break;
                        }
                    }

                    users[userCount][0] = username;
                    users[userCount][1] = password;
                    userCount++;

                    System.out.println("\nRegistration Successful! User '" + username + "' created.");
                    break;
                    
                case 3:
                    System.out.println("\nGoodbye!");
                    break;
                default:
                    System.out.println("\nInvalid option. Please choose 1, 2, or 3.");
            }
        } while (choice != 3);
        
        scanner.close();
    }
}
    
