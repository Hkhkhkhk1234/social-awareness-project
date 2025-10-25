// Created by Jason
// Tested by Wong Shan Yan, Danial, Hannah
/**
 * Interface defining the contract for main menu functionality
 * in the Social Awareness Quiz application.
 * 
 * This interface establishes the core methods that any main menu
 * implementation should provide for user interaction and navigation.
 * 
 * Purpose: Serves as a blueprint for main menu screens that handle
 * user authentication, game navigation, and score management.
 */
public interface MainMenuInterface {
    
    // ==================== USER MANAGEMENT ====================
    
    /**
     * Retrieves the username of the currently logged-in user.
     * 
     * Used to: Display personalized welcome messages and identify
     * the active user session for score tracking purposes.
     * 
     * @return String containing the current user's username
     * @throws IllegalStateException if no user is currently logged in
     */
    String getUsername();
    
    // ==================== SCORE MANAGEMENT ====================
    
    /**
     * Fetches the highest quiz score achieved by the current user.
     * 
     * Purpose: Display user's best performance on the main menu
     * to motivate continued engagement and track progress.
     * 
     * @return int representing the user's highest quiz score
     *         Returns 0 if user has never taken a quiz
     */
    int getHighScore();
    
    /**
     * Loads the high score for a specific user from persistent storage.
     * 
     * Implementation note: This method should handle file I/O or
     * database queries to retrieve stored user scores safely.
     * 
     * @param username String containing the target user's username
     *                 Must not be null or empty
     * @return int representing the user's high score
     *         Returns 0 if username not found or no scores recorded
     * @throws IllegalArgumentException if username is null or empty
     */
    int loadHighScore(String username);
    
    /**
     * Updates the displayed high score for the current user.
     * 
     * Typically called: After quiz completion when a new high score
     * is achieved, triggering UI refresh to show the updated value.
     * 
     * @param newScore int representing the new high score to display
     *                 Should be validated as a legitimate score value
     * @throws IllegalArgumentException if newScore is negative
     */
    void updateHighScore(int newScore);
    
    // ==================== NAVIGATION METHODS ====================
    
    /**
     * Initiates the quiz game session for the current user.
     * 
     * Responsibilities:
     * - Validate user is logged in
     * - Initialize quiz state and question pool
     * - Navigate to quiz interface
     * - Handle any pre-quiz setup requirements
     * 
     * Side effects: May modify application state and switch UI screens
     */
    void startQuiz();
    
    /**
     * Opens the learning module interface for educational content.
     * 
     * Purpose: Provides access to study materials, tutorials, or
     * reference content that helps users prepare for quizzes.
     * 
     * Implementation: Should load learning resources and transition
     * to the appropriate educational interface.
     */
    void openLearningModule();
    
    /**
     * Displays the leaderboard showing top quiz scores across all users.
     * 
     * Features should include:
     * - Ranked list of highest scores
     * - Username display for each score
     * - Current user's position highlighting
     * - Refresh capability for updated rankings
     * 
     * Data source: Queries persistent storage for all user scores
     */
    void showLeaderboard();
    
    // ==================== APPLICATION CONTROL ====================
    
    /**
     * Handles the quit/exit action with appropriate user confirmation.
     * 
     * Process flow:
     * 1. Display exit confirmation dialog
     * 2. If confirmed, save any pending data
     * 3. Perform cleanup operations
     * 4. Terminate application gracefully
     * 
     * Safety: Should prevent accidental exits and ensure data integrity
     */
    void handleQuit();
    
    /**
     * Shows a confirmation dialog for the exit action.
     * 
     * Dialog should clearly ask: "Are you sure you want to exit?"
     * with appropriate Yes/No or OK/Cancel options.
     * 
     * @return boolean true if user confirms exit intention
     *                 false if user cancels the exit action
     */
    boolean showExitConfirmation();
    
    // ==================== UI MANAGEMENT ====================
    
    /**
     * Refreshes the user interface to reflect current user data.
     * 
     * Refresh operations include:
     * - Update displayed username
     * - Refresh high score display
     * - Update any dynamic content or user statistics
     * - Ensure UI consistency with current application state
     * 
     * When to call: After login, score updates, or returning from other screens
     */
    void refreshUI();
}