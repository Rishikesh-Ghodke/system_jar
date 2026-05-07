import java.rmi.*;

public class AddClient {
    public static void main(String args[]) {
        try {
            String serverURL = "rmi://" + args[0] + "/AddServer";
            AddServerIntf obj = (AddServerIntf) Naming.lookup(serverURL);

            double d1 = Double.parseDouble(args[1]);
            double d2 = Double.parseDouble(args[2]);

            System.out.println("Sum = " + obj.add(d1, d2));

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
