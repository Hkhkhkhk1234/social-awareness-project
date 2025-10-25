import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
// Created by Jason
// Tested by Wong Shan Yan, Danial, Hannah
/**
 * MainApp - Main controller class for the Social Awareness Application
 * 
 * Purpose: Controls the entire application flow and manages screen transitions
 * Features:
 * - User session management (login/logout tracking)
 * - Screen navigation (login → main menu → quiz/learning/leaderboard)
 * - Error handling and user feedback
 * - Window configuration and styling
 */
public class MainApp {
    
    // ========== APPLICATION CONSTANTS ==========
    // These values control the app's appearance and behavior
    
    /** The title shown in the window's title bar */
    private static final String APP_TITLE = "Social Awareness";
    
    /** Window width in pixels (mobile app size) */
    private static final int WINDOW_WIDTH = 360;
    
    /** Window height in pixels (mobile app size) */
    private static final int WINDOW_HEIGHT = 640;
    
    /** Background color for the entire application */
    private static final Color BACKGROUND_COLOR = new Color(248, 249, 250);
    
    // Navigation identifiers - used when returning from other screens to main menu
    /** Identifier when user returns from leaderboard screen */
    private static final String FROM_LEADERBOARD = "fromLeaderboard";
    
    /** Identifier when user returns from learning module screen */
    private static final String FROM_LEARNING_MODULE = "fromLearningModule";
    
    /** Identifier when user returns from quiz screen */
    private static final String FROM_QUIZ = "fromQuiz";
    
    // ========== APPLICATION STATE ==========
    
    /** The main window that contains all screens */
    private static JFrame frame;
    
    /** Username of currently logged-in user (null if no one is logged in) */
    private static String currentUsername;
    
    /**
     * START THE APPLICATION
     * This is the main method that sets up and displays the app window
     */
    public static void launchApp() {
        // Run on the UI thread to prevent threading issues
        SwingUtilities.invokeLater(() -> {
            try {
                // Try to use the operating system's native look (Windows/Mac style)
                UIManager.setLookAndFeel(UIManager.getLookAndFeel());
            } catch (Exception e) {
                // If native look fails, just use Java's default appearance
                System.err.println("Could not set system look and feel: " + e.getMessage());
            }
            
            // Create and configure the main window
            initializeMainFrame();
            
            // Show the login screen first
            launchLogin();
            
            // Make the window visible to the user
            frame.setVisible(true);
        });
    }
    
    /**
     * CREATE AND CONFIGURE THE MAIN WINDOW
     * Sets up window size, position, and basic styling
     */
    private static void initializeMainFrame() {
        // Create the main window with the app title
        frame = new JFrame(APP_TITLE);
        
        // ===== WINDOW BEHAVIOR SETTINGS =====
        frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);        // Set window size
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // Close app when X is clicked
        frame.setLocationRelativeTo(null);                 // Center window on screen
        frame.setResizable(false);                         // Prevent user from resizing window
        
        // ===== VISUAL STYLING =====
        frame.setBackground(BACKGROUND_COLOR);             // Set background color
        
        // Add padding around the window content for better appearance
        frame.getRootPane().setBorder(new EmptyBorder(5, 5, 5, 5));
        
        // Optional: Add application icon (currently commented out)
        try {
            // Uncomment and add your icon file to use:
            // ImageIcon icon = new ImageIcon(MainApp.class.getResource("/icons/app-icon.png"));
            // frame.setIconImage(icon.getImage());
        } catch (Exception e) {
            // If icon loading fails, continue without icon
        }
    }
    
    /**
     * SHOW THE LOGIN SCREEN
     * Creates login form and handles successful login
     */
    public static void launchLogin() {
        try {
            // Create login screen with a callback function
            // The callback runs when user successfully logs in
            LoginPanel loginPanel = new LoginPanel(username -> {
                // This code runs when login succeeds
                if (username != null && !username.trim().isEmpty()) {
                    // Store the logged-in username for later use
                    currentUsername = username.trim();
                    
                    // Log successful login to console (for debugging)
                    System.out.println("User logged in successfully: " + username);
                    
                    // Show welcome message to user
                    SwingUtilities.invokeLater(() -> {
                        JOptionPane.showMessageDialog(
                            frame,
                            "Welcome, " + username + "!\nLogin successful!",
                            "Login Success",
                            JOptionPane.INFORMATION_MESSAGE
                        );
                        
                        // Take user to main menu after successful login
                        launchMainMenu(username);
                    });
                    
                } else {
                    // Login failed - show error message
                    showErrorMessage("Login failed", "Invalid username provided");
                }
            });
            
            // Switch to the login screen
            transitionToPanel(loginPanel);
            
        } catch (Exception e) {
            // If login screen can't be created, show error
            showErrorMessage("Application Error", "Failed to load login screen: " + e.getMessage());
        }
    }
    
    /**
     * SHOW THE MAIN MENU SCREEN
     * Handles navigation from login or returning from other screens
     * 
     * @param usernameOrSource Can be either:
     *                        - Username (when coming from login)
     *                        - Navigation source (when returning from other screens)
     */
    public static void launchMainMenu(String usernameOrSource) {
        try {
            MainMenu menu;
            
            // Check if this is a navigation source (returning from another screen)
            // or an actual username (coming from login)
            if (isNavigationSource(usernameOrSource)) {
                // User is returning from another screen - use stored username
                if (currentUsername == null) {
                    // No user is logged in - send back to login
                    showErrorMessage("Session Error", "No active user session found. Please login again.");
                    launchLogin();
                    return;
                }
                menu = new MainMenu(currentUsername);
                System.out.println("Navigating to main menu for user: " + currentUsername);
            } else {
                // This is a new login - store the username
                currentUsername = usernameOrSource;
                menu = new MainMenu(usernameOrSource);
                System.out.println("Loading main menu for user: " + usernameOrSource);
            }
            
            // Switch to main menu screen
            transitionToPanel(menu);
            
        } catch (Exception e) {
            // If main menu can't be loaded, show error
            showErrorMessage("Navigation Error", "Failed to load main menu: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * SHOW THE QUIZ SCREEN
     * Starts a quiz for the current or specified user
     * 
     * @param username The user taking the quiz (can be null to use current user)
     */
    public static void launchQuiz(String username) {
        try {
            // If no username provided, use the currently logged-in user
            if (username == null || username.trim().isEmpty()) {
                username = currentUsername;
            }
            
            // Make sure someone is logged in
            if (username == null) {
                showErrorMessage("Session Error", "No active user session found");
                launchLogin();
                return;
            }
            
            // Create and show quiz screen
            System.out.println("Launching quiz for user: " + username);
            Quiz quiz = new Quiz(username);
            transitionToPanel(quiz);
            
        } catch (Exception e) {
            // If quiz can't be loaded, show error
            showErrorMessage("Quiz Error", "Failed to load quiz: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * SHOW THE LEARNING MODULE SCREEN
     * Displays educational content to the user
     */
    public static void launchLearningModule() {
        try {
            System.out.println("Launching learning module");
            LearningModule learningModule = new LearningModule();
            transitionToPanel(learningModule);
            
        } catch (Exception e) {
            // If learning module can't be loaded, show error
            showErrorMessage("Learning Module Error", "Failed to load learning module: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    /**
     * SHOW THE LEADERBOARD SCREEN
     * Displays user rankings and scores
     */
    public static void launchLeaderboard() {
        try {
            System.out.println("Launching leaderboard");
            Leaderboard leaderboard = new Leaderboard();
            transitionToPanel(leaderboard);
            
        } catch (Exception e) {
            // If leaderboard can't be loaded, show error
            showErrorMessage("Leaderboard Error", "Failed to load leaderboard: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // ========== SESSION MANAGEMENT METHODS ==========
    // These methods help track who is currently using the app
    
    /**
     * GET CURRENT USER
     * Returns the username of whoever is currently logged in
     * 
     * @return Current username, or null if no one is logged in
     */
    public static String getCurrentUsername() {
        return currentUsername;
    }
    
    /**
     * LOG OUT CURRENT USER
     * Clears the stored username (for logout functionality)
     */
    public static void clearCurrentUser() {
        System.out.println("Clearing user session for: " + currentUsername);
        currentUsername = null;
    }
    
    /**
     * CHECK IF SOMEONE IS LOGGED IN
     * Useful for determining if login is required
     * 
     * @return true if someone is currently logged in, false otherwise
     */
    public static boolean hasActiveSession() {
        return currentUsername != null && !currentUsername.trim().isEmpty();
    }
    
    // ========== HELPER METHODS ==========
    // These are internal methods that support the main functionality
    
    /**
     * SWITCH TO A NEW SCREEN
     * Replaces the current screen with a new one
     * 
     * @param newPanel The new screen to display
     */
    private static void transitionToPanel(JPanel newPanel) {
        if (frame != null && newPanel != null) {
            System.out.println("Transitioning to new panel: " + newPanel.getClass().getSimpleName());
            
            // Replace the current screen with the new one
            frame.setContentPane(newPanel);
            frame.revalidate();  // Recalculate layout
            frame.repaint();     // Redraw the screen
        }
    }
    
    /**
     * CHECK IF STRING IS A NAVIGATION SOURCE
     * Determines if a string represents "returning from another screen"
     * rather than an actual username
     * 
     * @param source The string to check
     * @return true if it's a navigation identifier, false if it's a username
     */
    private static boolean isNavigationSource(String source) {
        return FROM_LEADERBOARD.equals(source) || 
               FROM_LEARNING_MODULE.equals(source) || 
               FROM_QUIZ.equals(source);
    }
    
    // ========== USER MESSAGE METHODS ==========
    // These methods show pop-up messages to the user
    
    /**
     * SHOW ERROR MESSAGE
     * Displays a red error dialog to the user
     * 
     * @param title   The title of the error dialog
     * @param message The error message to show
     */
    private static void showErrorMessage(String title, String message) {
        System.err.println(title + ": " + message); // Also print to console for debugging
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(
                frame, 
                message, 
                title, 
                JOptionPane.ERROR_MESSAGE  // Red X icon
            );
        });
    }
    
    /**
     * SHOW SUCCESS MESSAGE
     * Displays a green success dialog to the user
     * 
     * @param title   The title of the success dialog
     * @param message The success message to show
     */
    public static void showSuccessMessage(String title, String message) {
        System.out.println(title + ": " + message); // Also print to console for debugging
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(
                frame, 
                message, 
                title, 
                JOptionPane.INFORMATION_MESSAGE  // Blue i icon
            );
        });
    }
    
    /**
     * SHOW INFO MESSAGE
     * Displays a blue information dialog to the user
     * 
     * @param title   The title of the info dialog
     * @param message The information message to show
     */
    public static void showInfoMessage(String title, String message) {
        System.out.println(title + ": " + message); // Also print to console for debugging
        SwingUtilities.invokeLater(() -> {
            JOptionPane.showMessageDialog(
                frame, 
                message, 
                title, 
                JOptionPane.INFORMATION_MESSAGE  // Blue i icon
            );
        });
    }
    
    /**
     * GET MAIN WINDOW
     * Returns the main window (useful for centering dialogs)
     * 
     * @return The main JFrame window
     */
    public static JFrame getMainFrame() {
        return frame;
    }
    
    /**
     * PROGRAM ENTRY POINT
     * This method runs when the program starts
     * 
     * @param args Command line arguments (not used in this application)
     */
    public static void main(String[] args) {
        // Enable better text rendering (smoother fonts)
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        
        // Print startup messages to console
        System.out.println("=== Social Awareness Application Starting ===");
        System.out.println("Application initialized successfully");
        
        // Start the application
        launchApp();
    }
}