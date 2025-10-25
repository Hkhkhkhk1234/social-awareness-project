// created by: Jason
// tested by: Wong Shan Yan, Danial, Hannah

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.function.Consumer;
import java.util.regex.Pattern;

/**
 * LoginPanel class provides a complete user authentication interface using Java Swing.
 * This panel handles both user login and registration functionality with persistent
 * data storage in CSV format. It implements the ILoginPanel interface to ensure
 * proper separation of concerns and testability.
 * 
 * Features:
 * - User login and registration
 * - Input validation with regex patterns
 * - Persistent storage via CSV files
 * - Modern UI with custom styling
 * - Error handling and user feedback
 * - Keyboard shortcuts (Enter key support)
 * 
 */
public class LoginPanel extends JPanel implements ILoginPanel {
    
    // ========== CONSTANTS AND CONFIGURATION ==========
    
    /** CSV file name for storing user data persistently */
    private static final String CSV_FILE = "users.csv";
    
    /** Standard size for input fields (width x height) */
    private static final Dimension FIELD_SIZE = new Dimension(550, 45);
    
    /** Standard size for buttons (width x height) */
    private static final Dimension BUTTON_SIZE = new Dimension(280, 45);
    
    /** Orange color used for primary button styling */
    private static final Color ORANGE_COLOR = new Color(255, 140, 0);
    
    /** Font for form labels - bold Arial 14pt */
    private static final Font LABEL_FONT = new Font("Arial", Font.BOLD, 14);
    
    /** Font for buttons - bold Arial 16pt */
    private static final Font BUTTON_FONT = new Font("Arial", Font.BOLD, 16);
    
    /** Regex pattern for username validation: 3-20 characters, alphanumeric and underscore only */
    private static final Pattern USERNAME_PATTERN = Pattern.compile("^[a-zA-Z0-9_]{3,20}$");
    
    /** Minimum password length requirement */
    private static final int MIN_PASSWORD_LENGTH = 4;
    
    // ========== UI COMPONENTS ==========
    
    /** Text field for username input */
    private JTextField usernameField;
    
    /** Password field for secure password input */
    private JPasswordField passwordField;
    
    /** Button to trigger login process */
    private JButton loginButton;
    
    /** Button to trigger user registration */
    private JButton signupButton;
    
    /** Label to display status messages and error feedback */
    private JLabel statusLabel;
    
    // ========== DATA AND CALLBACKS ==========
    
    /** ArrayList to store all registered users in memory */
    private ArrayList<User> users = new ArrayList<>();
    
    /** Callback function executed when login is successful */
    private Consumer<String> onLoginSuccess;
    
    /**
     * Constructor initializes the LoginPanel with all necessary components and functionality.
     * Sets up the UI, loads existing user data, and configures event handlers.
     * 
     * @param onLoginSuccess Callback function that receives the username upon successful login
     */
    public LoginPanel(Consumer<String> onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
        
        // Load existing users from CSV file at startup
        loadUsers();
        
        // Initialize all UI components with proper styling
        initializeComponents();
        
        // Set up the panel layout and component arrangement
        setupLayout();
        
        // Configure event handlers for user interactions
        setupEventHandlers();
    }
    
    /**
     * Initialize all UI components with proper styling, fonts, and dimensions.
     * This method creates and configures all form fields, buttons, and labels.
     */
    private void initializeComponents() {
        // ========== USERNAME FIELD SETUP ==========
        usernameField = new JTextField();
        usernameField.setMaximumSize(FIELD_SIZE);       // Limit maximum size for layout
        usernameField.setPreferredSize(FIELD_SIZE);     // Set preferred size for consistent appearance
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT); // Left-align within container
        usernameField.setFont(new Font("Arial", Font.PLAIN, 14)); // Set readable font
        
        // ========== PASSWORD FIELD SETUP ==========
        passwordField = new JPasswordField();
        passwordField.setMaximumSize(FIELD_SIZE);       // Match username field dimensions
        passwordField.setPreferredSize(FIELD_SIZE);
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);
        passwordField.setFont(new Font("Arial", Font.PLAIN, 14)); // Consistent font with username
        
        // ========== BUTTON SETUP ==========
        // Primary login button with orange background
        loginButton = new JButton("Login");
        setupButton(loginButton, ORANGE_COLOR, Color.BLACK);
        
        // Secondary signup button with inverted colors
        signupButton = new JButton("Sign Up");
        setupButton(signupButton, Color.BLACK, ORANGE_COLOR);
        
        // ========== STATUS LABEL SETUP ==========
        // Label for displaying feedback messages to user
        statusLabel = new JLabel(" "); // Start with space to maintain layout height
        statusLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 12)); // Smaller italic font for status
        statusLabel.setForeground(Color.RED); // Default to red for error messages
    }
    
    /**
     * Configure button properties including size, colors, fonts, and cursor behavior.
     * This method standardizes button appearance across the application.
     * 
     * @param button The JButton to configure
     * @param background Background color for the button
     * @param foreground Text color for the button
     */
    private void setupButton(JButton button, Color background, Color foreground) {
        button.setMaximumSize(BUTTON_SIZE);     // Set consistent button size
        button.setPreferredSize(BUTTON_SIZE);
        button.setAlignmentX(Component.LEFT_ALIGNMENT); // Align with other components
        button.setFont(BUTTON_FONT);            // Use consistent button font
        button.setBackground(background);       // Set background color
        button.setForeground(foreground);       // Set text color
        button.setFocusPainted(false);          // Remove focus border for cleaner look
        button.setBorderPainted(true);          // Keep button border visible
        button.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Show hand cursor on hover
    }
    
    /**
     * Setup the panel layout using BoxLayout for vertical arrangement.
     * Adds all components with appropriate spacing and padding.
     */
    private void setupLayout() {
        // Use vertical BoxLayout for top-to-bottom component arrangement
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        // Add padding around the entire panel
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // ========== ADD COMPONENTS WITH SPACING ==========
        add(Box.createVerticalStrut(50));       // Top spacing
        
        // Username section
        add(createLabel("Username:"));          // Username label
        add(Box.createVerticalStrut(5));        // Small gap between label and field
        add(usernameField);                     // Username input field
        add(Box.createVerticalStrut(20));       // Spacing between sections
        
        // Password section
        add(createLabel("Password:"));          // Password label
        add(Box.createVerticalStrut(5));        // Small gap between label and field
        add(passwordField);                     // Password input field
        add(Box.createVerticalStrut(10));       // Small gap before status
        
        // Status message area
        add(statusLabel);                       // Status/error message display
        add(Box.createVerticalStrut(90));       // Large gap before buttons
        
        // Button section
        add(loginButton);                       // Primary login button
        add(Box.createVerticalStrut(10));       // Gap between buttons
        add(signupButton);                      // Secondary signup button
    }
    
    /**
     * Setup event handlers for user interactions including button clicks and keyboard events.
     * Configures both mouse and keyboard interactions for better user experience.
     */
    private void setupEventHandlers() {
        // ========== BUTTON EVENT HANDLERS ==========
        
        // Login button click handler
        loginButton.addActionListener(this::handleLogin);
        
        // Signup button click handler  
        signupButton.addActionListener(this::handleSignup);
        
        // ========== KEYBOARD EVENT HANDLERS ==========
        
        // Allow Enter key to trigger login when focus is on password field
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    handleLogin(null); // Trigger login on Enter key
                }
            }
        });
        
        // Clear status message when user starts typing in username field
        usernameField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                clearStatusMessage(); // Remove any existing error/status messages
            }
        });
        
        // Clear status message when user starts typing in password field
        passwordField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                clearStatusMessage(); // Remove any existing error/status messages
            }
        });
    }
    
    /**
     * Handle the login process including input validation and user authentication.
     * This method is called when user clicks login button or presses Enter.
     * 
     * @param e ActionEvent from button click (may be null for keyboard events)
     */
    private void handleLogin(ActionEvent e) {
        // ========== GET USER INPUT ==========
        String username = usernameField.getText().trim(); // Remove leading/trailing whitespace
        String password = new String(passwordField.getPassword()).trim(); // Convert char array to string
        
        // ========== INPUT VALIDATION ==========
        if (!validateLoginInput(username, password)) {
            return; // Exit if validation fails (error message already shown)
        }
        
        // ========== AUTHENTICATION ==========
        // Use interface method for authentication to maintain separation of concerns
        if (authenticateUser(username, password)) {
            // Login successful
            setStatusMessage("Login successful!", false); // Show success message in green
            
            // Show success message briefly before transitioning to next screen
            Timer timer = new Timer(1500, _ -> {
                clearFields(); // Clear input fields for security
                
                // Execute callback if provided (typically transitions to main application)
                if (onLoginSuccess != null) {
                    onLoginSuccess.accept(username);
                }
            });
            timer.setRepeats(false); // Execute only once
            timer.start();
            
        } else {
            // Login failed
            setStatusMessage("Invalid username or password.", true); // Show error message
            passwordField.setText(""); // Clear password field for security
        }
    }
    
    /**
     * Handle the user registration process including validation and data persistence.
     * This method is called when user clicks the signup button.
     * 
     * @param e ActionEvent from button click
     */
    private void handleSignup(ActionEvent e) {
        // ========== GET USER INPUT ==========
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();
        
        // ========== INPUT VALIDATION ==========
        if (!validateSignupInput(username, password)) {
            return; // Exit if validation fails (error message already shown)
        }
        
        // ========== USER REGISTRATION ==========
        // Use interface method for registration
        if (registerUser(username, password)) {
            // Registration successful - attempt to save to file
            boolean saved = saveUsers();
            
            if (saved) {
                // Successfully saved to file
                setStatusMessage("Registration successful! You can now login.", false);
                System.out.println("User registered and saved to file: " + username);
            } else {
                // Registered in memory but file save failed
                setStatusMessage("Registration successful! (Warning: Could not save to file)", false);
                System.out.println("User registered in memory only: " + username);
            }
            
            clearFields(); // Clear input fields after successful registration
            
        } else {
            // Registration failed - username already exists
            setStatusMessage("Username already exists. Please choose another.", true);
        }
    }
    
    /**
     * Validate user input for login process.
     * Ensures both username and password are provided.
     * 
     * @param username The username to validate
     * @param password The password to validate
     * @return true if input is valid, false otherwise
     */
    private boolean validateLoginInput(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) {
            setStatusMessage("Please enter both username and password.", true);
            return false;
        }
        return true;
    }
    
    /**
     * Validate user input for registration process with enhanced security checks.
     * Performs comprehensive validation including format checks and security requirements.
     * 
     * @param username The username to validate
     * @param password The password to validate
     * @return true if input meets all requirements, false otherwise
     */
    private boolean validateSignupInput(String username, String password) {
        // ========== EMPTY FIELD CHECK ==========
        if (username.isEmpty() || password.isEmpty()) {
            setStatusMessage("Username and password cannot be empty.", true);
            return false;
        }
        
        // ========== USERNAME FORMAT VALIDATION ==========
        if (!isValidUsername(username)) {
            setStatusMessage("Username must be 3-20 characters (letters, numbers, underscore only).", true);
            return false;
        }
        
        // ========== PASSWORD LENGTH VALIDATION ==========
        if (!isValidPassword(password)) {
            setStatusMessage("Password must be at least " + MIN_PASSWORD_LENGTH + " characters long.", true);
            return false;
        }
        
        // ========== CSV COMPATIBILITY CHECK ==========
        // Prevent commas in passwords to avoid CSV parsing issues
        if (password.contains(",")) {
            setStatusMessage("Password cannot contain commas.", true);
            return false;
        }
        
        return true; // All validation checks passed
    }
    
    /**
     * Load user data from CSV file with comprehensive error handling.
     * This method reads the CSV file and populates the users ArrayList.
     * File format: username,password,highscore
     */
    private void loadUsersFromCSV() {
        users.clear(); // Clear existing users before loading
        
        // ========== FILE EXISTENCE CHECK ==========
        if (!Files.exists(Paths.get(CSV_FILE))) {
            System.out.println("User data file not found. Starting with empty user list.");
            return;
        }
        
        // ========== FILE READING WITH ERROR HANDLING ==========
        try (BufferedReader reader = new BufferedReader(new FileReader(CSV_FILE))) {
            String line;
            int lineNumber = 0;
            
            // Read file line by line
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                line = line.trim(); // Remove whitespace
                
                if (line.isEmpty()) continue; // Skip empty lines
                
                // ========== CSV PARSING ==========
                String[] parts = line.split(",", 3); // Limit to 3 parts to handle commas in passwords
                
                if (parts.length == 3) {
                    try {
                        // Extract user data from CSV parts
                        String username = parts[0].trim();
                        String password = parts[1].trim();
                        int score = Integer.parseInt(parts[2].trim());
                        
                        // Validate data before adding to list
                        if (!username.isEmpty() && !password.isEmpty()) {
                            users.add(new User(username, password, score));
                        }
                        
                    } catch (NumberFormatException ex) {
                        // Handle invalid score format
                        System.err.println("Invalid score format at line " + lineNumber + ": " + line);
                    }
                } else {
                    // Handle invalid CSV format
                    System.err.println("Invalid format at line " + lineNumber + ": " + line);
                }
            }
            
            System.out.println("Loaded " + users.size() + " users from " + CSV_FILE);
            
        } catch (IOException e) {
            System.err.println("Error reading user data: " + e.getMessage());
        }
    }
    
    /**
     * Save user data to CSV file with comprehensive error handling and backup functionality.
     * Creates a backup of existing data before attempting to save new data.
     * 
     * @return true if save was successful, false otherwise
     */
    private boolean saveUsersToCSV() {
        try {
            // ========== DIRECTORY PERMISSION CHECK ==========
            File currentDir = new File(".");
            if (!currentDir.canWrite()) {
                System.err.println("Cannot write to current directory: " + currentDir.getAbsolutePath());
                return false;
            }
            
            // ========== BACKUP CREATION ==========
            File csvFile = new File(CSV_FILE);
            if (csvFile.exists()) {
                try {
                    // Create backup of existing file before overwriting
                    Files.copy(Paths.get(CSV_FILE), Paths.get(CSV_FILE + ".backup"));
                    System.out.println("Backup created: " + CSV_FILE + ".backup");
                } catch (IOException e) {
                    System.err.println("Warning: Could not create backup: " + e.getMessage());
                    // Continue anyway - backup failure shouldn't stop the save operation
                }
            }
            
            // ========== FILE WRITING ==========
            try (PrintWriter writer = new PrintWriter(new FileWriter(CSV_FILE))) {
                // Write each user as a CSV line
                for (User user : users) {
                    // Ensure password is not null to avoid NullPointerException
                    String safePassword = user.getPassword() != null ? user.getPassword() : "";
                    String line = user.getUsername() + "," + safePassword + "," + user.getHighScore();
                    writer.println(line);
                    System.out.println("Writing: " + line); // Debug output for troubleshooting
                }
                writer.flush(); // Ensure all data is written to disk
            }
            
            // ========== FILE VERIFICATION ==========
            if (csvFile.exists() && csvFile.length() > 0) {
                System.out.println("User data saved successfully to: " + csvFile.getAbsolutePath());
                System.out.println("File size: " + csvFile.length() + " bytes");
                return true;
            } else {
                System.err.println("File was not created or is empty");
                return false;
            }
            
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
            e.printStackTrace();
            return false;
        } catch (SecurityException e) {
            System.err.println("Security error - no permission to write file: " + e.getMessage());
            return false;
        } catch (Exception e) {
            System.err.println("Unexpected error saving user data: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
    
    /**
     * Create a consistently formatted label for form fields.
     * 
     * @param text The text to display on the label
     * @return A properly configured JLabel
     */
    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setAlignmentX(Component.LEFT_ALIGNMENT); // Align with other components
        label.setFont(LABEL_FONT);                     // Use consistent label font
        return label;
    }
    
    // ========================================================================
    // INTERFACE IMPLEMENTATION METHODS
    // These methods implement the ILoginPanel interface contract
    // ========================================================================
    
    /**
     * Authenticate user credentials against stored user data.
     * 
     * @param username The username to authenticate
     * @param password The password to verify
     * @return true if credentials are valid, false otherwise
     */
    @Override
    public boolean authenticateUser(String username, String password) {
        // Search through all users for matching credentials
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return true; // Found matching user
            }
        }
        return false; // No matching user found
    }
    
    /**
     * Register a new user if username doesn't already exist.
     * 
     * @param username The username for the new user
     * @param password The password for the new user
     * @return true if registration was successful, false if username already exists
     */
    @Override
    public boolean registerUser(String username, String password) {
        if (userExists(username)) {
            return false; // Username already taken
        }
        
        // Add new user with initial score of 0
        users.add(new User(username, password, 0));
        return true;
    }
    
    /**
     * Check if a username already exists in the system.
     * 
     * @param username The username to check
     * @return true if username exists, false otherwise
     */
    @Override
    public boolean userExists(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return true; // Username found
            }
        }
        return false; // Username not found
    }
    
    /**
     * Get a copy of all registered users.
     * Returns a new ArrayList to prevent external modification of internal data.
     * 
     * @return A copy of the users list
     */
    @Override
    public ArrayList<User> getUsers() {
        return new ArrayList<>(users); // Return defensive copy
    }
    
    /**
     * Load users from persistent storage.
     * 
     * @return true if loading was successful, false otherwise
     */
    @Override
    public boolean loadUsers() {
        try {
            loadUsersFromCSV();
            return true;
        } catch (Exception e) {
            System.err.println("Error loading users: " + e.getMessage());
            return false;
        }
    }
    
    /**
     * Save users to persistent storage.
     * 
     * @return true if saving was successful, false otherwise
     */
    @Override
    public boolean saveUsers() {
        return saveUsersToCSV();
    }
    
    /**
     * Validate username format using regex pattern.
     * 
     * @param username The username to validate
     * @return true if username format is valid, false otherwise
     */
    @Override
    public boolean isValidUsername(String username) {
        return USERNAME_PATTERN.matcher(username).matches();
    }
    
    /**
     * Validate password meets minimum security requirements.
     * 
     * @param password The password to validate
     * @return true if password meets requirements, false otherwise
     */
    @Override
    public boolean isValidPassword(String password) {
        return password.length() >= MIN_PASSWORD_LENGTH;
    }
    
    /**
     * Clear all input fields for security and user experience.
     */
    @Override
    public void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
    }
    
    /**
     * Set status message with appropriate color coding.
     * 
     * @param message The message to display
     * @param isError true for error messages (red), false for success messages (green)
     */
    @Override
    public void setStatusMessage(String message, boolean isError) {
        statusLabel.setText(message);
        if (isError) {
            statusLabel.setForeground(Color.RED);    // Red for errors
        } else {
            statusLabel.setForeground(Color.GREEN);  // Green for success
        }
    }
    
    /**
     * Clear the status message display.
     */
    @Override
    public void clearStatusMessage() {
        statusLabel.setText(" "); // Use space to maintain layout height
    }
    
    /**
     * Set the callback function for successful login events.
     * 
     * @param onLoginSuccess Callback function that receives the username
     */
    @Override
    public void setOnLoginSuccess(Consumer<String> onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
    }
    
    // ========================================================================
    // LEGACY METHODS
    // These methods are kept for backward compatibility with existing code
    // ========================================================================
    
    /**
     * Set status message with specific color (legacy method).
     * Provided for backward compatibility with older code.
     * 
     * @param message The message to display
     * @param color The color for the message text
     */
    //private void setStatus(String message, Color color) {
      //  statusLabel.setText(message);
      //  statusLabel.setForeground(color);
    //}
    
    /**
     * Clear status message (legacy method).
     * Provided for backward compatibility with older code.
     */
    //private void clearStatus() {
       // clearStatusMessage();
    //}
    
    /**
     * Main method for testing and demonstration purposes.
     * Creates a standalone window with the LoginPanel for development and testing.
     * 
     * @param args Command line arguments (not used)
     */
    public static void main(String[] args) {
        // Use Event Dispatch Thread for Swing operations
        SwingUtilities.invokeLater(() -> {
            try {
                // Try to use system look and feel for better integration
                UIManager.setLookAndFeel(UIManager.getLookAndFeel());
            } catch (Exception e) {
                // Fall back to default look and feel if system L&F fails
                System.out.println("Using default look and feel");
            }
            
            // ========== WINDOW SETUP ==========
            JFrame frame = new JFrame("Login Page");
            
            // Create login panel with success callback
            LoginPanel loginPanel = new LoginPanel(username -> {
                System.out.println("Logged in as: " + username);
                JOptionPane.showMessageDialog(frame, "Welcome, " + username + "!");
            });
            
            // ========== FRAME CONFIGURATION ==========
            frame.add(loginPanel);
            frame.setSize(400, 650);                    // Set window size
            frame.setLocationRelativeTo(null);          // Center on screen
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Exit on close
            frame.setResizable(false);                  // Prevent resizing
            frame.setVisible(true);                     // Make window visible
        });
    }
}