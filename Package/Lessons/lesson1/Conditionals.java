package Lessons.lesson1;
// Basic Java 5: Conditionals branching in java ;
public class Conditionals {
    public static void main (String[]args) {

        System.out.println("Does 3 equal 3!");
        if(3 == 3 ) {
            System.out.println("Yes, 3 does equal 3!");
        }

        System.out.println();

        int Number1 = 32;
        int Number2 = 100;

        if(Number1 > Number2) {
            String MessageTrue = String.format("%s is greater than %s",Number1,Number2);
            System.out.println(MessageTrue);
        } else {
            String MessageFalse = String.format("%s is Lass than %s",Number1,Number2);
            System.out.println(MessageFalse);
        }

        System.out.println();
        System.out.println("rock paper");

        System.out.println();
        String playerA = "rock";
        String playerB = "rock";

        if(playerA.equals("rock") || playerB.equals("scissors")) {
            System.out.println("Someone Chose Rock!");
        }

        if(playerA.equals("rock")&& playerB.equals("scissors")) {
            String MessageWins = String.format("Your player A a Winner ! ");
            String Messagelose = String.format("Your player B a Loser ! ");
            System.out.println(MessageWins);
            System.out.println(Messagelose);
        }else if (playerB.equals("rock")&& playerA.equals("scissors")){
            String MessageWins = String.format("Your player B a Winner ! ");
            String Messagelose = String.format("Your player A a Loser ! ");
            System.out.println(MessageWins);
            System.out.println(Messagelose);

        }else{
            System.out.println("Play Again !");
        }
    }
}