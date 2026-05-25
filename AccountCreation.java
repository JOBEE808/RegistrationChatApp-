


import java.util.regex.Pattern;
import java.util.Scanner;

public class AccountCreation {
    
    
     // Validates username: must contain underscore and be no more than 5 characters
     
    public static String validateUsername(String username) {
        if (username.contains("_") && username.length() <= 5) {
            return "Username successfully captured";
        } else {
            return "Username is not correctly formatted, please ensure that your username contain an underscore and is no more than five characters in length";
        }
    }
    // Validates password complexity:
     // At least 8 characters long
     // Contains at least one capital letter
     // Contains at least one number
     // Contains at least one special character
     
    public static String validatePassword(String password) {
        // Check length
        if (password.length() < 8) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character";
        }
        
        // Check for capital letter
        if (!password.matches(".*[A-Z].*")) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character";
        }
        
        // Check for number
        if (!password.matches(".*[0-9].*")) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character";
        }
        
        // Check for special character
        if (!password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\",./<>?].*")) {
            return "Password is not correctly formatted, please ensure that the password contains at least eight characters, a capital letter, a number, and a special character";
        }
        
        return "Password successfully captured";
    }
    
    
     // Validates South African cellphone number format
     // Reference: South African phone numbering plan - country code +27, followed by 9 digits
     // Regular expression validates: +27 followed by up to 10 characters total
     
    public static String validateCellphone(String cellphone) {
        // Pattern for South African cellphone: +27 followed by 9 digits 
        // Matches +27 country code followed by up to 9 digits
        Pattern pattern = Pattern.compile("^\\+27\\d{1,9}$");
        
        if (pattern.matcher(cellphone).matches()) {
            return "Cellphone number successfully added.";
        } else {
            return "Cellphone number incorrectly formatted or does not contain international code.";
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Input username
        System.out.print("Enter username: ");
        String username = scanner.nextLine();
        System.out.println(validateUsername(username));
        
        // Input password
        System.out.print("Enter password: ");
        String password = scanner.nextLine();
        System.out.println(validatePassword(password));
        
        // Input cellphone number
        System.out.print("Enter cellphone number (format: +27XXXXXXXXX): ");
        String cellphone = scanner.nextLine();
        System.out.println(validateCellphone(cellphone));
        
        scanner.close();
    }
}