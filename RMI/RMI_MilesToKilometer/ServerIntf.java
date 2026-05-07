import java.rmi.*;

public interface ServerIntf extends Remote{
    public double MilesToKilometer(double miles) throws RemoteException;
}