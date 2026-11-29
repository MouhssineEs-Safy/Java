package Lessons.lesson1;

// Basic Java 3: Strings

 public class Lesson_2{
    public static void main (String[]args){
        System.out.println("Basic Java");
        System.out.println("");
        String name = "Mouhammed";
        System.out.println(name);

        System.out.println(name.length());
        System.out.println("");

        System.out.println("Name : "+name );
        System.out.println(String.format("Name : %s",name));

        System.out.println("");

        System.out.println("String Methods");
        System.out.println("hello".toUpperCase());
        System.out.println("HELLO".toLowerCase());

        System.out.println("");

        System.out.println(name.toUpperCase());
        System.out.println(name.toLowerCase());

        System.out.println("");

        System.out.println("Substrings");

        String Message = "Good Morning";
        System.out.println("");
        System.out.println(Message.length());
        System.out.println(Message.substring(0,4));
        System.out.println(Message.substring(5,12));
        System.out.println("");

        String Mess1 = (Message.substring(0,4));
        System.out.println(Mess1);

        System.out.println("");
        String Mess2 = (Message.substring(5,12));
        System.out.println(Mess2);

        System.out.println("");

        System.out.println(Mess1 +" "+  Mess2);


        // ==================================================


        System.out.println(Message.substring(5));
    }
}