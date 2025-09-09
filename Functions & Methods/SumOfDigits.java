import java.util.*;

public class SumOfDigits { 
    public static int Sum_of_Digits(int n) {
        int sumOfDigits = 0;

        while (n > 0) {
            int lastDigit = n % 10;
            sumOfDigits += lastDigit;
            n /= 10;
        }
        return sumOfDigits;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any Digits = ");
        int number = sc.nextInt();
        System.out.print("Sum of Digits is = " + Sum_of_Digits(number));
        sc.close();
    }

}
