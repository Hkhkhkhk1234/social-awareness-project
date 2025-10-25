import java.util.ArrayList;
import java.util.function.Consumer;
// created by: Hannah
// tested by: Wong Shan Yan, Danial, Jason
/**
 * Interface for Login Panel functionality
 * Defines the contract for login and user management operations
 */
public interface ILoginPanel {
    
    /**
     * Authenticate a user with username and password
     * @param username the username to authenticate
     * @param password the password to authenticate
     * @return true if authentication successful, false otherwise
     */
    boolean authenticateUser(String username, String password);
    
    /**
     * Register a new user with username and password
     * @param username the username for the new user
     * @param password the password for the new user
     * @return true if registration successful, false otherwise (e.g., username already exists)
     */
    boolean registerUser(String username, String password);
    
    /**
     * Check if a username already exists
     * @param username the username to check
     * @return true if username exists, false otherwise
     */
    boolean userExists(String username);
    
    /**
     * Get all registered users
     * @return ArrayList of User objects
     */
    ArrayList<User> getUsers();
    
    /**
     * Load users from persistent storage
     * @return true if loading successful, false otherwise
     */
    boolean loadUsers();
    
    /**
     * Save users to persistent storage
     * @return true if saving successful, false otherwise
     */
    boolean saveUsers();
    
    /**
     * Validate username format
     * @param username the username to validate
     * @return true if username is valid, false otherwise
     */
    boolean isValidUsername(String username);
    
    /**
     * Validate password format
     * @param password the password to validate
     * @return true if password is valid, false otherwise
     */
    boolean isValidPassword(String password);
    
    /**
     * Clear all input fields
     */
    void clearFields();
    
    /**
     * Set status message
     * @param message the message to display
     * @param isError true if this is an error message, false for success
     */
    void setStatusMessage(String message, boolean isError);
    
    /**
     * Clear status message
     */
    void clearStatusMessage();
    
    /**
     * Set the callback function to be called on successful login
     * @param onLoginSuccess callback function that accepts username
     */
    void setOnLoginSuccess(Consumer<String> onLoginSuccess);
}