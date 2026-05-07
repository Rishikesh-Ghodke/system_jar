import java.rmi.*;
import java.util.Scanner;

public class Client{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            String serverURL = "rmi://localhost/Server";
            ServerIntf serInt = (ServerIntf) Naming.lookup(serverURL);

            System.out.println("Enter num1: ");
            double num1 = sc.nextDouble();

            System.out.println("Enter num2: ");
            double num2 = sc.nextDouble();

            double result = serInt.Division(num1, num2);
            System.out.println("Answer from Server: " + result);
        }
        catch(ArithmeticException ae){
            System.out.println("Error: " + ae.getMessage());
        }
        catch(Exception e){
            System.out.println("Exception at Server: " + e.getMessage());
        }
    }
}