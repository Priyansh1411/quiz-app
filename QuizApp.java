import java.util.Scanner;

class Question {
    String questionText;
    String optionA;
    String optionB;
    String optionC;
    String optionD;
    char correctAnswer;

    Question(String questionText, String optionA, String optionB, String optionC, String optionD, char correctAnswer) {
        this.questionText = questionText;
        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
        this.correctAnswer = Character.toUpperCase(correctAnswer);
    }

    boolean askQuestion(Scanner sc) {
        System.out.println("\n" + questionText);
        System.out.println("A. " + optionA);
        System.out.println("B. " + optionB);
        System.out.println("C. " + optionC);
        System.out.println("D. " + optionD);
        System.out.print("Enter your answer (A/B/C/D): ");

        char userAnswer = Character.toUpperCase(sc.next().charAt(0));

        if (userAnswer == correctAnswer) {
            System.out.println("Correct!");
            return true;
        } else {
            System.out.println("Wrong! Correct answer is: " + correctAnswer);
            return false;
        }
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Question[] questions = {
            new Question(
                "What is the capital of India?",
                "Mumbai",
                "Delhi",
                "Kolkata",
                "Chennai",
                'B'
            ),
            new Question(
                "Which language is used for object-oriented programming?",
                "Java",
                "HTML",
                "CSS",
                "SQL",
                'A'
            ),
            new Question(
                "Which data structure stores elements in a dynamic list?",
                "ArrayList",
                "Scanner",
                "String",
                "Method",
                'A'
            ),
            new Question(
                "Which keyword is used to create a class in Java?",
                "function",
                "define",
                "class",
                "new",
                'C'
            ),
            new Question(
                "Which company developed Java?",
                "Microsoft",
                "Sun Microsystems",
                "Google",
                "Apple",
                'B'
            )
        };

        int score = 0;

        System.out.println("===== Welcome to the Java Quiz App =====");

        for (Question q : questions) {
            if (q.askQuestion(sc)) {
                score++;
            }
        }

        System.out.println("\n===== Quiz Finished =====");
        System.out.println("Your Score: " + score + "/" + questions.length);

        if (score == questions.length) {
            System.out.println("Excellent performance!");
        } else if (score >= 3) {
            System.out.println("Good job!");
        } else {
            System.out.println("Keep practicing!");
        }

        sc.close();
    }
}