package Lessons.lesson1;
// Basic Java 6: Loops
public class Lesson_5 {
    public static void main(String[]args) {
        System.out.println("0");
        System.out.println("1");
        System.out.println("2");
        System.out.println("3");
        System.out.println("4");
        System.out.println("5");

        // We gona to use a Loops

        for(int i = 0; i <= 10; i++) { //0,2,4,6,8,10
            //  for(int i = 0; i <= 10; i+=2){ //0,2,4,6,8,10
            //  for(int i = 0; i <= 10; i+=4){  //0,4,82,
            System.out.println("Number :"+i);
        }
        System.out.println();
        // lets say we wanted to print down
        for(int i = 10; i >= 0; i--) { //0,4,82,
            System.out.println("Number :"+i);
        }
        System.out.println();

        // We gona to use a Loops on String

        String title = "Pictures of You";
        String Name = "Mouhammed";
        System.out.println(Name.length());

        for(int a =0; a<Name.length(); a++) {
            char LetterName = Name.charAt(a);
            System.out.println(LetterName);
        }

        System.out.println();

        for(int i=0; i<15; i++) {
            char letter = title.charAt(i);
            System.out.println(letter);
        }


        System.out.println();

        //  Try a couple different ways of doing

        String UserName = "Mouhssine";
        for(int x = 0; x < UserName.length(); x++) {
            System.out.println(UserName.substring(x,x+1));
        }

        System.out.println();
        String Message = "Hello welcome";

        System.out.println(Message.substring(0, 5));
        System.out.println(Message.substring(6));

        //  =====================================

        for(char letter1 : Message.toCharArray()) {
            System.out.println(letter1);
        }

        //  While Loops

        int i = 0;
        while(i < Message.length()){
            char letter2 = Message.charAt(i);
            System.out.println(letter2);
            i++;
        }

    }
}
