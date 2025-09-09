import java.util.*;

public class Areaofsquare { 
// Area of Square
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int side = sc.nextInt();

        int Area = side * side;

        System.out.println("area of the Square is "+Area);

        sc.close();

    }
}