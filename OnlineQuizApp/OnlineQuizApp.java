import java.util.Scanner;

class Question {
    String questionText;
    String[] options;
    int correctOption; // index starting from 1

    public Question(String questionText, String[] options, int correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    public boolean askQuestion(Scanner scanner) {
        System.out.println("\n" + questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
        System.out.print("Your answer (1-" + options.length + "): ");
        int userAnswer = scanner.nextInt();
        return userAnswer == correctOption;
    }
}

public class OnlineQuizApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     Welcome to the Quiz App    ");
        System.out.println("================================");

        // Questions array
        Question[] quizQuestions = {
            new Question("Which language is used for Android development?",
                    new String[]{"Python", "Java", "C++", "PHP"}, 2),

            new Question("Which company developed Java?",
                    new String[]{"Microsoft", "Sun Microsystems", "Google", "Apple"}, 2),

            new Question("What does HTML stand for?",
                    new String[]{"Hyper Trainer Marking Language", "Hyper Text Markup Language", "Hyper Text Marketing Language", "High Text Markup Language"}, 2),

            new Question("Which data structure uses FIFO?",
                    new String[]{"Stack", "Queue", "Tree", "Graph"}, 2),

            new Question("Which symbol is used to comment a single line in Java?",
                    new String[]{"//", "/* */", "#", "<!-- -->"}, 1)
        };

        int score = 0;

        // Loop through questions
        for (Question q : quizQuestions) {
            boolean isCorrect = q.askQuestion(scanner);
            if (isCorrect) {
                System.out.println(" Correct!");
                score++;
            } else {
                System.out.println(" Wrong!");
            }
        }

        // Final result
        System.out.println("\n================================");
        System.out.println("Quiz Finished!");
        System.out.println("Your Score: " + score + " / " + quizQuestions.length);

        // Performance message
        if (score == quizQuestions.length) {
            System.out.println(" Excellent! Perfect Score!");
        } else if (score >= quizQuestions.length / 2) {
            System.out.println(" Good job! You passed.");
        } else {
            System.out.println(" Keep practicing! You can do better.");
        }
        System.out.println("================================");

        scanner.close();
    }
}