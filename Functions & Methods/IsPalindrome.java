import java.util.Scanner;

public class  IsPalindrome { 
    public static boolean isPalindrome(int number) {
        int palindrome = number;
        int reverse = 0;

        while (palindrome != 0) {
            int remainder = palindrome % 10;
            reverse = reverse * 10 + remainder;
            palindrome = palindrome / 10;
         }
         if (number == reverse){
            return true;
         }
         return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any Number = ");
        int num = sc.nextInt();

        if (isPalindrome(num)) {
            System.out.println("The Number " + num + " is Palindrome.");
        } else {
            System.out.println("The Number " + num + " is not palindrome.");
        }

        sc.close();
    }
}
