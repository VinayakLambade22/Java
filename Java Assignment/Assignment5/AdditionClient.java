import java.rmi.Naming;
import java.util.Scanner;

public class AdditionClient {
    public static void main(String[] args) {
        try {
            Addition stub = (Addition) Naming.lookup("rmi://localhost/AdditionService");

            Scanner scanner = new Scanner(System.in);
            System.out.println("Enter 5 numbers:");

            int[] numbers = new int[5];
            for (int i = 0; i < 5; i++) {
                numbers[i] = scanner.nextInt();
            }

            int sum = stub.addNumbers(numbers);
            System.out.println("The sum is: " + sum);

            scanner.close();
        } catch (Exception e) {
            System.out.println("Client error: " + e);
        }
    }
}
