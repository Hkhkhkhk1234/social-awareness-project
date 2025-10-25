// Created by Wong Shan Yan
// Tested by Danial, Jason, Hannah

// Import necessary Java Swing and utility libraries
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;

/**
 * Main Quiz class that extends JPanel and implements QuizInterface
 * This class handles the entire quiz functionality including:
 * - Question loading and display
 * - Timer management
 * - Score tracking
 * - User interface components
 */
public class Quiz extends JPanel implements QuizInterface {
    
    // ==================== DATA STORAGE ====================
    // Collections to store different types of questions
    private ArrayList<MCQ> mcqQuestions = new ArrayList<>();        // Multiple Choice Questions
    private ArrayList<TorF> torfQuestions = new ArrayList<>();      // True or False Questions
    private ArrayList<Question> quizQuestions = new ArrayList<>();  // Mixed questions for the actual quiz
    
    // Quiz state variables
    private int currentQuestionIndex = 0;  // Track which question we're on (0-19)
    private int score = 0;                 // User's current score
    private String username;               // Current user's name
    
    // ==================== UI COMPONENTS ====================
    // Main question display components
    private JLabel questionLabel;          // Shows the current question text
    private JRadioButton[] optionButtons;  // Array of 4 radio buttons for answer choices
    private ButtonGroup buttonGroup;       // Groups radio buttons so only one can be selected
    private JButton nextButton;            // Button to move to next question
    private JLabel feedbackLabel;          // Shows "Correct!" or "Wrong!" messages
    
    // Quiz control flags
    private boolean answerSubmitted = false;  // Prevents multiple submissions per question
    @SuppressWarnings("unused")
    private boolean quizStarted = false;      // Tracks if quiz has begun
    
    // ==================== TIMER SYSTEM ====================
    private Timer quizTimer;               // Swing Timer for countdown
    private int timeRemaining = 180;       // Current time left in seconds
    private int selectedTimeLimit = 180;   // User's chosen time limit
    private JLabel timerLabel;             // Displays remaining time
    
    // Timer selection UI components (shown before quiz starts)
    private JPanel timerSelectionPanel;    // Panel containing timer selection interface
    private JComboBox<String> timerComboBox;  // Dropdown for time limit options
    private JButton startQuizButton;       // Button to begin the quiz
    
    // ==================== FEEDBACK SYSTEM ====================
    /**
     * Interface for providing different feedback messages based on question type
     * This allows MCQ and True/False questions to have different feedback styles
     */
    interface FeedbackProvider {
        String getCorrectFeedback();                           // Message for correct answers
        String getIncorrectFeedback(String correctAnswer);     // Message for wrong answers
    }
    
    /**
     * Feedback implementation for Multiple Choice Questions
     * Provides formal feedback messages
     */
    class MCQFeedback implements FeedbackProvider {
        public String getCorrectFeedback() {
            return "✓ Correct! Well done!";
        }
        public String getIncorrectFeedback(String correctAnswer) {
            return "✗ Incorrect. The correct answer is: " + correctAnswer;
        }
    }
    
    /**
     * Feedback implementation for True/False Questions
     * Provides casual feedback messages
     */
    class TorFFeedback implements FeedbackProvider {
        public String getCorrectFeedback() {
            return "✓ That's right!";
        }
        public String getIncorrectFeedback(String correctAnswer) {
            return "✗ Wrong. The correct answer is: " + correctAnswer;
        }
    }
    
    // ==================== CONSTRUCTOR ====================
    /**
     * Constructor initializes the quiz for a specific user
     * @param username The name of the user taking the quiz
     */
    public Quiz(String username) {
        this.username = username;
        setLayout(new BorderLayout(10,10));  // Set layout with 10px gaps
        loadQuestions();      // Load questions from question bank
        prepareQuiz();        // Mix and shuffle questions
        setupUI();           // Create user interface components
        showTimerSelection(); // Show timer selection screen first
    }
    
    // ==================== UI SETUP METHODS ====================
    /**
     * Sets up the main quiz user interface components
     * Creates and arranges all UI elements for the quiz screen
     */
    @Override
    public void setupUI() {
        // Initialize timer selection panel
        setupTimerSelectionPanel();
        
        // ---- TIMER DISPLAY ----
        timerLabel = new JLabel("Time Left: " + timeRemaining + "s", JLabel.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setForeground(Color.RED);  // Red color to draw attention
        timerLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 0, 10));
        
        // ---- QUESTION DISPLAY ----
        questionLabel = new JLabel("", JLabel.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 13));
        questionLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        
        // ---- FEEDBACK DISPLAY ----
        feedbackLabel = new JLabel("", JLabel.CENTER);
        feedbackLabel.setFont(new Font("Arial", Font.BOLD, 12));
        feedbackLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        feedbackLabel.setPreferredSize(new Dimension(400, 40));  // Fixed size for consistent layout
        
        // ---- ANSWER OPTIONS ----
        // Create panel with 4 rows, 1 column layout for answer choices
        JPanel optionsPanel = new JPanel(new GridLayout(4, 1, 0, 1));
        optionButtons = new JRadioButton[4];  // Support up to 4 answer choices
        buttonGroup = new ButtonGroup();      // Ensure only one option can be selected
        
        // Create and configure each radio button
        for (int i = 0; i < 4; i++) {
            optionButtons[i] = new JRadioButton();
            optionButtons[i].setFont(new Font("Arial", Font.PLAIN, 14));
            optionButtons[i].setOpaque(false);  // Transparent background
            buttonGroup.add(optionButtons[i]);  // Add to button group
            optionsPanel.add(optionButtons[i]); // Add to options panel
            
            // Add click listener - when user selects an answer, check it immediately
            optionButtons[i].addActionListener(_ -> {
                if (!answerSubmitted) {  // Only allow one submission per question
                    checkAnswerAndShowFeedback();
                }
            });
        }
        
        // ---- NEXT BUTTON ----
        nextButton = new JButton("Next");
        nextButton.addActionListener(_ -> moveToNextQuestion());
        nextButton.setFont(new Font("Arial", Font.BOLD, 16));
        nextButton.setPreferredSize(new Dimension(120, 45));
        nextButton.setBackground(new Color(255, 140, 0));  // Orange background
        nextButton.setForeground(Color.BLACK);
        nextButton.setEnabled(false);  // Disabled until user answers
        
        // ---- PROGRESS INDICATOR ----
        JLabel progressLabel = new JLabel("", JLabel.CENTER);
        progressLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        // ---- LAYOUT ARRANGEMENT ----
        // Top section: Timer, Question, Progress
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(timerLabel, BorderLayout.NORTH);
        topPanel.add(questionLabel, BorderLayout.CENTER);
        topPanel.add(progressLabel, BorderLayout.SOUTH);
        
        // Center section: Answer options and feedback
        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.add(optionsPanel, BorderLayout.CENTER);
        centerPanel.add(feedbackLabel, BorderLayout.SOUTH);
        
        // Add all sections to main panel
        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        
        // Bottom section: Next button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.add(nextButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    
    /**
     * Creates the timer selection interface shown before the quiz starts
     * Allows users to choose their preferred time limit
     */
    @Override
    public void setupTimerSelectionPanel() {
        timerSelectionPanel = new JPanel(new GridBagLayout());
        timerSelectionPanel.setBackground(new Color(240, 248, 255));  // Light blue background
        timerSelectionPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);  // 10px padding around each component
        
        // ---- WELCOME MESSAGE ----
        JLabel welcomeLabel = new JLabel("Welcome to the Quiz, " + username + "!");
        welcomeLabel.setFont(new Font("Arial", Font.BOLD, 20));
        welcomeLabel.setForeground(new Color(0, 100, 200));  // Blue color
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        timerSelectionPanel.add(welcomeLabel, gbc);
        
        // ---- INSTRUCTIONS ----
        JLabel instructionLabel = new JLabel("<html><center>You will answer 20 questions.<br>Please select your preferred time limit:</center></html>");
        instructionLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        gbc.gridy = 1;
        timerSelectionPanel.add(instructionLabel, gbc);
        
        // ---- TIMER SELECTION LABEL ----
        JLabel timerLabel = new JLabel("Time Limit:");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        timerSelectionPanel.add(timerLabel, gbc);
        
        // ---- TIME LIMIT OPTIONS ----
        String[] timeOptions = {
            "1 minute (60 seconds)",
            "2 minutes (120 seconds)",
            "3 minutes (180 seconds)",     // Default selection
            "5 minutes (300 seconds)",
            "10 minutes (600 seconds)",
            "15 minutes (900 seconds)",
            "No time limit"
        };
        
        timerComboBox = new JComboBox<>(timeOptions);
        timerComboBox.setSelectedIndex(2);  // Default to 3 minutes
        timerComboBox.setFont(new Font("Arial", Font.PLAIN, 14));
        timerComboBox.setPreferredSize(new Dimension(200, 30));
        gbc.gridx = 1; gbc.gridy = 2;
        timerSelectionPanel.add(timerComboBox, gbc);
        
        // ---- START QUIZ BUTTON ----
        startQuizButton = new JButton("Start Quiz");
        startQuizButton.setFont(new Font("Arial", Font.BOLD, 18));
        startQuizButton.setPreferredSize(new Dimension(150, 50));
        startQuizButton.setBackground(new Color(34, 139, 34));   // Green background
        startQuizButton.setForeground(new Color(0, 100, 200));   // Blue text
        startQuizButton.setFocusPainted(false);  // Remove focus border
        startQuizButton.setBorder(BorderFactory.createRaisedBevelBorder());
        
        startQuizButton.addActionListener(_ -> startQuiz());
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        timerSelectionPanel.add(startQuizButton, gbc);
    }
    
    /**
     * Displays the timer selection screen
     * This is the first screen users see before starting the quiz
     */
    @Override
    public void showTimerSelection() {
        removeAll();  // Clear any existing components
        add(timerSelectionPanel, BorderLayout.CENTER);
        revalidate();  // Refresh the layout
        repaint();     // Redraw the panel
    }
    
    // ==================== QUIZ CONTROL METHODS ====================
    /**
     * Starts the quiz after user selects time limit
     * Transitions from timer selection screen to quiz screen
     */
    @Override
    public void startQuiz() {
        // ---- GET SELECTED TIME LIMIT ----
        int selectedIndex = timerComboBox.getSelectedIndex();
        int[] timeLimits = {60, 120, 180, 300, 600, 900, -1};  // -1 means no time limit
        selectedTimeLimit = timeLimits[selectedIndex];
        timeRemaining = selectedTimeLimit;
        
        // ---- UPDATE TIMER DISPLAY ----
        if (selectedTimeLimit > 0) {
            // Show countdown timer
            timerLabel.setText("Time Left: " + timeRemaining + "s");
            timerLabel.setVisible(true);
        } else {
            // Show "no time limit" message
            timerLabel.setText("No Time Limit");
            timerLabel.setForeground(new Color(0, 100, 0));  // Green color for positive message
            timerLabel.setVisible(true);
        }
        
        // ---- TRANSITION TO QUIZ SCREEN ----
        removeAll();           // Remove timer selection panel
        setupUI();            // Create quiz interface
        quizStarted = true;   // Mark quiz as started
        displayQuestion();    // Show first question
        
        // ---- START COUNTDOWN TIMER ----
        if (selectedTimeLimit > 0) {
            startTimer();  // Only start timer if time limit is set
        }
    }
    
    /**
     * Loads questions from the QuestionBank
     * Randomly selects 10 MCQ and 10 True/False questions
     */
    @Override
    public void loadQuestions() {
        // Get all available questions from question bank
        ArrayList<MCQ> allMCQs = new ArrayList<>(QuestionBank.getMCQQuestions());
        ArrayList<TorF> allTorFs = new ArrayList<>(QuestionBank.getTorFQuestions());
        
        // Shuffle to randomize question selection
        Collections.shuffle(allMCQs);
        Collections.shuffle(allTorFs);
        
        // Select first 10 questions of each type
        mcqQuestions.addAll(allMCQs.subList(0, 10));
        torfQuestions.addAll(allTorFs.subList(0, 10));
    }
    
    /**
     * Prepares the final quiz question list
     * Combines MCQ and True/False questions and shuffles them
     */
    @Override
    public void prepareQuiz() {
        // Add 10 MCQ questions
        quizQuestions.addAll(mcqQuestions.subList(0, 10));
        // Add 10 True/False questions
        quizQuestions.addAll(torfQuestions.subList(0, 10));
        // Shuffle so question types are mixed randomly
        Collections.shuffle(quizQuestions);
    }
    
    /**
     * Displays the current question on screen
     * Updates UI components with question text and answer options
     */
    @Override
    public void displayQuestion() {
        // Check if quiz is complete (20 questions answered)
        if (currentQuestionIndex >= 20) {
            showResults();
            return;
        }
        
        // Get current question
        Question q = quizQuestions.get(currentQuestionIndex);
        
        // ---- UPDATE QUESTION TEXT ----
        questionLabel.setText("Q" + (currentQuestionIndex + 1) + ": " + q.getQuestionText());
        
        // ---- UPDATE ANSWER OPTIONS ----
        String[] options = q.getOptions();
        for (int i = 0; i < optionButtons.length; i++) {
            if (i < options.length) {
                // Show option if it exists
                optionButtons[i].setText(options[i]);
                optionButtons[i].setVisible(true);
                optionButtons[i].setEnabled(true);
            } else {
                // Hide unused option buttons (for True/False questions)
                optionButtons[i].setVisible(false);
            }
        }
        
        // ---- RESET UI STATE ----
        buttonGroup.clearSelection();           // Clear previous selection
        feedbackLabel.setText("");             // Clear feedback message
        feedbackLabel.setForeground(Color.BLACK);
        nextButton.setEnabled(false);          // Disable next button until answered
        answerSubmitted = false;               // Allow new answer submission
    }
    
    /**
     * Checks the user's answer and provides immediate feedback
     * Called when user selects an answer option
     */
    @Override
    public void checkAnswerAndShowFeedback() {
        if (answerSubmitted) return;  // Prevent multiple submissions
        
        // ---- FIND SELECTED ANSWER ----
        String selectedAnswer = null;
        for (JRadioButton rb : optionButtons) {
            if (rb.isVisible() && rb.isSelected()) {
                selectedAnswer = rb.getText();
                break;
            }
        }
        
        if (selectedAnswer == null) return;  // No selection made
        
        // ---- CHECK ANSWER ----
        Question currentQuestion = quizQuestions.get(currentQuestionIndex);
        boolean isCorrect = currentQuestion.isCorrect(selectedAnswer);
        
        // ---- PROVIDE FEEDBACK ----
        // Choose appropriate feedback provider based on question type
        FeedbackProvider feedbackProvider = (currentQuestion instanceof MCQ)
            ? new MCQFeedback()
            : new TorFFeedback();
        
        if (isCorrect) {
            score++;  // Increment score for correct answer
            feedbackLabel.setText(feedbackProvider.getCorrectFeedback());
            feedbackLabel.setForeground(new Color(0, 150, 0));  // Green for correct
        } else {
            feedbackLabel.setText(feedbackProvider.getIncorrectFeedback(currentQuestion.getcorrectAnswer()));
            feedbackLabel.setForeground(new Color(200, 0, 0));  // Red for incorrect
        }
        
        // ---- DISABLE FURTHER CHANGES ----
        for (JRadioButton rb : optionButtons) {
            rb.setEnabled(false);  // Prevent changing answer
        }
        
        nextButton.setEnabled(true);  // Enable next button
        answerSubmitted = true;       // Mark answer as submitted
    }
    
    /**
     * Moves to the next question in the quiz
     * Called when user clicks the "Next" button
     */
    @Override
    public void moveToNextQuestion() {
        currentQuestionIndex++;  // Move to next question
        displayQuestion();       // Show the new question
    }
    
    /**
     * Shows the final quiz results and saves the score
     * Called when all 20 questions have been answered or time runs out
     */
    @Override
    public void showResults() {
        // Stop timer if it's still running
        if (quizTimer != null && quizTimer.isRunning()) {
            quizTimer.stop();
        }
        
        // ---- CALCULATE RESULTS ----
        int percentage = score * 5;  // Convert to percentage (20 questions = 100%)
        String message = "Quiz Complete!\n\n" +
                "Your score: " + score + "/20\n" +
                "(" + percentage + ")%\n" +
                getMotivationalText(percentage);
        
        // ---- SAVE SCORE AND SHOW RESULTS ----
        updateUserScore(username, score);  // Save to file
        JOptionPane.showMessageDialog(this, message, "Results", JOptionPane.INFORMATION_MESSAGE);
        MainApp.launchMainMenu(username);  // Return to main menu
    }
    
    // ==================== SCORE MANAGEMENT ====================
    /**
     * Updates the user's high score in the file system
     * @param username The user whose score to update
     * @param newScore The new score to potentially save
     */
    @Override
    public void updateUserScore(String username, int newScore) {
        ArrayList<User> users = loadAllUsers();
        boolean userfound = false;
        
        // Find and update existing user
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                user.updateScore(newScore);  // Only updates if new score is higher
                userfound = true;
                break;
            }
        }
        
        // Create new user if not found
        if (!userfound) {
            users.add(new User(username, "", newScore));
        }
        
        saveAllUsers(users);  // Save updated user list
    }
    
    /**
     * Loads all users from the CSV file
     * @return ArrayList of all users with their scores
     */
    @Override
    public ArrayList<User> loadAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader("users.csv"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length >= 3) {
                    // Create user object: username, password, highScore
                    users.add(new User(parts[0], parts[1], Integer.parseInt(parts[2])));
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading users: " + e.getMessage());
        }
        return users;
    }
    
    /**
     * Saves all users to the CSV file
     * @param users ArrayList of users to save
     */
    @Override
    public void saveAllUsers(ArrayList<User> users) {
        try (PrintWriter writer = new PrintWriter(new FileWriter("users.csv"))) {
            for (User user : users) {
                writer.println(user.getUsername() + "," +
                        user.getPassword() + "," +
                        user.getHighScore());
            }
        } catch (Exception e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }
    
    /**
     * Provides motivational text based on the user's performance
     * @param percentage The user's score as a percentage
     * @return Appropriate motivational message
     */
    @Override
    public String getMotivationalText(int percentage) {
        if (percentage >= 80) return "Outstanding!";        // 16-20 correct
        if (percentage >= 60) return "That's good!";        // 12-15 correct
        if (percentage >= 40) return "Good Try!";           // 8-11 correct
        if (percentage >= 20) return "You can do better!";  // 4-7 correct
        return "Don't give up!";                            // 0-3 correct
    }
    
    // ==================== TIMER FUNCTIONALITY ====================
    /**
     * Starts the countdown timer for the quiz
     * Only starts if a time limit was selected (not "No time limit")
     */
    @Override
    public void startTimer() {
        if (selectedTimeLimit <= 0) return;  // No timer for unlimited time
        
        // Create timer that ticks every 1000ms (1 second)
        quizTimer = new Timer(1000, new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                timeRemaining--;  // Decrease time by 1 second
                timerLabel.setText("Time Left: " + timeRemaining + "s");
                
                // Check if time is up
                if (timeRemaining <= 0) {
                    quizTimer.stop();  // Stop the timer
                    JOptionPane.showMessageDialog(Quiz.this, "⏰ Time's up! Submitting your quiz.");
                    showResults();     // Show final results
                }
            }
        });
        quizTimer.start();  // Begin countdown
    }
}

// ==================== QUESTION CLASSES ====================
/**
 * Abstract base class for all question types
 * Defines common properties and methods that all questions must have
 */
abstract class Question {
    protected String questionText;   // The question to ask
    protected String correctAnswer;  // The correct answer
    
    /**
     * Constructor for creating a question
     * @param questionText The question to display
     * @param correctAnswer The correct answer for this question
     */
    public Question(String questionText, String correctAnswer) {
        this.questionText = questionText;
        this.correctAnswer = correctAnswer;
    }
    
    /**
     * Gets the question text to display
     * @return The question text
     */
    public String getQuestionText() {
        return questionText;
    }
    
    /**
     * Gets the correct answer for this question
     * @return The correct answer
     */
    public String getcorrectAnswer() {
        return correctAnswer;
    }
    
    // Abstract methods that must be implemented by subclasses
    public abstract String[] getOptions();                    // Get available answer choices
    public abstract boolean isCorrect(String userAnswer);     // Check if user's answer is correct
}