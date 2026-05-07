import java.rmi.*;

public interface ServerIntf extends Remote{
    public String CompareStrings(String s1, String s2) throws RemoteException;
}