// Created by Jason
// Tested by Wong Shan Yan, Danial, Hannah
import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.awt.geom.RoundRectangle2D;

/**
 * MainMenu class represents the main interface of the Social Awareness Quiz application.
 * It provides navigation to different modules like quiz, learning, and leaderboard.
 * This class implements the MainMenuInterface to ensure consistent behavior.
 */
public class MainMenu extends JPanel implements MainMenuInterface {
    
    // ========================== STYLING CONSTANTS ==========================
    // These constants define the visual appearance of the application
    
    /** Primary dark blue color used for headers and main elements */
    private static final Color PRIMARY_COLOR = new Color(52, 73, 94);
    
    /** Green color used for the main "Play Quiz" button */
    private static final Color SECONDARY_COLOR = new Color(46, 204, 113);
    
    /** Red color used for the "Quit" button to indicate caution */
    private static final Color ACCENT_COLOR = new Color(231, 76, 60);
    
    /** Light gray background color for the main panel */
    private static final Color BACKGROUND_COLOR = new Color(236, 240, 241);
    
    /** Large, bold font for the main title */
    private static final Font TITLE_FONT = new Font("Segoe UI", Font.BOLD, 25);
    
    /** Medium font for subtitle text like welcome message */
    private static final Font SUBTITLE_FONT = new Font("Segoe UI", Font.PLAIN, 16);
    
    /** Bold font for button text */
    private static final Font BUTTON_FONT = new Font("Segoe UI", Font.BOLD, 16);
    
    // ========================== INSTANCE VARIABLES ==========================
    
    /** The username of the currently logged-in user */
    private final String username;
    
    /** The highest score achieved by this user */
    private int highScore;
    
    // ========================== UI COMPONENTS ==========================
    // These are the main visual elements displayed on the screen
    
    /** Main title label displaying "Social Awareness" */
    private final JLabel titleLabel;
    
    /** Welcome message showing username and best score */
    private final JLabel userLabel;
    
    /** Container panel that holds all the navigation buttons */
    private final JPanel buttonPanel;
    
    /** Button to start the quiz game */
    private final CustomButton playButton;
    
    /** Button to access learning materials */
    private final CustomButton learnButton;
    
    /** Button to view high scores of all users */
    private final CustomButton leaderboardButton;
    
    /** Button to exit the application */
    private final CustomButton quitButton;
    
    /**
     * Constructor: Creates a new MainMenu for the specified user
     * @param username The name of the user who logged in
     */
    public MainMenu(String username) {
        this.username = username;
        // Load the user's highest score from the data file
        this.highScore = loadHighScore(username);
        
        // Create all UI components
        titleLabel = createTitleLabel();
        userLabel = createUserLabel();
        buttonPanel = createButtonPanel();
        
        // Create navigation buttons with different colors and icons
        playButton = new CustomButton("🎮 Play Quiz", SECONDARY_COLOR);
        learnButton = new CustomButton("📚 Learning Module", new Color(52, 152, 219)); // Blue
        leaderboardButton = new CustomButton("🏆 Leaderboard", new Color(155, 89, 182)); // Purple
        quitButton = new CustomButton("❌ Quit", ACCENT_COLOR);
        
        // Set up the visual layout and button functionality
        initializeLayout();
        setupEventListeners();
    }
    
    // ========================== INTERFACE IMPLEMENTATIONS ==========================
    // These methods fulfill the contract defined by MainMenuInterface
    
    /**
     * Returns the current user's username
     * @return The username string
     */
    @Override
    public String getUsername() {
        return username;
    }
    
    /**
     * Returns the current user's highest score
     * @return The high score as an integer
     */
    @Override
    public int getHighScore() {
        return highScore;
    }
    
    /**
     * Loads the user's highest score from the users.csv file
     * @param username The username to search for
     * @return The user's high score, or 0 if not found or error occurs
     */
    @Override
    public int loadHighScore(String username) {
        try (BufferedReader reader = new BufferedReader(new FileReader("users.csv"))) {
            String line;
            // Read each line of the CSV file
            while ((line = reader.readLine()) != null) {
                // Split line by comma (CSV format: username,password,score)
                String[] parts = line.split(",");
                // Check if line has enough parts and username matches
                if (parts.length >= 3 && parts[0].trim().equals(username.trim())) {
                    // Parse and return the score (third column)
                    return Integer.parseInt(parts[2].trim());
                }
            }
        } catch (Exception e) {
            // Print error message if file reading fails
            System.err.println("Error loading high score for user '" + username + "': " + e.getMessage());
        }
        // Return 0 if user not found or error occurred
        return 0;
    }
    
    /**
     * Launches the quiz game for the current user
     */
    @Override
    public void startQuiz() {
        MainApp.launchQuiz(username);
    }
    
    /**
     * Opens the learning module window
     */
    @Override
    public void openLearningModule() {
        MainApp.launchLearningModule();
    }
    
    /**
     * Shows the leaderboard with all users' scores
     */
    @Override
    public void showLeaderboard() {
        MainApp.launchLeaderboard();
    }
    
    /**
     * Handles the quit action with confirmation dialog
     */
    @Override
    public void handleQuit() {
        // Show confirmation dialog before quitting
        if (showExitConfirmation()) {
            System.exit(0); // Close the entire application
        }
    }
    
    /**
     * Refreshes the user interface with updated information
     * Useful after returning from quiz to update high score
     */
    @Override
    public void refreshUI() {
        // Reload high score from file in case it was updated
        this.highScore = loadHighScore(username);
        // Update the welcome message with new score
        userLabel.setText(String.format("Welcome, %s! | Best Score: %d", 
                                       username, highScore));
        // Trigger a visual refresh
        repaint();
    }
    
    /**
     * Updates the displayed high score if the new score is better
     * @param newScore The score just achieved by the user
     */
    @Override
    public void updateHighScore(int newScore) {
        if (newScore > this.highScore) {
            this.highScore = newScore;
            // Update the display immediately
            userLabel.setText(String.format("Welcome back, %s! | Best Score: %d", 
                                           username, highScore));
            repaint();
        }
    }
    
    /**
     * Shows a confirmation dialog asking if user really wants to quit
     * @return true if user confirmed exit, false otherwise
     */
    @Override
    public boolean showExitConfirmation() {
        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to quit?",
            "Confirm Exit",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE
        );
        
        return choice == JOptionPane.YES_OPTION;
    }
    
    // ========================== PRIVATE LAYOUT METHODS ==========================
    // These methods handle the visual arrangement of components
    
    /**
     * Sets up the main layout structure of the panel
     * Uses BorderLayout: header at top, buttons in center, footer at bottom
     */
    private void initializeLayout() {
        setLayout(new BorderLayout());
        setBackground(BACKGROUND_COLOR);
        
        // Create header with gradient background containing title and welcome message
        JPanel headerPanel = createHeaderPanel();
        
        // Configure the button panel with proper spacing
        setupButtonPanel();
        
        // Arrange all components in the main panel
        add(headerPanel, BorderLayout.NORTH);    // Top section
        add(buttonPanel, BorderLayout.CENTER);   // Middle section
        add(createFooterPanel(), BorderLayout.SOUTH);  // Bottom section
    }
    
    /**
     * Creates the main title label
     * @return JLabel with "Social Awareness" text
     */
    private JLabel createTitleLabel() {
        JLabel label = new JLabel("Social Awareness App", JLabel.CENTER);
        label.setFont(TITLE_FONT);
        label.setForeground(Color.WHITE);  // White text for contrast on dark background
        label.setBorder(BorderFactory.createEmptyBorder(30, 20, 10, 20));
        return label;
    }
    
    /**
     * Creates the user welcome label showing username and best score
     * @return JLabel with personalized welcome message
     */
    private JLabel createUserLabel() {
        String welcomeText = String.format("Welcome, %s! | Best Score: %d", 
                                         username, highScore);
        JLabel label = new JLabel(welcomeText, JLabel.CENTER);
        label.setFont(SUBTITLE_FONT);
        label.setForeground(Color.WHITE);  // White text for contrast
        label.setBorder(BorderFactory.createEmptyBorder(0, 20, 20, 20));
        return label;
    }
    
    /**
     * Creates the header panel with gradient background
     * Contains the title and welcome message
     * @return JPanel with custom gradient painting
     */
    private JPanel createHeaderPanel() {
        JPanel panel = new JPanel(new BorderLayout()) {
            /**
             * Custom paint method to create gradient background
             * @param g Graphics object for drawing
             */
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                // Enable smooth rendering
                g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);
                
                // Create vertical gradient from PRIMARY_COLOR to darker shade
                GradientPaint gradient = new GradientPaint(
                    0, 0, PRIMARY_COLOR,                    // Start color at top
                    0, getHeight(), new Color(44, 62, 80)   // End color at bottom
                );
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };
        
        // Add title in center and welcome message at bottom of header
        panel.add(titleLabel, BorderLayout.CENTER);
        panel.add(userLabel, BorderLayout.SOUTH);
        return panel;
    }
    
    /**
     * Creates the container panel for navigation buttons
     * @return JPanel with vertical BoxLayout
     */
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));  // Stack buttons vertically
        panel.setBackground(BACKGROUND_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 60, 40, 60));  // Add padding around buttons
        return panel;
    }
    
    /**
     * Adds all buttons to the button panel with proper spacing
     * Uses Box.createVerticalGlue() for flexible spacing
     */
    private void setupButtonPanel() {
        // Add flexible space at top to center the button group
        buttonPanel.add(Box.createVerticalGlue());
        
        // Add buttons with fixed spacing between them
        buttonPanel.add(playButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 15)));  // 15px spacing
        buttonPanel.add(learnButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        buttonPanel.add(leaderboardButton);
        buttonPanel.add(Box.createRigidArea(new Dimension(0, 15)));
        buttonPanel.add(quitButton);
        
        // Add flexible space at bottom to center the button group
        buttonPanel.add(Box.createVerticalGlue());
    }
    
    /**
     * Creates the footer panel with copyright information
     * @return JPanel with copyright text
     */
    private JPanel createFooterPanel() {
        JPanel footerPanel = new JPanel(new FlowLayout());
        footerPanel.setBackground(BACKGROUND_COLOR);
        
        // Create copyright label with subtle gray color
        JLabel footerLabel = new JLabel("© 2025 Social Awareness Platform");
        footerLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        footerLabel.setForeground(new Color(127, 140, 141));  // Subtle gray
        
        footerPanel.add(footerLabel);
        footerPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 15, 0));
        
        return footerPanel;
    }
    
    /**
     * Sets up click event listeners for all buttons
     * Each button triggers its corresponding action and plays animation
     */
    private void setupEventListeners() {
        // Play Quiz button - starts the quiz game
        playButton.addActionListener(_ -> {
            playButton.animateClick();  // Visual feedback
            startQuiz();               // Launch quiz
        });
        
        // Learning Module button - opens learning materials
        learnButton.addActionListener(_ -> {
            learnButton.animateClick();
            openLearningModule();
        });
        
        // Leaderboard button - shows high scores
        leaderboardButton.addActionListener(_ -> {
            leaderboardButton.animateClick();
            showLeaderboard();
        });
        
        // Quit button - exits application with confirmation
        quitButton.addActionListener(_ -> {
            quitButton.animateClick();
            handleQuit();
        });
    }
    
    // ========================== CUSTOM BUTTON CLASS ==========================
    
    /**
     * CustomButton is a modern-styled button with hover effects and animations.
     * It extends JButton to provide rounded corners, color transitions, and click animations.
     */
    private class CustomButton extends JButton {
        /** The default color of the button */
        private final Color baseColor;
        
        /** Lighter version of base color for hover effect */
        private final Color hoverColor;
        
        /** Darker version of base color for pressed effect */
        private final Color pressedColor;
        
        /** Flag to track if mouse is hovering over button */
        private boolean isHovered = false;
        
        /** Flag to track if button is currently being pressed */
        private boolean isPressed = false;
        
        /**
         * Creates a new custom button with specified text and color
         * @param text The text to display on the button
         * @param baseColor The primary color of the button
         */
        public CustomButton(String text, Color baseColor) {
            super(text);
            this.baseColor = baseColor;
            // Calculate hover and pressed colors automatically
            this.hoverColor = brightenColor(baseColor, 20);
            this.pressedColor = darkenColor(baseColor, 20);
            
            setupButton();
            setupMouseListeners();
        }
        
        /**
         * Configures the basic button properties and appearance
         */
        private void setupButton() {
            setFont(BUTTON_FONT);
            setForeground(Color.WHITE);  // White text on colored background
            setBackground(baseColor);
            
            // Remove default button styling for custom appearance
            setFocusPainted(false);      // No focus rectangle
            setBorderPainted(false);     // No border
            setContentAreaFilled(false); // No default fill (we'll paint custom)
            setOpaque(false);            // Transparent for custom painting
            
            // Set consistent button size
            Dimension buttonSize = new Dimension(280, 50);
            setPreferredSize(buttonSize);
            setMaximumSize(buttonSize);
            setMinimumSize(buttonSize);
            setAlignmentX(Component.CENTER_ALIGNMENT);  // Center in parent
            
            // Change cursor to hand when hovering
            setCursor(new Cursor(Cursor.HAND_CURSOR));
        }
        
        /**
         * Sets up mouse event listeners for hover and click effects
         */
        private void setupMouseListeners() {
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    isHovered = true;
                    repaint();  // Trigger visual update
                }
                
                @Override
                public void mouseExited(MouseEvent e) {
                    isHovered = false;
                    repaint();
                }
                
                @Override
                public void mousePressed(MouseEvent e) {
                    isPressed = true;
                    repaint();
                }
                
                @Override
                public void mouseReleased(MouseEvent e) {
                    isPressed = false;
                    repaint();
                }
            });
        }
        
        /**
         * Custom paint method to draw the button with rounded corners and effects
         * @param g Graphics object for drawing
         */
        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2d = (Graphics2D) g.create();
            // Enable antialiasing for smooth edges
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            
            // Choose color based on current button state
            Color currentColor = baseColor;
            if (isPressed) {
                currentColor = pressedColor;    // Darker when pressed
            } else if (isHovered) {
                currentColor = hoverColor;      // Lighter when hovered
            }
            
            // Draw the main button background with rounded corners
            g2d.setColor(currentColor);
            g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
            
            // Add subtle drop shadow effect when hovered (but not pressed)
            if (isHovered && !isPressed) {
                g2d.setColor(new Color(0, 0, 0, 30));  // Semi-transparent black
                g2d.fill(new RoundRectangle2D.Float(2, 2, getWidth(), getHeight(), 12, 12));
                // Redraw button on top of shadow
                g2d.setColor(currentColor);
                g2d.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), 12, 12));
            }
            
            g2d.dispose();
            // Call parent method to draw the text
            super.paintComponent(g);
        }
        
        /**
         * Provides visual feedback by briefly showing pressed state
         * Used when button is clicked programmatically
         */
        public void animateClick() {
            // Create a timer that will reset the pressed state after 100ms
            Timer timer = new Timer(100, _ -> {
                isPressed = false;
                repaint();
            });
            timer.setRepeats(false);  // Only run once
            
            // Immediately show pressed state
            isPressed = true;
            repaint();
            timer.start();
        }
        
        /**
         * Creates a brighter version of the given color
         * @param color The original color
         * @param amount How much to brighten (0-255)
         * @return The brightened color
         */
        private Color brightenColor(Color color, int amount) {
            int r = Math.min(255, color.getRed() + amount);
            int g = Math.min(255, color.getGreen() + amount);
            int b = Math.min(255, color.getBlue() + amount);
            return new Color(r, g, b);
        }
        
        /**
         * Creates a darker version of the given color
         * @param color The original color
         * @param amount How much to darken (0-255)
         * @return The darkened color
         */
        private Color darkenColor(Color color, int amount) {
            int r = Math.max(0, color.getRed() - amount);
            int g = Math.max(0, color.getGreen() - amount);
            int b = Math.max(0, color.getBlue() - amount);
            return new Color(r, g, b);
        }
    }
}