// Created by Wong Shan Yan
// Tested by Danial, Jason, Hannah

/**
 * QuizInterface - The main contract for quiz application functionality
 * 
 * This interface defines all the essential methods needed to create a complete
 * quiz application with timer functionality, user management, and score tracking.
 * 
 * Key Features:
 * - Timer-based quiz sessions
 * - Question display and answer checking
 * - User score management and persistence
 * - Motivational feedback system
 * - User interface setup and management
 * 
 */
public interface QuizInterface {
    
    // ==================== CORE QUIZ FLOW METHODS ====================
    
    /**
     * Initiates the entire quiz process
     * 
     * This is the main entry point that:
     * - Shows timer selection options to the user
     * - Prepares the quiz questions
     * - Sets up the user interface
     * - Begins the quiz session
     * 
     * Call this method to start a new quiz session.
     */
    void startQuiz();
    
    /**
     * Renders the current question on the screen
     * 
     * This method handles:
     * - Displaying the question text
     * - Showing multiple choice options (A, B, C, D)
     * - Updating question counter (e.g., "Question 1 of 10")
     * - Refreshing the UI to show current question
     * 
     * Called automatically as user progresses through questions.
     */
    void displayQuestion();
    
    /**
     * Evaluates user's answer and provides immediate feedback
     * 
     * This method:
     * - Compares selected answer with correct answer
     * - Updates the user's score if answer is correct
     * - Shows visual feedback (correct/incorrect indicator)
     * - May display the correct answer if user was wrong
     * - Prepares for transition to next question
     * 
     * Called when user selects an answer option.
     */
    void checkAnswerAndShowFeedback();
    
    /**
     * Advances to the next question in the quiz sequence
     * 
     * This method:
     * - Increments the question counter
     * - Loads the next question from the question bank
     * - Updates the UI to show the new question
     * - Checks if quiz is complete (no more questions)
     * - If complete, triggers showResults() instead
     * 
     * Called after user receives feedback on current question.
     */
    void moveToNextQuestion();
    
    /**
     * Displays the final quiz results and summary
     * 
     * Shows:
     * - Total score (e.g., "7 out of 10")
     * - Percentage score (e.g., "70%")
     * - Motivational message based on performance
     * - Option to retake quiz or return to main menu
     * - Updates user's high score if applicable
     * 
     * Called when all questions have been answered.
     */
    void showResults();
    
    // ==================== USER DATA MANAGEMENT METHODS ====================
    
    /**
     * Updates a specific user's score in the persistent storage
     * 
     * This method:
     * - Finds the user by username in the data storage
     * - Updates their score if the new score is higher
     * - Saves the updated information to file/database
     * - Handles cases where user doesn't exist yet
     * 
     * @param username The unique identifier for the user (e.g., "john_doe")
     * @param newScore The score achieved in the current quiz session
     * 
     * Example usage:
     * updateUserScore("alice123", 85);
     */
    void updateUserScore(String username, int newScore);
    
    /**
     * Retrieves all user records from persistent storage
     * 
     * This method:
     * - Reads user data from file (CSV, JSON, or database)
     * - Converts the data into User objects
     * - Returns a list that can be used for leaderboards
     * - Handles file not found or corrupted data scenarios
     * 
     * @return ArrayList containing all User objects with their scores
     *         Returns empty list if no users exist or file is corrupted
     * 
     * Example usage:
     * ArrayList<User> allUsers = loadAllUsers();
     * for(User user : allUsers) {
     *     System.out.println(user.getName() + ": " + user.getScore());
     * }
     */
    java.util.ArrayList<User> loadAllUsers();
    
    /**
     * Persists all user data to storage (file or database)
     * 
     * This method:
     * - Takes the current list of users in memory
     * - Writes them to persistent storage (CSV, JSON, database)
     * - Ensures data integrity during write operations
     * - Creates backup if write fails
     * 
     * @param users Complete list of User objects to save
     *              Should include all users, not just new ones
     * 
     * Example usage:
     * ArrayList<User> users = loadAllUsers();
     * users.add(new User("newPlayer", 75));
     * saveAllUsers(users);
     */
    void saveAllUsers(java.util.ArrayList<User> users);
    
    // ==================== FEEDBACK AND MOTIVATION METHODS ====================
    
    /**
     * Generates encouraging messages based on quiz performance
     * 
     * This method provides personalized feedback:
     * - 90-100%: "Excellent! You're a quiz master!"
     * - 70-89%: "Great job! You really know your stuff!"
     * - 50-69%: "Good effort! Keep practicing to improve!"
     * - 30-49%: "Nice try! Review the material and try again!"
     * - 0-29%: "Don't give up! Practice makes perfect!"
     * 
     * @param percentage The percentage score (0-100) achieved by user
     * @return String containing motivational message appropriate for the score
     * 
     * Example usage:
     * int userScore = 85;
     * String message = getMotivationalText(userScore);
     * // Returns: "Great job! You really know your stuff!"
     */
    String getMotivationalText(int percentage);
    
    // ==================== TIMER MANAGEMENT METHODS ====================
    
    /**
     * Initiates the countdown timer for the quiz session
     * 
     * This method:
     * - Starts a countdown from the selected time limit
     * - Updates timer display every second
     * - Shows visual warnings when time is running low
     * - Automatically ends quiz when timer reaches zero
     * - Handles timer interruption if user finishes early
     * 
     * Timer options typically include:
     * - 5 minutes (300 seconds) - Quick quiz
     * - 10 minutes (600 seconds) - Standard quiz
     * - 15 minutes (900 seconds) - Extended quiz
     * - No limit - Practice mode
     */
    void startTimer();
    
    // ==================== QUIZ PREPARATION METHODS ====================
    
    /**
     * Loads questions from the question database or file
     * 
     * This method:
     * - Reads questions from storage (CSV, JSON, database)
     * - Parses question text, options, and correct answers
     * - Validates question format and completeness
     * - Handles missing or corrupted question data
     * - Populates internal question bank for the quiz
     * 
     * Question format example:
     * Question: "What is the capital of France?"
     * Options: ["London", "Berlin", "Paris", "Madrid"]
     * Correct Answer: "Paris"
     * 
     * Called during quiz initialization before questions are displayed.
     */
    void loadQuestions();
    
    /**
     * Organizes and randomizes questions for the quiz session
     * 
     * This method:
     * - Shuffles the loaded questions to ensure random order
     * - Selects a subset if quiz has limited number of questions
     * - Resets question counter to start from beginning
     * - Prepares question navigation system
     * - Ensures no duplicate questions in the session
     * 
     * Example: If question bank has 100 questions but quiz only needs 10,
     * this method randomly selects 10 questions for the session.
     */
    void prepareQuiz();
    
    // ==================== USER INTERFACE SETUP METHODS ====================
    
    /**
     * Initializes and configures the main quiz user interface
     * 
     * This method sets up:
     * - Question display area (text and formatting)
     * - Answer option buttons (A, B, C, D)
     * - Timer display (digital countdown)
     * - Score counter (current score/total questions)
     * - Progress bar (visual progress indicator)
     * - Navigation buttons (Next, Previous if allowed)
     * - Color scheme and fonts for readability
     * 
     * Called once during quiz initialization to prepare the interface.
     */
    void setupUI();
    
    /**
     * Displays the timer selection screen before quiz begins
     * 
     * This method:
     * - Shows available time limit options
     * - Displays description of each time limit
     * - Handles user selection of preferred time limit
     * - Transitions to main quiz after selection
     * - May include "No Time Limit" option for practice
     * 
     * Example options:
     * - Quick Quiz (5 minutes) - For busy schedules
     * - Standard Quiz (10 minutes) - Recommended option
     * - Extended Quiz (15 minutes) - For thorough testing
     * - Practice Mode (No limit) - For learning
     */
    void showTimerSelection();
    
    /**
     * Configures the timer selection interface components
     * 
     * This method:
     * - Creates radio buttons or dropdown for time options
     * - Sets up event listeners for user selections
     * - Configures layout and styling of selection panel
     * - Adds confirmation button to proceed with selection
     * - Handles validation of user choice
     * 
     * This is typically called once during application startup
     * to prepare the timer selection interface.
     */
    void setupTimerSelectionPanel();
}