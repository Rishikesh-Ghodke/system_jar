// package Assignment1;

import java.rmi.*;
import java.util.Scanner;

public class AddClient
{
    public static void main(String args[])
    {
        try
        {
            Scanner sc = new Scanner(System.in);

            String url = "rmi://localhost/AddServer";

            AddServerIntf obj = (AddServerIntf) Naming.lookup(url);

            // Addition
            System.out.println("Enter two numbers for Addition:");
            double a = sc.nextDouble();
            double b = sc.nextDouble();
            System.out.println("Add: " + obj.add(a, b));

            // Subtraction
            System.out.println("Enter two numbers for Subtraction:");
            a = sc.nextDouble();
            b = sc.nextDouble();
            System.out.println("Subtract: " + obj.subtract(a, b));

            // Multiplication
            System.out.println("Enter two numbers for Multiplication:");
            a = sc.nextDouble();
            b = sc.nextDouble();
            System.out.println("Multiply: " + obj.multiply(a, b));

            // Division
            System.out.println("Enter two numbers for Division:");
            a = sc.nextDouble();
            b = sc.nextDouble();
            System.out.println("Divide: " + obj.divide(a, b));

            // Power
            System.out.println("Enter base and power:");
            int base = sc.nextInt();
            int power = sc.nextInt();
            System.out.println("Power: " + obj.power(base, power));

            // Factorial
            System.out.println("Enter number for Factorial:");
            int n = sc.nextInt();
            System.out.println("Factorial: " + obj.factorial(n));

            sc.nextLine(); // clear buffer

            // Count Vowels
            System.out.println("Enter string to count vowels:");
            String str = sc.nextLine();
            System.out.println("Vowels: " + obj.countVowels(str));

            // Compare Strings
            System.out.println("Enter first string:");
            String s1 = sc.nextLine();

            System.out.println("Enter second string:");
            String s2 = sc.nextLine();

            System.out.println("Lexicographically Larger String: "
                                + obj.compare(s1, s2));

            // Celsius to Fahrenheit
            System.out.println("Enter temperature in Celsius:");
            double celsius = sc.nextDouble();

            System.out.println("Fahrenheit: " + obj.convert(celsius));

            sc.close();
        }
        catch (Exception e)
        {
            System.out.println(e);
        }
    }
}





// // package Assignment1;

// import java.rmi.*;
 
// public class AddClient
// {
//     public static void main(String args[])
//     {
//         try { 
//             String url = "rmi://localhost/AddServer";

//             AddServerIntf obj = (AddServerIntf) Naming.lookup(url);

//             System.out.println("Add: " + obj.add(5, 3));
//             System.out.println("Subtract: " + obj.subtract(10, 5));
//             System.out.println("Multiply: " + obj.multiply(5, 3));
//             System.out.println("Divide: " + obj.divide(15, 3));
//             System.out.println("Power: " + obj.power(15, 3));
//             System.out.println("Factorial: " + obj.factorial(5));
//             System.out.println("Vowels: " + obj.countVowels("hello"));
//             System.out.println("Compare: " + obj.compare("apple", "banana"));
//         }
//         catch (Exception e)
//         {
//             System.out.println(e);
//         }
//     }
// }