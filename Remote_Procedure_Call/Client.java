package Remote_Procedure_Call;

import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            // Look up the remote object in the RMI registry
            Calculator calculator = (Calculator) Naming.lookup("CalculatorService");

            // Call remote methods
            int sum = calculator.add(10, 5);
            int difference = calculator.subtract(10, 5);

            System.out.println("Addition: 10 + 5 = " + sum);
            System.out.println("Subtraction: 10 - 5 = " + difference);
        } catch (Exception e) {
            System.out.println("Client error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}

