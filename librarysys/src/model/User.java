package model;

public class User {
	// **Encapsulation**: Private fields hide the data from outside access

    private String fullName;
    private String email; 
    private String username;
    private String password;
    private String role;

    
 // **Constructor (Abstraction / Initialization)**: Used to initialize objects with required values
   
    public User(String fullName, String email, String username, String password, String role) {
        this.fullName = fullName;
        this.email = email;
        this.username = username;
        this.password = password;
        this.role = role;
    }
    
    
 // **Encapsulation (Getter methods)**: Provides controlled access to 
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getRole() { return role; }
}  