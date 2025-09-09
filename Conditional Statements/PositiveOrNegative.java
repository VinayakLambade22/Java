import java.util.*;
// Get a number from user and print whether it is positive or negative 
public class PositiveOrNegative { 
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int num = sc.nextInt();

        if (num>0) {

            System.out.println("Number is positive");
            
        }
        else if( num<0){

            System.out.println("print is negative");
        }
        else{

            System.out.println("equal to zero");
        }
         sc.close();

    }
}

