import java.rmi.*;

public interface ServerIntf extends Remote{
    public double CelsiusToFahrenheit(double c) throws RemoteException;
}