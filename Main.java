import java.util.ArrayList;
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


        Questions q1 = new Questions(
                "What executes Java Bytecode?",
                new String[]{"JDK","JVM","Compiler","IDE"},
                "B");

        Questions q2 = new Questions(
                "What is the value of x after int x = 5; x++;?",
                new String[]{"4", "5", "6","10"},
                "C"
        );

        Questions q3 = new Questions(
                "How do we compare String content?",
                new String[]{"equals()", "==", "compare()", "same()"},
                "A"
        );

        Questions q4 = new Questions(
                "Java array indexing starts from?",
                new String[]{"1", "-1", "0", "2"},
                "C"
        );

        ArrayList<Questions> questionBank = new ArrayList<>();
        questionBank.add(q1);
        questionBank.add(q2);
        questionBank.add(q3);
        questionBank.add(q4);



        int score = 0;

        System.out.println("Enter your name: ");

        String name = sc.nextLine().trim();
        if(name.isEmpty()){
            name  ="Player";
        }
        System.out.println("\nWelcome " + name + "!");
        System.out.println("Answer the following questions.");

        for(Questions q : questionBank){
            String[] options = q.getOptions();
            displayQuestion(
                    q.getText(),
                    options[0],
                    options[1],
                    options[2],
                    options[3]
            );
            String answer = readAnswer(sc);
            score+=checkAnswer(answer,q.getCorrectAnswer());
        }

        // Final result
        System.out.println("\n=== GAME OVER ===");
        System.out.println("Player: " + name);
        System.out.println("Final Score: " + score + "/" + questionBank.size());

        if(score == questionBank.size()){
            System.out.println("Congratulations! Perfect score!");
        }else if(score >= 2){
            System.out.println("Good job");
        }else{
            System.out.println("Sorry, you are too tight.");
        }
        sc.close();

    }
}