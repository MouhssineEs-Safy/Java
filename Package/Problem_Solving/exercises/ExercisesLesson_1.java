package Problem_Solving.exercises;

public class ExercisesLesson_1 {
    public static void main(String[] args) {
        // Exercise 1: Business card.
        // Declare variables and store values inside them

        String name = "Mouhssine";
        String jobe = "development web full stack java";
        String city = "New York";

        String BusinessCard;
        BusinessCard = String.format("Name : %s \nPosition : %s \nAddress : %s",name,jobe,city);
        System.out.println(BusinessCard);

        // Exercise 2: Greeting. Print

        System.out.println();        String UserName = "Sara";
        String GreetingMessage;
        // GreetingMessage = String.format("Good Morning %s !",UserName);
        // System.out.println(GreetingMessage);

        GreetingMessage = "Good Morning ";
        System.out.println(GreetingMessage + UserName + " !");
        System.out.println();

        // Exercise 3: Phone number.

        String countryCode = "+212";
        String space = " ";
        String operator = "600";
        String dash = "-";
        String number = "123456";

        String fullPhoneNumber = countryCode + space + operator + dash + number ;

        System.out.println(fullPhoneNumber);
        System.out.println();

        //  Exercise 4


        double num1 = 12.5;
        System.out.println(num1);
        double num2 = 7.25;
        System.out.println(num2);
        double num3 = 3.0;
        System.out.println(num3);
        double Total = num1 + num2 + num3;
        System.out.println(String.format("Total is : %s ",Total));

        System.out.println();

        // Exercise 5

        int clientnum1 = 5 ;
        int clientnum2 = 3 ;


        int TotalInt = clientnum1 + clientnum2;
        System.out.println(TotalInt);

        String clientStr1 = "5" ;
        String clientSte2 = "3" ;
        String TotalStr = String.format("%s + %s = %s",clientStr1,clientSte2,clientStr1+clientSte2);
        System.out.println(TotalStr);

        double clientDoub1 = 5.0;
        double clientDoub2 = 3.0;
        double TotalDoub = clientDoub1 + clientDoub2;

        System.out.println(String.format("Total Double : %s",TotalDoub));

        // Exercise 6
        System.out.println();

        System.out.println(1+2+"3");
        System.out.println("1" + 2 + 3);
        System.out.println(1 + 2 + "3" + 4 + 5);
        System.out.println("Total : " +2.5 + 2.5);
        System.out.println("Total : " + (2.5 + 2.5));

        // Exercise 8 (fixed)
        System.out.println();

        System.out.println("Cinema Ticket");
        System.out.println("Seat: " + "A" + 7);
        System.out.println("Price: " + 4.5 + " USD");
        System.out.println("Enjoy the movie!");

        // Output:
        // Cinema Ticket
        // Seat: A7
        // Price: 4.5 USD
        // Enjoy the movie!

        // Exercise 9
        System.out.println();

        System.out.println("+------------------------+");
        System.out.println("|  MOROCCAN RAILWAYS     |");
        System.out.println("|  Casablanca => Rabat   |");
        System.out.println("|  Price: " + 15.5 + " MA        |");
        System.out.println("+------------------------+");

    }
}



// Java Training — Day 01

/* class Main {

    public static void main (String[]args) {

        // Level 1 — Easy

        // Challenge 01: Personal Introduction System

        String Name = "Mike";
        int Age = 24;
        String City = "Safi";

        double Salary = 4500.5 ;
        String Position = "Junior Java Developer";
        String WelcomeMessage ;

        System.out.println("====================================");
        System.out.println("        EMPLOYEE PROFILE");
        System.out.print("====================================");
        System.out.println();
        System.out.println();

        System.out.println(String.format("=> Name : %s",Name));
        System.out.println(String.format("=> Age : %d%n",Age));
        System.out.println(String.format("=> City : %s",City));

        System.out.println(String.format("=> Salary:%.2f MAD%n",Salary));
        System.out.println(String.format("=> Position : %s",Position));

        // System.out.println();
        // System.out.print("====================================");
        System.out.println();

        WelcomeMessage = String.format("=> Welcome %s",Name +"\n=> We are happy to have you as a "+Position+".");
        System.out.println(WelcomeMessage);

        System.out.println();
        System.out.print("====================================");

        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();

        // Level 2 — Real-World Project
        // Challenge 02: Simple Invoice Generator

        // Business Requirements

        // Store Information

        String Store_Name = "TechStore";
        String Location = "Safi, Morocco";

        // 2. Customer Information
        String Customer_Name = "Mouhammed";
        String Invoice_Number="INV-2026-001";

        System.out.println("========================================");
        System.out.println ("          TECHSTORE INVOICE");
        System.out.println("========================================");
        System.out.println();

        System.out.println(String.format("Store    : %s",Store_Name));
        System.out.println(String.format("Location : %s",Location));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("         PRODUCTS");
        System.out.println("----------------------------------------");
        System.out.println();
        String Laptop_Product = "Laptop";
        double Laptop_price = 6500.00 ;
        System.out.println(Laptop_Product + "   : " +Laptop_price +" MAD");

        String Mouse_Product = "Mouse";
        double Mouse_price = 120.00 ;
        System.out.println(Mouse_Product + "    : " +Mouse_price +" MAD");

        String Keyboard_Product = "Keyboard";
        double Keyboard_price = 250.00 ;
        System.out.println(Keyboard_Product + " : " +Keyboard_price +" MAD");

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("         INVOICE SUMMARY");
        System.out.println("----------------------------------------");

        System.out.println();
        double Subtotal = (Laptop_price +Mouse_price+Keyboard_price);
        System.out.print(String.format("Subtotal : %.2f MAD %n",Subtotal));
        double Tax = 1374.00 ;
        System.out.print(String.format("Tax (20) : %.2f MAD %n",Tax));
        double finalTotal = (Subtotal + Tax);
        System.out.println();
        System.out.println("----------------------------------------");
        System.out.print(String.format("FINAL TOTAL  : %.2f MAD %n",finalTotal));
        System.out.println("----------------------------------------");

        System.out.println();
        String MessageStore = "Thank you for shopping with TechStore!";
        System.out.println(MessageStore);
        System.out.print("==================================================");

    }
}
 */
