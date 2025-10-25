// Created by Wong Shan Yan
// Tested by Danial, Jason, Hannah

/**
 * TorF (True or False) Question Class
 * 
 * This class represents a True/False question type in the quiz system.
 * It extends the base Question class and provides specific implementations
 * for True/False questions with exactly two answer options.
 * 
 * Key Features:
 * - Always provides exactly two options: "True" and "False"
 * - Case-insensitive answer checking (accepts "true", "TRUE", "True", etc.)
 * - Inherits basic question properties from parent Question class
 * 
 * Usage Example:
 * TorF question = new TorF("The Earth is round", "True");
 * String[] options = question.getOptions(); // Returns ["True", "False"]
 * boolean correct = question.isCorrect("true"); // Returns true
 * 
 */
public class TorF extends Question {
    
    /**
     * Constructor for creating a new True/False question
     * 
     * Creates a True/False question with the specified question text and correct answer.
     * The correct answer should be either "True" or "False" (case doesn't matter).
     * 
     * @param questionText The text of the question to display to the user
     *                    Example: "Java is an object-oriented programming language"
     * @param correctAnswer The correct answer - should be "True" or "False"
     *                     Case insensitive: "true", "TRUE", "True" are all valid
     * 
     * Example usage:
     * TorF q1 = new TorF("Water boils at 100°C at sea level", "True");
     * TorF q2 = new TorF("There are 8 planets in our solar system", "false");
     */
    public TorF(String questionText, String correctAnswer) {
        // Call the parent Question class constructor
        // This sets up the basic question properties (text and correct answer)
        super(questionText, correctAnswer);
    }
    
    /**
     * Returns the available answer options for True/False questions
     * 
     * This method overrides the parent class method to provide exactly
     * two options that are standard for all True/False questions.
     * The options are always in the same order: True first, False second.
     * 
     * @return String array containing exactly two elements: ["True", "False"]
     *         This array is used by the UI to display answer buttons/options
     * 
     * Example usage:
     * TorF question = new TorF("The sky is blue", "True");
     * String[] options = question.getOptions();
     * // options[0] = "True"
     * // options[1] = "False"
     * 
     * The UI can then create buttons or radio buttons for each option.
     */
    @Override
    public String[] getOptions() {
        // Return a fixed array with the two possible answers
        // Order matters: True comes first, False comes second
        // This maintains consistency across all True/False questions
        return new String[]{"True", "False"};
    }
    
    /**
     * Checks if the provided answer matches the correct answer
     * 
     * This method performs case-insensitive comparison between the user's
     * answer and the correct answer. This means "true", "TRUE", "True", 
     * "false", "FALSE", "False" are all handled correctly.
     * 
     * @param answer The user's selected answer (usually "True" or "False")
     *              Can be in any case: "true", "TRUE", "True", etc.
     * @return true if the answer matches the correct answer (ignoring case)
     *         false if the answer is incorrect or doesn't match
     * 
     * Example usage:
     * TorF question = new TorF("Earth has one moon", "True");
     * 
     * boolean result1 = question.isCorrect("True");   // returns true
     * boolean result2 = question.isCorrect("true");   // returns true
     * boolean result3 = question.isCorrect("TRUE");   // returns true
     * boolean result4 = question.isCorrect("False");  // returns false
     * boolean result5 = question.isCorrect("Maybe");  // returns false
     * 
     * Benefits of case-insensitive checking:
     * - More user-friendly (accepts various capitalizations)
     * - Reduces user frustration from case-sensitive rejections
     * - Handles data from different sources with different case formats
     */
    @Override
    public boolean isCorrect(String answer) {
        // Use equalsIgnoreCase() for case-insensitive comparison
        // This compares the user's answer with the stored correct answer
        // ignoring differences in uppercase/lowercase letters
        return correctAnswer.equalsIgnoreCase(answer);
    }
}
