import java.rmi.*;
import java.util.Scanner;

public class Client{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            String serverURL = "rmi://localhost/Server";
            ServerIntf serInt = (ServerIntf) Naming.lookup(serverURL);

            System.out.println("Enter number: ");
            double num = sc.nextDouble();

            System.out.println("2 raised to the power " + num + " is: " + serInt.Power(num));
        }
        catch(Exception e){
            System.out.println("Exception at Server: " + e.getMessage());
        }
    }
}