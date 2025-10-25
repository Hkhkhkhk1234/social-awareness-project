// created by Danial
// tested by Wong Shan Yan, Jason, Hannah
import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Leaderboard class - Creates a GUI panel that displays user scores in a ranked table
 * This class shows quiz/game scores, allows searching for specific users, and provides
 * navigation back to the main menu. Scores are loaded from a CSV file.
 */
public class Leaderboard extends JPanel implements LeaderboardInterface {
    
    // ===== DATA STORAGE =====
    private ArrayList<User> users;              // List of all users and their scores
    
    // ===== MAIN UI COMPONENTS =====
    private JTable leaderboardTable;           // Table showing ranked scores
    private JScrollPane scrollPane;            // Scroll pane for the table
    private JScrollPane mainScrollPane;        // Main scroll pane for entire content
    private JButton backButton;                // Button to return to main menu
    private JLabel titleLabel;                 // "LEADERBOARD" header
    private JPanel buttonPanel;                // Panel containing the back button
    
    // ===== SEARCH FUNCTIONALITY COMPONENTS =====
    private JPanel searchPanel;               // Panel containing all search elements
    private JTextField searchField;           // Text input for username search
    private JButton searchButton;             // Button to execute search
    private JButton clearButton;              // Button to clear search results
    private JLabel searchResultLabel;         // Label showing search results/messages
    
    /**
     * Constructor - Creates the leaderboard panel and initializes all components
     */
    public Leaderboard() {
        // Set up the main panel layout and background
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        // Initialize all components and load data
        initializeComponents();
    }
    
    /**
     * Main initialization method - Sets up the entire leaderboard interface
     * This method coordinates the creation of all UI elements in the correct order
     */
    public void initializeComponents() {
        // STEP 1: Load user data from CSV file
        loadUsersFromCSV();
        
        // STEP 2: Sort users by their high scores (highest first)
        sortUsersByScore();
        
        // STEP 3: Create all UI components
        createTitleLabel();                    // Create "LEADERBOARD" header
        createSearchPanel();                   // Create search functionality
        createLeaderboardTable();             // Create the main scores table
        
        // STEP 4: Apply visual styling to the table (must be done AFTER table creation)
        styleTable();
        
        // STEP 5: Create navigation button
        createBackButton();
        
        // STEP 6: Arrange all components with proper scrolling
        arrangeComponentsWithScrolling();
        
        // STEP 7: Handle the case where no data exists
        if (!hasData()) {
            showNoDataMessage();
        }
    }
    
    /**
     * Arranges all components in the main panel with proper scrolling support
     * Creates nested scroll panes to handle different content areas
     */
    private void arrangeComponentsWithScrolling() {
        // Create a panel to hold the search area and table together
        JPanel mainContentPanel = new JPanel(new BorderLayout());
        mainContentPanel.setBackground(Color.WHITE);
        
        // Add search functionality at the top, table in the center
        mainContentPanel.add(searchPanel, BorderLayout.NORTH);
        mainContentPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Create main scroll pane that can scroll the entire content if needed
        mainScrollPane = new JScrollPane(mainContentPanel);
        mainScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        mainScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        mainScrollPane.setBorder(null);                    // Remove border for cleaner look
        mainScrollPane.setPreferredSize(new Dimension(600, 400));
        
        // Arrange main components in the panel:
        // - Title at the top
        // - Scrollable content in the center  
        // - Back button at the bottom
        add(titleLabel, BorderLayout.NORTH);
        add(mainScrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Creates the search functionality panel with input field and buttons
     * Allows users to search for specific usernames in the leaderboard
     */
    private void createSearchPanel() {
        // Main search panel with vertical layout
        searchPanel = new JPanel();
        searchPanel.setLayout(new BoxLayout(searchPanel, BoxLayout.Y_AXIS));
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));
        
        // === SEARCH INPUT ROW ===
        // Panel for the search input elements (label, field, buttons)
        JPanel searchInputPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 0));
        searchInputPanel.setBackground(Color.WHITE);
        searchInputPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        
        // "Search Username:" label
        JLabel searchLabel = new JLabel("Search Username:");
        searchLabel.setFont(new Font("Arial", Font.BOLD, 13));
        searchLabel.setForeground(new Color(255, 140, 0));  // Orange color
        
        // Text input field for username
        searchField = new JTextField(12);
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));
        searchField.setPreferredSize(new Dimension(120, 28));
        
        // Search button - executes the search
        searchButton = new JButton("Search");
        searchButton.setFont(new Font("Arial", Font.BOLD, 11));
        searchButton.setBackground(new Color(255, 140, 0));  // Orange background
        searchButton.setForeground(Color.BLACK);
        searchButton.setPreferredSize(new Dimension(70, 28));
        searchButton.setFocusPainted(false);                 // Remove focus border
        
        // Clear button - resets the search
        clearButton = new JButton("Clear");
        clearButton.setFont(new Font("Arial", Font.BOLD, 11));
        clearButton.setBackground(new Color(128, 128, 128)); // Gray background
        clearButton.setForeground(Color.BLACK);
        clearButton.setPreferredSize(new Dimension(60, 28));
        clearButton.setFocusPainted(false);
        
        // Add all search input elements to the input panel
        searchInputPanel.add(searchLabel);
        searchInputPanel.add(searchField);
        searchInputPanel.add(searchButton);
        searchInputPanel.add(clearButton);
        
        // === SEARCH RESULTS ROW ===
        // Panel for displaying search results or messages
        JPanel searchResultPanel = new JPanel(new BorderLayout());
        searchResultPanel.setBackground(Color.WHITE);
        searchResultPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        
        // Label to show search results (success/failure messages)
        searchResultLabel = new JLabel("", SwingConstants.CENTER);
        searchResultLabel.setFont(new Font("Arial", Font.BOLD, 14));
        searchResultLabel.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        searchResultLabel.setOpaque(true);                   // Allow background coloring
        searchResultLabel.setBackground(Color.WHITE);
        
        searchResultPanel.add(searchResultLabel, BorderLayout.CENTER);
        
        // === ASSEMBLE SEARCH PANEL ===
        // Add both input and result panels to main search panel
        searchPanel.add(searchInputPanel);
        searchPanel.add(Box.createVerticalStrut(5));        // Small gap between sections
        searchPanel.add(searchResultPanel);
        
        // === EVENT LISTENERS ===
        // Search button click handler
        searchButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch();
            }
        });
        
        // Clear button click handler
        clearButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearSearch();
            }
        });
        
        // Enter key in search field also performs search
        searchField.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                performSearch();
            }
        });
    }
    
    /**
     * Executes a search for a username in the leaderboard
     * Shows the user's rank, score, and percentage if found
     */
    private void performSearch() {
        String searchTerm = searchField.getText().trim();
        
        // Check if search field is empty
        if (searchTerm.isEmpty()) {
            searchResultLabel.setText("Please enter a username to search");
            searchResultLabel.setForeground(Color.RED);
            searchResultLabel.setBackground(new Color(255, 0, 0, 20));  // Light red background
            return;
        }
        
        // Search through all users for matching username (case-insensitive)
        User foundUser = null;
        int rank = -1;
        
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equalsIgnoreCase(searchTerm)) {
                foundUser = users.get(i);
                rank = i + 1;  // Rank is position + 1 (1-based indexing)
                break;
            }
        }
        
        if (foundUser != null) {
            // === USER FOUND - DISPLAY RESULTS ===
            // Calculate percentage (assuming max score is 20, so multiply by 5 for percentage)
            String percentage = (foundUser.getHighScore() * 5) + "%";
            String rankSuffix = getRankSuffix(rank);  // Get "st", "nd", "rd", or "th"
            
            // Format the result message with all user info
            String resultText = String.format("🔍 %s - Rank: %d%s | Score: %d/20 | Percentage: %s", 
                foundUser.getUsername(), rank, rankSuffix, foundUser.getHighScore(), percentage);
            
            searchResultLabel.setText(resultText);
            
            // Color code the result based on rank (gold, silver, bronze, or green)
            if (rank == 1) {
                searchResultLabel.setForeground(new Color(184, 134, 11)); // Dark Gold
                searchResultLabel.setBackground(new Color(255, 215, 0, 40));
            } else if (rank == 2) {
                searchResultLabel.setForeground(new Color(107, 114, 128)); // Dark Silver
                searchResultLabel.setBackground(new Color(192, 192, 192, 40));
            } else if (rank == 3) {
                searchResultLabel.setForeground(new Color(154, 52, 18)); // Dark Bronze
                searchResultLabel.setBackground(new Color(205, 127, 50, 40));
            } else {
                searchResultLabel.setForeground(new Color(21, 128, 61)); // Dark Green
                searchResultLabel.setBackground(new Color(34, 197, 94, 20));
            }
            
            // Highlight the found user's row in the table
            highlightUserInTable(foundUser.getUsername());
            
        } else {
            // === USER NOT FOUND ===
            searchResultLabel.setText("❌ User '" + searchTerm + "' not found in leaderboard");
            searchResultLabel.setForeground(new Color(185, 28, 28)); // Dark Red
            searchResultLabel.setBackground(new Color(239, 68, 68, 20));
            
            // Clear any existing table selection
            leaderboardTable.clearSelection();
        }
        
        // Ensure the result label updates visually
        searchResultLabel.revalidate();
        searchResultLabel.repaint();
    }
    
    /**
     * Highlights a specific user's row in the leaderboard table
     * Also scrolls the table to make the highlighted row visible
     */
    private void highlightUserInTable(String username) {
        // Search through table rows to find matching username
        for (int i = 0; i < leaderboardTable.getRowCount(); i++) {
            String tableUsername = (String) leaderboardTable.getValueAt(i, 1);  // Column 1 is username
            if (tableUsername.equalsIgnoreCase(username)) {
                // Select the matching row
                leaderboardTable.setRowSelectionInterval(i, i);
                
                // Scroll the table to show the selected row
                Rectangle cellRect = leaderboardTable.getCellRect(i, 0, true);
                leaderboardTable.scrollRectToVisible(cellRect);
                
                // Also scroll the main scroll pane to show the table area
                SwingUtilities.invokeLater(() -> {
                    JViewport viewport = mainScrollPane.getViewport();
                    Point tableLocation = scrollPane.getLocation();
                    viewport.setViewPosition(new Point(0, tableLocation.y + cellRect.y));
                });
                break;
            }
        }
    }
    
    /**
     * Helper method to get the correct suffix for rank numbers
     * Examples: 1st, 2nd, 3rd, 4th, 11th, 21st, etc.
     */
    private String getRankSuffix(int rank) {
        // Special case for 11th, 12th, 13th (they all use "th")
        if (rank % 100 >= 11 && rank % 100 <= 13) {
            return "th";
        }
        // Check the last digit for other cases
        switch (rank % 10) {
            case 1: return "st";  // 1st, 21st, 31st, etc.
            case 2: return "nd";  // 2nd, 22nd, 32nd, etc.
            case 3: return "rd";  // 3rd, 23rd, 33rd, etc.
            default: return "th"; // 4th, 5th, 6th, etc.
        }
    }
    
    /**
     * Clears the search input and results, resets table selection
     */
    private void clearSearch() {
        searchField.setText("");                           // Clear input field
        searchResultLabel.setText("");                     // Clear result message
        searchResultLabel.setBackground(Color.WHITE);      // Reset background color
        leaderboardTable.clearSelection();                 // Remove table highlighting
    }
    
    /**
     * Loads user data from the "users.csv" file
     * Expected CSV format: username,password,highscore
     */
    public void loadUsersFromCSV() {
        users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("users.csv"))) {
            String line;
            // Read each line from the CSV file
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");  // Split by comma
                if (parts.length >= 3) {            // Ensure we have all required fields
                    String username = parts[0];
                    String password = parts[1];
                    int score = Integer.parseInt(parts[2]);
                    users.add(new User(username, password, score));
                }
            }
        } catch (Exception e) {
            // Handle file not found or other errors gracefully
            System.out.println("Error loading leaderboard data: " + e.getMessage());
            users = new ArrayList<>();  // Create empty list if loading fails
        }
    }
    
    /**
     * Sorts the users list by high score in descending order (highest first)
     */
    public void sortUsersByScore() {
        Collections.sort(users, new Comparator<User>() {
            @Override
            public int compare(User u1, User u2) {
                // Compare scores in reverse order (u2 compared to u1) for descending sort
                return Integer.compare(u2.getHighScore(), u1.getHighScore());
            }
        });
    }
    
    /**
     * Creates the main leaderboard table with user rankings and scores
     */
    public void createLeaderboardTable() {
        // Define column headers
        String[] columnNames = {"Rank", "Username", "High Score", "Percentage"};
        
        // Create 2D array to hold table data
        Object[][] data = new Object[users.size()][4];
        
        // Populate table data from sorted users list
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            data[i][0] = i + 1;                                    // Rank (1-based)
            data[i][1] = user.getUsername();                       // Username
            data[i][2] = user.getHighScore() + "/20";              // Score as "X/20"
            data[i][3] = (user.getHighScore() * 5) + "%";          // Percentage (score * 5)
        }
        
        // Create the JTable with data and column names
        leaderboardTable = new JTable(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make all cells non-editable (read-only table)
            }
        };
        
        // Basic table appearance settings
        leaderboardTable.setFont(new Font("Arial", Font.PLAIN, 14));
        leaderboardTable.setRowHeight(30);                        // Make rows taller for readability
        leaderboardTable.setGridColor(Color.LIGHT_GRAY);          // Light gray grid lines
        leaderboardTable.setSelectionBackground(new Color(255, 200, 100)); // Orange selection color
        
        // Create scroll pane specifically for the table
        scrollPane = new JScrollPane(leaderboardTable);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 20, 20));
        scrollPane.setPreferredSize(new Dimension(500, 300));
    }
    
    /**
     * Applies visual styling to the leaderboard table
     * This includes header styling, column widths, and special row coloring for top 3 ranks
     */
    public void styleTable() {
        // === STYLE TABLE HEADER ===
        leaderboardTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 16));
        leaderboardTable.getTableHeader().setBackground(new Color(255, 140, 0)); // Orange header
        leaderboardTable.getTableHeader().setForeground(Color.WHITE);            // White text
        leaderboardTable.getTableHeader().setPreferredSize(new Dimension(0, 40)); // Taller header
        
        // === SET COLUMN WIDTHS ===
        leaderboardTable.getColumnModel().getColumn(0).setPreferredWidth(60);  // Rank column
        leaderboardTable.getColumnModel().getColumn(1).setPreferredWidth(120); // Username column
        leaderboardTable.getColumnModel().getColumn(2).setPreferredWidth(100); // High Score column
        leaderboardTable.getColumnModel().getColumn(3).setPreferredWidth(100); // Percentage column
        
        // === CUSTOM CELL RENDERER FOR SPECIAL COLORING ===
        // This renderer colors the top 3 rows (gold, silver, bronze)
        DefaultTableCellRenderer customRenderer = new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) {
                
                // Get the default component first
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                // Center-align all text in cells
                setHorizontalAlignment(JLabel.CENTER);
                
                // Apply special background colors for top 3 positions (only when not selected)
                if (!isSelected) {
                    if (row == 0 && users.size() > 0) { 
                        // 1st place - Gold background
                        c.setBackground(new Color(255, 215, 0, 150)); // Gold with transparency
                        c.setForeground(Color.BLACK);
                    } else if (row == 1 && users.size() > 1) { 
                        // 2nd place - Silver background
                        c.setBackground(new Color(192, 192, 192, 150)); // Silver with transparency
                        c.setForeground(Color.BLACK);
                    } else if (row == 2 && users.size() > 2) { 
                        // 3rd place - Bronze background
                        c.setBackground(new Color(205, 127, 50, 150)); // Bronze with transparency
                        c.setForeground(Color.BLACK);
                    } else {
                        // All other rows - default white background
                        c.setBackground(Color.WHITE);
                        c.setForeground(Color.BLACK);
                    }
                } else {
                    // Selected row - orange background (consistent with theme)
                    c.setBackground(new Color(255, 200, 100));
                    c.setForeground(Color.BLACK);
                }
                
                return c;
            }
        };
        
        // Apply the custom renderer to ALL columns in the table
        for (int i = 0; i < leaderboardTable.getColumnCount(); i++) {
            leaderboardTable.getColumnModel().getColumn(i).setCellRenderer(customRenderer);
        }
        
        // Force the table to repaint with new styling
        leaderboardTable.repaint();
    }
    
    /**
     * Creates the "Back to Main Menu" button and its containing panel
     */
    public void createBackButton() {
        // Create the back button
        backButton = new JButton("Back to Main Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 16));
        backButton.setPreferredSize(new Dimension(200, 45));
        backButton.setBackground(new Color(255, 140, 0));        // Orange background (theme color)
        backButton.setForeground(Color.BLACK);
        
        // Add click handler for the back button
        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleBackAction();  // Navigate back to main menu
            }
        });
        
        // Create a panel to hold the button (centers it)
        buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setBackground(Color.WHITE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 0, 20, 0)); // Add padding
        buttonPanel.add(backButton);
    }
    
    /**
     * Refreshes the leaderboard by reloading data and rebuilding the interface
     * Useful when user scores have been updated and need to be displayed
     */
    public void refreshLeaderboard() {
        // Remove all current components from the panel
        removeAll();
        
        // Rebuild everything from scratch with fresh data
        initializeComponents();
        
        // Update the display
        revalidate();  // Recalculate layout
        repaint();     // Redraw components
    }
    
    /**
     * Returns a copy of the users list to prevent external modification
     * @return ArrayList of User objects
     */
    public ArrayList<User> getUsers() {
        return new ArrayList<>(users); // Return a defensive copy
    }
    
    /**
     * Gets the rank (position) of a specific user in the leaderboard
     * @param username The username to search for
     * @return The user's rank (1-based) or -1 if not found
     */
    public int getUserRank(String username) {
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getUsername().equals(username)) {
                return i + 1; // Return 1-based rank (1st, 2nd, 3rd, etc.)
            }
        }
        return -1; // User not found in leaderboard
    }
    
    /**
     * Checks if the leaderboard has any data to display
     * @return true if there are users with scores, false otherwise
     */
    public boolean hasData() {
        return users != null && !users.isEmpty();
    }
    
    /**
     * Handles the back button click - navigates to the main menu
     * Uses the MainApp's navigation system with a source identifier
     */
    public void handleBackAction() {
        // Navigate back to main menu with source identifier
        // This maintains the user session from MainApp's session management
        MainApp.launchMainMenu("fromLeaderboard");
    }
    
    /**
     * Helper method to create the main title label
     * Creates the orange "LEADERBOARD" header at the top of the panel
     */
    private void createTitleLabel() {
        titleLabel = new JLabel("LEADERBOARD", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.WHITE);                   // White text
        titleLabel.setOpaque(true);                              // Allow background color
        titleLabel.setBackground(new Color(255, 140, 0));        // Orange background
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0)); // Add padding
    }
    
    /**
     * Helper method to display a message when no score data is available
     * Shows a friendly message in place of the empty table
     */
    private void showNoDataMessage() {
        // Create a message label for empty data
        JLabel noDataLabel = new JLabel("No scores available yet!", SwingConstants.CENTER);
        noDataLabel.setFont(new Font("Arial", Font.ITALIC, 18));
        noDataLabel.setForeground(Color.GRAY);
        
        // Create a panel to hold the message
        JPanel noDataPanel = new JPanel(new BorderLayout());
        noDataPanel.setBackground(Color.WHITE);
        noDataPanel.add(noDataLabel, BorderLayout.CENTER);
        
        // Replace the main scroll pane content with the message
        mainScrollPane.setViewportView(noDataPanel);
    }
}