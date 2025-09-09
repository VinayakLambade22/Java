public class Test3 {
    //what will be output this program
    public static void main(String[] args){
    int x, y, z;
    x = y = z = 2;
    x += y;
    y -= z;
    z /= (x + y);
    System.out.println(x + ", " + y + ", " + z);
    }
}
    