package Lessons.lesson1;
// Basic Java 4: Integers, Doubles, and Booleans
public class Lesson_3 {
        public static void main(String[]args) {
            int intValue =20;
            double doubleValue = 12.12;
            boolean isBooleanValue =!true;

            System.out.println(intValue);
            System.out.println(doubleValue);
            System.out.println(isBooleanValue);

            System.out.println("");

            System.out.println("intValue + doubleValue ");
            System.out.println(intValue + doubleValue);
            System.out.println("");
            System.out.println(intValue - doubleValue);
            System.out.println(intValue * doubleValue);
            System.out.println(intValue / doubleValue);

            System.out.println("");
            double NumberCalu = (intValue + doubleValue);

            System.out.println(NumberCalu);

            System.out.println("");
            System.out.println(String.format("Total Value :%s",NumberCalu));

            System.out.println(isBooleanValue);

            if(isBooleanValue){
                String MessageTrue = "you have to sleep son";
                System.out.println(MessageTrue);
            }else{
                String MessageFales = "good boy";
                System.out.println(MessageFales);
            }

        }
}

//// Basic Java 4: Integers, Doubles, and Booleans
//class Main {
//    public static void main (String[]args) {
//        int num1 = 20;
//        double num2 = 2.0;
//        boolean  isTired =!true;
//        // System.out.println(num1 +num2);
//
//        double Total = num1 + num2 ;
//        System.out.println("NumA + NumB = "+Total);
//        Total = num1 - num2;
//        System.out.println(Total);
//        Total = num1 * num2;
//        System.out.println(Total);
//        Total = num1 / num2;
//        System.out.println(Total);
//        Total = num1 % num2;
//
//        System.out.println();
//
//        System.out.println("Number is : "+ num1);
//        System.out.println(String.format("Number is : %s ",num1));
//        System.out.println(String.format("Number is : %s",num2));
//
//        System.out.println();
//
//        System.out.println(isTired);
//
//        if(isTired == true){
//            String MessageTrue ="Take a break";
//            System.out.println(MessageTrue);
//        }else{
//            String MessageFalse = "keep working !";
//            System.out.println(MessageFalse);
//        }
//    }
//}