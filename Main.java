import java.util.Scanner;
public class Main{
    public static void showWelcome(){
        System.out.println("================");
        System.out.println("    ANOQUIZ     ");
        System.out.println("================");
    }
    public static void displayQuestion(
            String question,
            String a,
            String b,
            String c,
            String d
    ){
        System.out.println("\n"+question);
        System.out.println("A: "+a);
        System.out.println("B: "+b);
        System.out.println("C: "+c);
        System.out.println("D: "+d);
    }
    public static int checkAnswer(String answer,String correctAnswer){
        if(answer.equalsIgnoreCase(correctAnswer)){
            System.out.println("CORRECT");
            return 1;
        }
        System.out.println("INCORRECT");
        return 0;
    }
    public static String readAnswer(Scanner sc){
        while(true){
            System.out.println("Enter your choice(A/B/C/D)");
            String choice = sc.nextLine().trim().toUpperCase();
            if(choice.equals("A") || choice.equals("B") || choice.equals("C")|| choice.equals("D")){
                return choice;
            }
            System.out.println("Wrong choice! Try again");
        }
    }
    public static void main(String[] args){
        showWelcome();

        Scanner sc  = new Scanner(System.in);
        int score = 0;


        System.out.println("Enter your name: ");

        String name = sc.nextLine().trim();
        if(name.isEmpty()){
            name  ="Player";
        }
        System.out.println("\nWelcome " + name + "!");
        System.out.println("Answer the following questions.");

        // Question 1
        displayQuestion(
                "Q1. What executes Java bytecode?",
                "JDK",
                "JVM",
                "Java Compiler",
                "IDE"
        );

        String answer = readAnswer(sc);

        score+=checkAnswer(answer,"B");

        displayQuestion(
                "Q2. What is the value of x after int x = 5; x++;?",
                "4",
                "5",
                "6",
                "7"
        );
        String answer2 = readAnswer(sc);
        score+=checkAnswer(answer2,"C");

        displayQuestion(
                "Q3. How do we compare String content?",
                "equals()",
                "==",
                "compare()",
                "same()"
        );
       String answer3 = readAnswer(sc);
        score+=checkAnswer(answer3,"A");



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