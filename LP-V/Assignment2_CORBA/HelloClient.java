import HelloApp.*;
import org.omg.CosNaming.*;
import org.omg.CORBA.*;

public class HelloClient {
    public static void main(String args[]) {
        try {
            ORB orb = ORB.init(args, null);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            Hello helloImpl = HelloHelper.narrow(ncRef.resolve_str("Hello"));

            System.out.println(helloImpl.sayHello());

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
