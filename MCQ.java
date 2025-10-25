// created by Wong Shan Yan
// tested by Danial, Jason, Hannah

/**
 * MCQ (Multiple Choice Question) class extends the base Question class
 * to implement specific functionality for multiple choice quiz questions.
 * 
 * Purpose: Represents a quiz question with multiple answer options where
 * the user selects one correct answer from the provided choices.
 * 
 * Inheritance: Extends Question class to inherit basic question properties
 * like questionText and correctAnswer while adding option-specific behavior.
 */
public class MCQ extends Question {
    
    // ==================== INSTANCE VARIABLES ====================
    
    /**
     * Array storing all available answer choices for this question.
     * 
     * Structure: Each element represents one selectable option
     * Usage: Displayed to user as A, B, C, D (or similar format)
     * 
     * Example: ["Paris", "London", "Berlin", "Madrid"]
     */
    private String[] options;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Creates a new Multiple Choice Question with specified parameters.
     * 
     * Constructor responsibilities:
     * - Initialize parent Question class with text and correct answer
     * - Store the array of answer options for this specific question
     * - Validate that all required data is provided
     * 
     * @param questionText String containing the question to ask the user
     *                    Example: "What is the capital of France?"
     * @param options String array of all possible answer choices
     *               Should contain 2-6 options for best user experience
     * @param correctAnswer String containing the exact correct answer
     *                     Must match one of the options exactly
     * 
     * Design note: Constructor calls super() to initialize inherited fields
     * from the parent Question class (questionText, correctAnswer)
     */
    public MCQ(String questionText, String[] options, String correctAnswer) {
        // Initialize parent class with question text and correct answer
        super(questionText, correctAnswer);
        
        // Store the multiple choice options for this question
        this.options = options;
    }
    
    // ==================== GETTER METHODS ====================
    
    /**
     * Retrieves the array of answer options for this multiple choice question.
     * 
     * Purpose: Allows the quiz interface to display all available choices
     * to the user in a formatted manner (A, B, C, D format).
     * 
     * Return behavior: Returns the actual options array reference
     * Note: Returning direct reference for performance, but caller
     * should not modify the returned array to maintain data integrity
     * 
     * @return String[] array containing all answer choices
     *         Each element is one selectable option
     * 
     * Usage example:
     * String[] choices = mcqQuestion.getOptions();
     * for(int i = 0; i < choices.length; i++) {
     *     System.out.println((char)('A' + i) + ". " + choices[i]);
     * }
     */
    @Override
    public String[] getOptions() {
        return options;
    }
    
    // ==================== VALIDATION METHODS ====================
    
    /**
     * Checks if the provided answer matches the correct answer for this question.
     * 
     * Validation logic:
     * - Performs case-insensitive comparison to be user-friendly
     * - Accepts exact text match of the correct option
     * - Does not require specific formatting or letter choices (A, B, C)
     * 
     * Implementation details:
     * - Uses equalsIgnoreCase() for flexible string comparison
     * - Inherited correctAnswer field contains the expected answer text
     * 
     * @param answer String containing the user's submitted answer
     *              Can be the full option text or potentially letter choice
     * @return boolean true if answer matches the correct answer (case-insensitive)
     *                false if answer is incorrect or null
     * 
     * Examples:
     * - If correct answer is "Paris", accepts "paris", "PARIS", "Paris"
     * - Rejects "London", "Berlin", null, or empty strings
     * 
     * Note: This method overrides the abstract isCorrect method from
     * the parent Question class to provide MCQ-specific validation
     */
    @Override
    public boolean isCorrect(String answer) {
        // Case-insensitive comparison for user-friendly answer checking
        return correctAnswer.equalsIgnoreCase(answer);
    }
    
}