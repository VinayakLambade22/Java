import java.util.Scanner;

public class Average {

    // average three number using function

    public static double average(double x, double y, double z){
       double  average = ( x + y + z)/3;
    
        return average;
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.print("enter three number = ");
       double a = sc.nextDouble();
       double b = sc.nextDouble();
       double c =sc.nextDouble();
       
        System.out.println("Average is three number is = "+average(a, b, c ));
        sc.close();
    }

}