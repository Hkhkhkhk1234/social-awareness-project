// Created by Danial
// Tested by Wong Shan Yan, Jason, Hannah

import java.util.ArrayList;

/**
 * LeaderboardInterface defines the blueprint for a game leaderboard system.
 * 
 * Think of this like a contract that says "any leaderboard must be able to do these things":
 * - Show player rankings and scores
 * - Load player data from files
 * - Navigate back to main menu
 * - Keep data up-to-date
 * 
 * This interface ensures all leaderboard implementations have the same basic features.
 */
public interface LeaderboardInterface {
    
    /**
     * Sets up everything the leaderboard needs to work properly.
     * 
     * What it does:
     * - Creates the visual elements (tables, buttons, etc.)
     * - Loads player data from storage
     * - Sets up click handlers for buttons
     * 
     * Think of this like "turning on" the leaderboard - it gets everything ready to use.
     */
    void initializeComponents();
    
    /**
     * Reads player information from a CSV (spreadsheet-like) file.
     * 
     * The CSV file contains:
     * - Player usernames
     * - Player passwords (for login)
     * - Player high scores
     * 
     * If the file can't be read (missing, corrupted, etc.), it creates an empty
     * player list instead of crashing the program.
     */
    void loadUsersFromCSV();
    
    /**
     * Arranges players in order from highest score to lowest score.
     * 
     * This is like organizing a list of test scores - the person with the highest
     * score goes first, then the second highest, and so on. This determines who
     * gets rank #1, #2, #3, etc.
     */
    void sortUsersByScore();
    
    /**
     * Builds the main table that displays the leaderboard rankings.
     * 
     * Creates a table with these columns:
     * - Rank (1st, 2nd, 3rd, etc.)
     * - Username (player name)
     * - High Score (best score achieved)
     * - Percentage (score as a percentage, if applicable)
     * 
     * This is the core visual element that players see.
     */
    void createLeaderboardTable();
    
    /**
     * Makes the leaderboard table look nice and easy to read.
     * 
     * Visual improvements include:
     * - Custom colors for headers
     * - Proper column widths so text fits nicely
     * - Special highlighting for top 3 players:
     *   * 1st place: Gold highlighting
     *   * 2nd place: Silver highlighting  
     *   * 3rd place: Bronze highlighting
     * - Better fonts and spacing
     * 
     * This turns a plain table into something visually appealing.
     */
    void styleTable();
    
    /**
     * Creates a "Back" button to return to the main menu.
     * 
     * What it sets up:
     * - Button appearance (colors, size, text)
     * - What happens when clicked (go back to main menu)
     * - Where the button appears on screen
     * 
     * This gives users a way to navigate away from the leaderboard.
     */
    void createBackButton();
    
    /**
     * Updates the leaderboard with the latest data.
     * 
     * This is useful when:
     * - A player just finished a game and got a new high score
     * - Data was updated in another part of the program
     * - You want to make sure you're seeing the most current rankings
     * 
     * It reloads everything from scratch to ensure accuracy.
     */
    void refreshLeaderboard();
    
    /**
     * Provides access to the list of players without allowing external changes.
     * 
     * Returns a "copy" of the player list, not the original. This means:
     * - Other parts of the program can read the player data
     * - They can't accidentally modify or delete the original data
     * - The leaderboard's data stays safe and consistent
     * 
     * @return A safe copy of the players list
     */
    ArrayList<User> getUsers();
    
    /**
     * Finds what position a specific player holds in the rankings.
     * 
     * For example:
     * - If "PlayerABC" has the 5th highest score, this returns 5
     * - If "PlayerXYZ" isn't found in the list, this returns -1
     * 
     * Useful for features like "Show my ranking" or player search.
     * 
     * @param username The player name to look for
     * @return The player's rank (1 = first place), or -1 if not found
     */
    int getUserRank(String username);
    
    /**
     * Checks if there's any player data to display.
     * 
     * Returns true if:
     * - The player list exists (not null)
     * - The player list has at least one player in it
     * 
     * Returns false if:
     * - No data has been loaded yet
     * - The data file was empty
     * - There was an error loading data
     * 
     * This helps decide whether to show the leaderboard table or a 
     * "No players found" message.
     * 
     * @return true if there's data to show, false if the leaderboard is empty
     */
    boolean hasData();
    
    /**
     * Handles what happens when the "Back" button is clicked.
     * 
     * This method:
     * - Closes the current leaderboard screen
     * - Opens the main menu screen
     * - Uses the app's navigation system to switch screens properly
     * 
     * It's separated from createBackButton() so the navigation logic
     * can be customized or reused elsewhere if needed.
     */
    void handleBackAction();
}