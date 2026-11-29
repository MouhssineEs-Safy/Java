package Problem_Solving.exercises;

// 3. Problem Solving — Day 02
// Level 1 — Easy: Username Formatter

public class Training_Day02Review {

    public static void main (String[]args){

        System.out.println("========== USER PROFILE ==========");
        System.out.println();

        String userName = "mOuHaMmEd Developer";
        System.out.println(String.format("User Name : %s",userName));
        System.out.println("Length : "+userName.length());
        System.out.println();

        String UppName = userName.toUpperCase();
        System.out.println(String.format("Uppercase : %s",UppName));

        String LowerName = userName.toLowerCase();
        System.out.println(String.format("Lowercase : %s",LowerName));
        System.out.println();

        String FirstName = userName.substring(0,9);
        System.out.println(String.format("First Name: %s",FirstName));

        String position = userName.substring(9,19);
        System.out.println(String.format("Position : %s",position));
        System.out.println();

        System.out.println("==================================");

        // Level 2 — Real-world: Customer Data Formatter


        System.out.println("====================================");
        System.out.print("         CUSTOMER INFORMATION");
        System.out.println("====================================");
        System.out.println();

        String customerData = "MOHAMMED EL AMRANI";
        System.out.println(String.format("Original Name : %s",customerData));
        System.out.println(String.format("Characters: %s ",customerData.length()));

        System.out.println();

        String UppercaseName = customerData.toUpperCase();
        System.out.println(String.format("Uppercase : %s",UppercaseName));

        String LowercaseName = customerData.toLowerCase();
        System.out.println(String.format("Lowercase : %s",LowercaseName));

        System.out.println();

        String First_Name = customerData.substring(0,8);
        System.out.println(String.format("First Name: %s ",First_Name));

        String Last_Name = customerData.substring(9);
        System.out.println(String.format("Last Name: %s ",Last_Name ));

        System.out.println();

        System.out.println("==================================");

    }
}
