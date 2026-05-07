import UpperCaseModule.*;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;
import org.omg.CosNaming.NamingContextPackage.*;

class UpperCaseServer {
    public static void main(String args[]) {
        try {
            ORB orb = ORB.init(args, null);

            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            UpperCaseImpl obj = new UpperCaseImpl();

            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(obj);
            UpperCase href = UpperCaseHelper.narrow(ref);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);

            ncRef.rebind(ncRef.to_name("UpperCase"), href);

            System.out.println("Server ready...");
            orb.run();

        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}