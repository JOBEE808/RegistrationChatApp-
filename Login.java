
public class Login {
    private String username;
    private String password;
    private String cellPhoneNumber;
    private String loginStatus;

    public Login(String username, String password, String cellPhoneNumber) {
        this.username = username;
        this.password = password;
        this.cellPhoneNumber = cellPhoneNumber;
        this.loginStatus = "Not Logged In";
    }

    /**
     * Checks if username is valid (not null, not empty, at least 3 characters)
     * @return true if username is valid, false otherwise
     */
    public boolean checkUserName() {
        return username != null && !username.isEmpty() && username.length() >= 3;
    }

     // Checks if password meets complexity requirements
     // Must contain at least 8 characters, 1 uppercase, 1 lowercase, 1 digit, 1 special character
     
    public boolean checkPasswordComplexity() {
        if (password == null || password.length() < 8) {
            return false;
        }
        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasLowercase = password.matches(".*[a-z].*");
        boolean hasDigit = password.matches(".*\\d.*");
        boolean hasSpecialChar = password.matches(".*[!@#$%^&*()_+=-].*");

        return hasUppercase && hasLowercase && hasDigit && hasSpecialChar;
    }

     // Checks if cell phone number is valid (10 digits)
     
    public boolean checkCellPhoneNumber() {
        return cellPhoneNumber != null && cellPhoneNumber.matches("\\d{10}");
    }

     // Registers a user if all validation checks pass
     
    public String registerUser() {
        if (!checkUserName()) {
            return "Registration failed: Invalid username";
        }
        if (!checkPasswordComplexity()) {
            return "Registration failed: Password does not meet complexity requirements";
        }
        if (!checkCellPhoneNumber()) {
            return "Registration failed: Invalid cell phone number";
        }
        loginStatus = "Registered";
        return "User registered successfully";
    }

    
     // Logs in a user if credentials are valid
     
    public boolean loginUser() {
        if (checkUserName() && checkPasswordComplexity()) {
            loginStatus = "Logged In";
            return true;
        }
        loginStatus = "Login Failed";
        return false;
    }

     // Returns the current login status
     
    public String returnLoginStatus() {
        return loginStatus;
    }  
}

