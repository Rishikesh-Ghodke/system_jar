import java.rmi.*;
import java.rmi.server.*;

public class ServerImpl extends UnicastRemoteObject implements ServerIntf{
    public ServerImpl() throws RemoteException{

    }
    
    public double CelsiusToFahrenheit(double c) throws RemoteException{
        return (9.0/5.0)*c + 32;
    }
}