import java.util.*;

public class Billofitems {
//Bill of Items
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        float pen = sc.nextFloat();
        float pencil = sc.nextFloat();
        float eraser = sc.nextFloat();

        float total = pen + pencil + eraser;

        System.out.println("total cost =" + total);

        float newtotal = total + (0.18f * 100);

        System.out.println("18% discount =" + newtotal);
        sc.close();
    }
}