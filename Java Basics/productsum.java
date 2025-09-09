import java.util.*;

public class productsum {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int g = sc.nextInt();
        int pruductprice = a * g;

        System.out.println(pruductprice);
        sc.close();
    }
}