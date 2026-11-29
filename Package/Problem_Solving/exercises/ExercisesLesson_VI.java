package Problem_Solving.exercises;
// Java Training — Day 01
public class ExercisesLesson_VI {

    public static void main (String[]args){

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
        System.out.println(String.format("=> Age : %s",Age));
        System.out.println(String.format("=> City : %s",City));

        System.out.println(String.format("=> Salary: %s",Salary +" MAD"));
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
        double Keyboard_price = 6500.00 ;
        System.out.println(Keyboard_Product + " : " +Keyboard_price +" MAD");

    }
}
