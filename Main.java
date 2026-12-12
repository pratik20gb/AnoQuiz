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
        String[] questions = {
                "Q1. What executes Java bytecode?",
                "Q2. What is the value of x after int x = 5; x++;?",
                "Q3. How do we compare String content?",
                "Q4. Java array indexing starts from?"
        };
        String[] correctAnswers = {"B", "C", "A", "C"};
        String[][] options = {
                {"JDK", "JVM", "Java Compiler", "IDE"},
                {"4", "5", "6", "7"},
                {"equals()", "==", "compare()", "same()"},
                {"1", "-1", "0", "2"}
        };
        if(questions.length != options.length ||  questions.length != correctAnswers.length){
            System.out.println("Error: Quiz data is incomplete!");
            sc.close();
            return;
        }

        int score = 0;

        System.out.println("Enter your name: ");

        String name = sc.nextLine().trim();
        if(name.isEmpty()){
            name  ="Player";
        }
        System.out.println("\nWelcome " + name + "!");
        System.out.println("Answer the following questions.");

        for (int i = 0; i < questions.length; i++) {

            displayQuestion(
                    questions[i],
                    options[i][0],
                    options[i][1],
                    options[i][2],
                    options[i][3]
            );

            String answer = readAnswer(sc);

            score += checkAnswer(answer, correctAnswers[i]);
        }

        // Final result
        System.out.println("\n=== GAME OVER ===");
        System.out.println("Player: " + name);
        System.out.println("Final Score: " + score + "/" + questions.length);

        if(score == questions.length){
            System.out.println("Congratulations! Perfect score!");
        }else if(score >= 2){
            System.out.println("Good job");
        }else{
            System.out.println("Sorry, you are too tight.");
        }
        sc.close();

    }
}