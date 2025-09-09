import java.util.Scanner;

public class EvenAndOdd {
    //find even and Odd number using function
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number = ");
        int num = sc.nextInt();
    
        if(isEven(num)){
            System.out.println("the number is even...");
        }
        else{
            System.out.println("the number is odd");
        }
        sc.close();
    }
    
    public static boolean isEven(int a){
        if(a % 2 == 0){
            return true;
        }
        else{
            return false;
        }
    }
}
