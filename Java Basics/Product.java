import java.util.*;

public class Product {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int g = sc.nextInt();
        // int sum = a+g;

        int product = a * g;

        System.out.print(product);
        sc.close();
    }
}