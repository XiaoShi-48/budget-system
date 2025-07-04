package tryrun;

import java.io.*;
import java.util.Scanner;

public class UserAuth 
{
    private String currentUsername = null;
    private static final String USER_FILE = "users.csv";
    
    // Ensure the file exists
    public UserAuth() 
    {
        File file = new File(USER_FILE);
        try 
        {
            if (file.createNewFile()) 
            {
                System.out.println("User file created: " + file.getName());
            } 
            else 
            {
                System.out.println("User file already exists.");
            }
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }

    // Check if a user exists in the file
    private boolean userExists(String username) 
    {
        try (BufferedReader br = new BufferedReader(new FileReader(USER_FILE))) 
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                String[] userDetails = line.split(",");
                if (userDetails[1].equals(username)) 
                {
                    return true;
                }
            }
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
        return false;
    }
    
    // Register a new user
    public void register() 
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter new user ID: ");
        String userId = input.next();
        input.nextLine();
        System.out.print("Enter new username: ");
        String username = input.nextLine();
        
        if (userExists(username)) 
        {
            System.out.println("Username already exists. Please try again!");
            return;
        }
        
        System.out.print("Enter new password: ");
        String password = input.next();
        System.out.print("Enter your email: ");
        String email = input.next();
        
        try (FileWriter fw = new FileWriter(USER_FILE, true)) 
        {
            fw.write(userId + "," + username + "," + password + "," + email + "\n");
            System.out.println("User registered successfully! Please login to your account.");
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }
    
    // Login a user
    public void login() 
    {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter username: ");
        String username = input.nextLine();
        System.out.print("Enter password: ");
        String password = input.next();
        
        try (BufferedReader br = new BufferedReader(new FileReader(USER_FILE))) 
        {
            String line;
            while ((line = br.readLine()) != null) 
            {
                String[] userDetails = line.split(",");
                if (userDetails[1].equals(username) && userDetails[2].equals(password)) 
                {
                    System.out.println("Login successful");
                    currentUsername = username;
                    return;
                }
            }
            System.out.println("Invalid username or password.");
        } 
        catch (IOException e) 
        {
            e.printStackTrace();
        }
    }

    // Log out the user
    public void logOut() 
    {
        if (currentUsername == null) 
        {
            System.out.println("No user is currently logged in.");
            return;
        }
        currentUsername = null;
        System.out.println("Logged out successfully.");
    }
    
    // Check if a user is logged in
    public boolean isLogIn() 
    {
        return currentUsername != null;
    }
}
