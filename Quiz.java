package quizapp;

import java.util.ArrayList;
import java.util.Scanner;

public class Quiz {
    private ArrayList<Question> questions;
    private int score;
    private ArrayList<Character> userAnswers;
    private ArrayList<Character> correctAnswersList;

    public Quiz() {
        questions = new ArrayList<>();
        userAnswers = new ArrayList<>();
        correctAnswersList = new ArrayList<>();
        score = 0;
        loadQuestions(); // Add questions when quiz is created
    }

    // Load all questions
    private void loadQuestions() {
        // Question 1
        questions.add(new Question(
            "What is the size of int in Java?",
            new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on OS"},
            'B'
        ));

        // Question 2
        questions.add(new Question(
            "Which keyword is used to inherit a class in Java?",
            new String[]{"implements", "extends", "inherits", "super"},
            'B'
        ));

        // Question 3
        questions.add(new Question(
            "Which of these is NOT a primitive data type in Java?",
            new String[]{"int", "float", "String", "boolean"},
            'C'
        ));

        // Question 4
        questions.add(new Question(
            "What is the default value of a boolean variable in Java?",
            new String[]{"true", "false", "null", "0"},
            'B'
        ));

        // Question 5
        questions.add(new Question(
            "Which collection allows duplicate elements?",
            new String[]{"HashSet", "TreeSet", "ArrayList", "All of these"},
            'C'
        ));
    }

    // Start the quiz
    public void startQuiz() {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=========================================");
        System.out.println("      WELCOME TO THE JAVA QUIZ!         ");
        System.out.println("=========================================");
        System.out.println("You will be asked " + questions.size() + " questions.");
        System.out.println("Type A, B, C, or D and press Enter.\n");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            q.displayQuestion();
            
            char answer = scanner.next().toUpperCase().charAt(0);
            
            // Validate input
            while (answer != 'A' && answer != 'B' && answer != 'C' && answer != 'D') {
                System.out.print("Invalid input! Please enter A, B, C, or D: ");
                answer = scanner.next().toUpperCase().charAt(0);
            }

            userAnswers.add(answer);
            correctAnswersList.add(q.getCorrectAnswer());

            if (q.isCorrect(answer)) {
                score++;
                System.out.println("✅ Correct!");
            } else {
                System.out.println("❌ Incorrect. The correct answer was: " + q.getCorrectAnswer());
            }
            System.out.println("-----------------------------------------");
        }

        scanner.close();
        showResults();
    }

    // Show final results
    private void showResults() {
        System.out.println("\n=========================================");
        System.out.println("           QUIZ COMPLETED!              ");
        System.out.println("=========================================");
        System.out.println("Your Score: " + score + " / " + questions.size());
        
        double percentage = (double) score / questions.size() * 100;
        System.out.printf("Percentage: %.2f%%\n", percentage);

        // Grade
        if (percentage >= 80) {
            System.out.println("Grade: A (Excellent! 🌟)");
        } else if (percentage >= 60) {
            System.out.println("Grade: B (Good Job! 👍)");
        } else if (percentage >= 40) {
            System.out.println("Grade: C (Keep Practicing! 📚)");
        } else {
            System.out.println("Grade: D (Review the basics and try again! 💪)");
        }

        // Show all correct answers
        System.out.println("\n--- Correct Answers Review ---");
        for (int i = 0; i < questions.size(); i++) {
            System.out.println("Q" + (i+1) + ": " + questions.get(i).getQuestionText());
            System.out.println("   Your Answer: " + userAnswers.get(i) + 
                             " | Correct Answer: " + correctAnswersList.get(i));
        }
        System.out.println("=========================================");
    }
}