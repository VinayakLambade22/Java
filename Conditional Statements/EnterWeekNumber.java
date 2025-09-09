import java.util.*;

public class EnterWeekNumber {  
    // Input week number (1-7) and print week name
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("enter week number (1-7) : ");
    int num = sc.nextInt();
    switch (num){
        case 1 : System.out.println("Sunday");
        break;

        case 2 :System.out.println("monday");
        break;

        case 3 :System.out.println("tuesday");
        break;

        case 4 :System.out.println("wednesday");
        break;

        case 5 :System.out.println("Thursday");
        break;

        case 6 :System.out.println("Friday");
        break;

        case 7 :System.out.println("Saturday");
        break;

        default:
        System.out.println("valid input");

    }
    sc.close();
}
}