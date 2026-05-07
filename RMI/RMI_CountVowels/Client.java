import java.rmi.*;
import java.util.Scanner;

public class Client{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            String serverURL = "rmi://localhost/Server";
            ServerIntf serInt = (ServerIntf) Naming.lookup(serverURL);

            System.out.println("Enter a string: ");
            String s = sc.nextLine();

            System.out.println("Number of vowels: " + serInt.CountVowels(s));
        }
        catch(Exception e){
            System.out.println("Exception at Server: " + e.getMessage());
        }
    }
}