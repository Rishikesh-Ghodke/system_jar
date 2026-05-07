import java.rmi.*;
import java.rmi.server.*;

public class ServerImpl extends UnicastRemoteObject implements ServerIntf{
    public ServerImpl() throws RemoteException{

    }
    
    public double Division(double num1, double num2) throws RemoteException{
        if(num2 == 0) throw new ArithmeticException("Divide by zero");
        return num1 / num2;
    }
}