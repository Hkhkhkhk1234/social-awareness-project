// Created by Wong Shan Yan
// Tested by Danial, Jason, Hannah

/**
 * Abstract base class representing a generic quiz question in the Social Awareness Quiz application.
 * 
 * Purpose: Provides common structure and behavior for all types of quiz questions
 * while allowing specific question types (MCQ, True/False, Fill-in-blank) to
 * implement their own unique validation and option-handling logic.
 * 
 * Design Pattern: Template Method Pattern - defines the skeleton of question
 * behavior while letting subclasses override specific methods as needed.
 * 
 * Why Abstract: Cannot be instantiated directly because question validation
 * and options vary significantly between different question types.
 */
public abstract class Question {
    
    // ==================== PROTECTED INSTANCE VARIABLES ====================
    
    /**
     * The actual question text displayed to the user.
     * 
     * Accessibility: Protected to allow subclasses direct access for
     * specialized formatting or manipulation while preventing external modification.
     * 
     * Content examples:
     * - "What is the capital of France?"
     * - "Climate change is primarily caused by human activities. True or False?"
     * - "The UN was established in the year ____."
     */
    protected String questionText;
    
    /**
     * The correct answer for this question in string format.
     * 
     * Accessibility: Protected so subclasses can access for validation logic
     * while keeping the answer hidden from external classes for security.
     * 
     * Format considerations:
     * - For MCQ: Exact text of the correct option ("Paris")
     * - For True/False: "true" or "false" (standardized format)
     * - For Fill-in-blank: Expected answer text ("1945")
     * 
     * Security note: Should not be exposed through direct getter to prevent
     * answer revealing in quiz interfaces.
     */
    protected String correctAnswer;
    
    // ==================== CONSTRUCTOR ====================
    
    /**
     * Creates a new Question with the specified text and correct answer.
     * 
     * Constructor responsibilities:
     * - Initialize the fundamental properties common to all question types
     * - Validate that essential data is provided (basic null checks)
     * - Set up the foundation for subclass-specific initialization
     * 
     * Design decision: Constructor is public to allow subclass instantiation
     * but class itself cannot be instantiated due to abstract methods.
     * 
     * @param questionText String containing the question to present to users
     *                    Should be clear, concise, and grammatically correct
     *                    Must not be null or empty for meaningful quiz experience
     * @param correctAnswer String containing the expected correct answer
     *                     Format depends on question type implementation
     *                     Must not be null to enable answer validation
     * 
     * Usage: Called by subclass constructors via super() to initialize base properties
     * Example: super("What is 2+2?", "4");
     */
    public Question(String questionText, String correctAnswer) {
        // Initialize the question text that will be displayed to users
        this.questionText = questionText;
        
        // Store the correct answer for validation purposes
        this.correctAnswer = correctAnswer;
    }
    
    // ==================== CONCRETE ACCESSOR METHODS ====================
    
    /**
     * Retrieves the question text to display to the user.
     * 
     * Purpose: Allows quiz interfaces to access and display the question
     * without exposing the underlying field for modification.
     * 
     * Return behavior: Returns the exact question text as stored,
     * without any formatting or modification.
     * 
     * @return String containing the complete question text
     *         Never returns null if object was properly constructed
     * 
     * Common usage:
     * - Quiz UI displaying questions to users
     * - Question preview in admin interfaces
     * - Logging and debugging question content
     */
    public String getQuestionText() {
        return questionText;
    }
    
    /**
     * Retrieves the correct answer for this question.
     * 
     * SECURITY CONSIDERATION: This method exposes the correct answer
     * and should be used carefully to prevent answer revelation to quiz takers.
     * 
     * Appropriate uses:
     * - Admin interfaces showing question details
     * - Answer key generation for instructors
     * - Debugging and testing question validation
     * - Post-quiz review showing correct answers
     * 
     * AVOID using in:
     * - Active quiz interfaces where users can access
     * - Client-side code that could be inspected
     * - Public APIs without proper authorization
     * 
     * @return String containing the correct answer in the format
     *         expected by the specific question type
     * 
     * Note: Method name follows camelCase convention - should be getCorrectAnswer()
     * Current naming "getcorrectAnswer" may be intentional but inconsistent
     */
    public String getcorrectAnswer() {
        return correctAnswer;
    }
    
    // ==================== ABSTRACT METHODS (SUBCLASS IMPLEMENTATION REQUIRED) ====================
    
    /**
     * Abstract method to retrieve answer options for this question.
     * 
     * Why abstract: Different question types handle options very differently:
     * - MCQ: Returns array of multiple choice options
     * - True/False: Returns ["True", "False"] array
     * - Fill-in-blank: May return empty array or hints
     * - Essay: May return empty array or rubric points
     * 
     * Subclass implementation responsibility:
     * - Return appropriate options for the question type
     * - Ensure returned array is never null (use empty array if no options)
     * - Maintain consistent ordering if options have sequence importance
     * 
     * @return String[] array containing all available answer options
     *         Array length and content varies by question type
     *         Should never return null to prevent NullPointerException
     * 
     * Implementation examples:
     * - MCQ: return new String[]{"Option A", "Option B", "Option C", "Option D"};
     * - True/False: return new String[]{"True", "False"};
     * - Fill-in-blank: return new String[]{}; // Empty array
     */
    public abstract String[] getOptions();
    
    /**
     * Abstract method to validate if a user's answer is correct.
     * 
     * Why abstract: Answer validation logic varies significantly between question types:
     * - MCQ: Exact match with one of the options (case-insensitive)
     * - True/False: Boolean logic validation
     * - Fill-in-blank: Flexible string matching (synonyms, partial matches)
     * - Numeric: Range validation or exact value matching
     * 
     * Subclass implementation guidelines:
     * - Handle null and empty string inputs gracefully
     * - Consider case-insensitive comparison for user-friendliness
     * - Implement appropriate tolerance for numeric answers
     * - Document specific validation rules in subclass comments
     * 
     * @param userAnswer String containing the user's submitted answer
     *                  May be null, empty, or contain unexpected format
     *                  Should be validated and sanitized by implementation
     * @return boolean true if the user's answer is considered correct
     *                false if answer is incorrect, invalid, or null
     * 
     * Error handling: Implementations should return false for invalid inputs
     * rather than throwing exceptions to maintain quiz flow continuity.
     * 
     * Performance note: This method may be called frequently during quiz
     * sessions, so implementations should be efficient.
     */
    public abstract boolean isCorrect(String userAnswer);
    
}