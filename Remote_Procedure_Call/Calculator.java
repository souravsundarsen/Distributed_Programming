package Remote_Procedure_Call;

import java.rmi.Remote;
import java.rmi.RemoteException;

// Remote interface
public interface Calculator extends Remote {
    int add(int a, int b) throws RemoteException;
    int subtract(int a, int b) throws RemoteException;
}
