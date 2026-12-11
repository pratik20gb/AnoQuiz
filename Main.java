import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc  = new Scanner(System.in);
        int score = 0;

        System.out.println("=== AnoQuiz ===");
        System.out.println("Enter your name: ");

        String name = sc.nextLine().trim();
        if(name.isEmpty()){
            name  ="Player";
        }
        System.out.println("\nWelcome " + name + "!");
        System.out.println("Answer the following questions.");

        // Question 1
        System.out.println("\nQ1. What executes Java bytecode?");
        System.out.println("A. JDK");
        System.out.println("B. JVM");
        System.out.println("C. Java Compiler");
        System.out.println("D. IDE");

        System.out.println("Your answer : " );
        String answer = sc.nextLine().trim().toUpperCase();

        if(answer.equals("B")){
            System.out.println("Correct");
            score++;
        }else{
            System.out.println("Wrong! Correct answer is B");
        }
        // Question 2
        System.out.println("\nQ2. What is the value of x?");
        System.out.println("int x = 5;");
        System.out.println("x++;");
        System.out.println("A. 4");
        System.out.println("B. 5");
        System.out.println("C. 6");
        System.out.println("D. 7");

        System.out.print("Your answer: ");
        answer = sc.nextLine().trim().toUpperCase();

        if (answer.equals("C")) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer: C");
        }

        // Question 3
        System.out.println("\nQ3. How do we compare String content?");
        System.out.println("A. equals()");
        System.out.println("B. ==");
        System.out.println("C. compare()");
        System.out.println("D. same()");

        System.out.print("Your answer: ");
        answer = sc.nextLine().trim().toUpperCase();

        if (answer.equals("A")) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong! Correct answer: A");
        }


        // Final result
        System.out.println("\n=== GAME OVER ===");
        System.out.println("Player: " + name);
        System.out.println("Final Score: " + score + "/3");

        if(score == 3){
            System.out.println("Congratulations! Perfect score!");
        }else if(score >= 2){
            System.out.println("Good job");
        }else{
            System.out.println("Sorry, you are too tight.");
        }
        sc.close();

    }
}