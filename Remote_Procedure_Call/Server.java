package Remote_Procedure_Call;

import java.rmi.Naming;

public class Server {
    public static void main(String[] args) {
        try {
            // Create the implementation object
            Calculator calculator = new CalculatorImpl();

            // Bind the object to the RMI registry with a name
            Naming.rebind("CalculatorService", calculator);

            System.out.println("Server is running...");
        } catch (Exception e) {
            System.out.println("Server error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
