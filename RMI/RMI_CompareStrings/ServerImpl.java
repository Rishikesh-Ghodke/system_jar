import java.rmi.*;
import java.rmi.server.*;

public class ServerImpl extends UnicastRemoteObject implements ServerIntf{
    public ServerImpl() throws RemoteException{

    }
    
    public String CompareStrings(String s1, String s2) throws RemoteException{
        // compareTo returns >0 if s1 > s2
        return (s1.compareTo(s2) >= 0) ? s1 : s2;
    }
}