import java.rmi.*;
import java.util.Scanner;

public class Client{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            String serverURL = "rmi://localhost/Server";
            ServerIntf serInt = (ServerIntf) Naming.lookup(serverURL);

            System.out.println("Enter first string: ");
            String s1 = sc.nextLine();

            System.out.println("Enter second string: ");
            String s2 = sc.nextLine();

            System.out.println("Lexicographically larger string: " + serInt.CompareStrings(s1, s2));
        }
        catch(Exception e){
            System.out.println("Exception at Server: " + e.getMessage());
        }
    }
}