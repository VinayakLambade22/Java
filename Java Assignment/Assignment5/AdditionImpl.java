import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class AdditionImpl extends UnicastRemoteObject implements Addition {

    protected AdditionImpl() throws RemoteException {
        super();
    }

    public int addNumbers(int[] numbers) throws RemoteException {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum;
    }

    public static void main(String[] args) {
        try {
            java.rmi.registry.LocateRegistry.createRegistry(1099);  
            AdditionImpl obj = new AdditionImpl();
            java.rmi.Naming.rebind("AdditionService", obj);  
            System.out.println("Addition Service is running...");
        } catch (Exception e) {
            System.out.println("Server error: " + e);
        }
    }
}
