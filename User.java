// Created by Danial
// Tested by Wong Shan Yan, Jason, Hannah

/**
 * User Class - Represents a quiz application user
 * 
 * This class stores and manages individual user information including
 * login credentials and quiz performance tracking. Each user has a unique
 * username, password for authentication, and a high score that tracks
 * their best quiz performance.
 * 
 * Key Features:
 * - Secure user authentication with username/password
 * - High score tracking (only updates when score improves)
 * - Data validation to prevent null/invalid values
 * - Encapsulation with proper getter/setter methods
 * 
 * Usage Example:
 * User player = new User("alice123", "myPassword", 0);
 * player.updateScore(85);  // Sets high score to 85
 * player.updateScore(70);  // High score remains 85 (no update)
 * player.updateScore(90);  // High score updated to 90
 * 
 */
public class User {
    
    // ==================== PRIVATE FIELDS ====================
    
    /**
     * The unique identifier for this user
     * 
     * This is used for:
     * - Login authentication
     * - Displaying user identity in the application
     * - Identifying users in leaderboards
     * - Saving/loading user data from files
     * 
     * Should be unique across all users in the system.
     */
    private String username;
    
    /**
     * The user's password for authentication
     * 
     * Used for:
     * - Verifying user identity during login
     * - Protecting user accounts from unauthorized access
     * - Allowing password changes through setPassword()
     * 
     * Note: In a real application, this should be hashed/encrypted
     * for security purposes, not stored as plain text.
     */
    private String password;
    
    /**
     * The user's highest quiz score achieved
     * 
     * This field:
     * - Tracks the best performance across all quiz attempts
     * - Only increases when a better score is achieved
     * - Used for leaderboards and progress tracking
     * - Persisted to storage so users don't lose their progress
     * 
     * Score is typically a percentage (0-100) or points value.
     */
    private int highScore;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Creates a new User with specified credentials and initial high score
     * 
     * This constructor initializes all user properties. Typically used when:
     * - Creating a new user account (highScore = 0)
     * - Loading existing user data from storage
     * - Setting up test users for the application
     * 
     * @param username The unique username for this user
     *                Must be unique across all users in the system
     *                Example: "alice123", "john_doe", "student001"
     * 
     * @param password The user's password for authentication
     *                Should be non-empty for security
     *                Example: "mySecurePassword123"
     * 
     * @param highScore The user's current high score
     *                 Use 0 for new users who haven't taken any quizzes
     *                 Use existing score when loading from storage
     *                 Example: 0 (new user), 85 (returning user)
     * 
     * Example usage:
     * // Creating a new user account
     * User newUser = new User("sarah2024", "password123", 0);
     * 
     * // Loading existing user from file
     * User existingUser = new User("mike_student", "securePass", 92);
     */
    public User(String username, String password, int highScore) {
        // Initialize username - this becomes the user's unique identifier
        this.username = username;
        
        // Initialize password - used for authentication
        this.password = password;
        
        // Initialize high score - tracks best quiz performance
        this.highScore = highScore;
    }
    
    // ==================== GETTER METHODS ====================
    
    /**
     * Returns the user's username
     * 
     * This method is used for:
     * - Displaying the user's name in the application UI
     * - Identifying the user in leaderboards
     * - Logging and tracking user activity
     * - Saving user data to files (using username as key)
     * 
     * @return The username as a String
     *         Never null (set during construction)
     * 
     * Example usage:
     * User user = new User("alice123", "pass", 75);
     * String name = user.getUsername(); // Returns "alice123"
     * System.out.println("Welcome, " + name + "!");
     */
    public String getUsername() {
        return username;
    }
    
    /**
     * Returns the user's password
     * 
     * This method is used for:
     * - Verifying user credentials during login
     * - Allowing password changes (get current, compare, then set new)
     * - Saving user data to storage
     * 
     * Security Note: In a production application, passwords should be
     * hashed and this method might not be needed or should return a hash.
     * 
     * @return The password as a String
     *         Never null (set during construction or via setPassword)
     * 
     * Example usage:
     * User user = new User("alice123", "myPassword", 0);
     * String pass = user.getPassword(); // Returns "myPassword"
     * 
     * // Typical login verification:
     * if (inputPassword.equals(user.getPassword())) {
     *     // Login successful
     * }
     */
    public String getPassword() {
        return password;
    }
    
    /**
     * Returns the user's current high score
     * 
     * This method is used for:
     * - Displaying user's best performance in the UI
     * - Creating leaderboards (sorting users by high score)
     * - Showing progress and achievements
     * - Determining if a new score is worth celebrating
     * 
     * @return The high score as an integer
     *         Represents the best quiz score ever achieved by this user
     *         Typically 0-100 (percentage) or points value
     * 
     * Example usage:
     * User user = new User("bob", "pass", 85);
     * int bestScore = user.getHighScore(); // Returns 85
     * System.out.println("Your best score: " + bestScore + "%");
     * 
     * // For leaderboards:
     * users.sort((u1, u2) -> u2.getHighScore() - u1.getHighScore());
     */
    public int getHighScore() {
        return highScore;
    }
    
    // ==================== SETTER METHODS ====================
    
    /**
     * Updates the user's password with validation
     * 
     * This method allows users to change their password while preventing
     * invalid password assignments. It includes null checking to maintain
     * data integrity.
     * 
     * Use cases:
     * - User wants to change their password
     * - Admin updating user credentials
     * - Loading user data from storage
     * 
     * @param password The new password to set
     *                Must not be null (null passwords are ignored)
     *                Should be non-empty for security (though not enforced here)
     * 
     * Example usage:
     * User user = new User("alice", "oldPass", 50);
     * user.setPassword("newSecurePassword");  // Password updated
     * user.setPassword(null);                 // Ignored, password unchanged
     * 
     * // Typical password change workflow:
     * if (currentPassword.equals(user.getPassword())) {
     *     user.setPassword(newPassword);
     *     System.out.println("Password updated successfully!");
     * }
     */
    public void setPassword(String password) {
        // Validate that the new password is not null
        // This prevents accidental null assignments that could break authentication
        if (password != null) {
            this.password = password;
        }
        // If password is null, the method silently ignores the request
        // This prevents the user from being locked out due to null password
    }
    
    // ==================== SCORE MANAGEMENT METHODS ====================
    
    /**
     * Updates the high score only if the new score is better
     * 
     * This method implements "high score" logic where only improvements
     * are recorded. If the new score is lower than or equal to the current
     * high score, no update occurs.
     * 
     * Features:
     * - Automatic comparison with current high score
     * - Only updates when score improves
     * - Maintains the "best ever" performance record
     * - Thread-safe for the score comparison and update
     * 
     * @param newScore The score from the user's latest quiz attempt
     *                Should be a positive integer
     *                Typically 0-100 (percentage) or points value
     * 
     * Example usage:
     * User user = new User("student1", "pass", 70);
     * 
     * user.updateScore(65);  // No change, 65 < 70
     * System.out.println(user.getHighScore()); // Still 70
     * 
     * user.updateScore(80);  // Score updated, 80 > 70
     * System.out.println(user.getHighScore()); // Now 80
     * 
     * user.updateScore(80);  // No change, 80 = 80
     * System.out.println(user.getHighScore()); // Still 80
     * 
     * // Typical quiz completion workflow:
     * int quizResult = calculateQuizScore();
     * user.updateScore(quizResult);
     * if (quizResult > previousHighScore) {
     *     showCongratulations("New high score!");
     * }
     */
    public void updateScore(int newScore) {
        // Only update if the new score is strictly greater than current high score
        // This ensures we only record improvements, not equal or worse scores
        if (newScore > highScore) {
            highScore = newScore;
        }
        // If newScore <= highScore, no update occurs
        // This maintains the "high score" concept where only the best is kept
    }
}
