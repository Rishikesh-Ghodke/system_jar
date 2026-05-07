import java.rmi.*;

public interface ServerIntf extends Remote{
    public int Factorial(int n) throws RemoteException;
}