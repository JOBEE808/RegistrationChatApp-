   
import java.util.Scanner;
public class LoginSystem {
     // set privet static final strings
    private static final String CORRECT_USERNAME = "user";
    private static final String CORRECT_PASSWORD = "password";
    private static final String USER_FIRST_NAME = "John";
    private static final String USER_LAST_NAME = "Doe";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter username: ");
        String enteredUsername = scanner.nextLine();
        
        String enteredPassword = scanner.nextLine();
        
         System.out.print("Enter password: ");
       if (enteredUsername.equals(CORRECT_USERNAME) && enteredPassword.equals(CORRECT_PASSWORD)) {
            System.out.println("Welcome " + USER_FIRST_NAME + ", " + USER_LAST_NAME + " it is great to see you again.");
        } else {
            System.out.println("Username or password incorrect, please try again.");
        }
        
        scanner.close();
    }  
}