package quizapp;

public class Question {
    private String questionText;
    private String[] options;  // 4 options: A, B, C, D
    private char correctAnswer; // 'A', 'B', 'C', or 'D'

    // Constructor
    public Question(String questionText, String[] options, char correctAnswer) {
        this.questionText = questionText;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    // Getters
    public String getQuestionText() { return questionText; }
    public String[] getOptions() { return options; }
    public char getCorrectAnswer() { return correctAnswer; }

    // Display question with options
    public void displayQuestion() {
        System.out.println("\n" + questionText);
        System.out.println("A. " + options[0]);
        System.out.println("B. " + options[1]);
        System.out.println("C. " + options[2]);
        System.out.println("D. " + options[3]);
        System.out.print("Your answer (A/B/C/D): ");
    }

    // Check if answer is correct
    public boolean isCorrect(char userAnswer) {
        return Character.toUpperCase(userAnswer) == correctAnswer;
    }
}