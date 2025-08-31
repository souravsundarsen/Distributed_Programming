package Remote_Procedure_Call;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

// Implementation of the Calculator interface
public class CalculatorImpl extends UnicastRemoteObject implements Calculator {
    protected CalculatorImpl() throws RemoteException {
        super();
    }

    @Override
    public int add(int a, int b) throws RemoteException {
        return a + b;
    }

    @Override
    public int subtract(int a, int b) throws RemoteException {
        return a - b;
    }
}
