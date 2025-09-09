
import java.util.*;

public class SumofOddEven {

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        
        int num ;
        int choice;
        int evensum = 0;
        int Oddsum = 0;

        do{ 
            System.out.print("Enter number =");
            num=sc.nextInt();
            if (num % 2 == 0){
                    evensum += num;
            }
            else{
                Oddsum+=num;
            }
            System.out.print("do you want to continue ? press 1 for yes or 0 for no ");
                choice=sc.nextInt();
        }
        while(choice==1);  
            
        System.out.println("sum of even number is "+ evensum);
        System.out.println("sum of the odd number is " + Oddsum);
        sc.close();
        }

    }
