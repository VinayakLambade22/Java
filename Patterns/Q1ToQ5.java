import java.util.Scanner;

public class Q1ToQ5 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter rows = ");
    int i = sc.nextInt();
    System.out.print("Enter columns = ");
    int j = sc.nextInt();
    
    Holow_Rectangle(i, j);
    Inverted_Rotated_Half_Pyramid(i);
    Inverted_Half_Pyramid_Numbers(i);
    Floyds_Triangle(i);
    Triangle_pattern(i);
    butterfly(i);
    Solid_Rombus(i);
    Holow_Rombus(i);
    Diamond(i);
    Reverse_number(i);
    Holow_Diamond(i);
    sc.close();
  }

  public static void Holow_Rectangle(int r, int c) {
    // outer loop
    // i=r
    for (int i = 1; i <= r; i++) {
      // inner loop
      // j=c
      for (int j = 1; j <= c; j++) {
        if (i == 1 || i == r || j == 1 || j == c) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }

  public static void Inverted_Rotated_Half_Pyramid(int n) {
    // i = rows
    // j = columns
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= (n - i); j++) {
        System.out.print(" ");
      }
      for (int j = 1; j <= i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void Inverted_Half_Pyramid_Numbers(int n) {
    // i=rows
    // j=columns
    // outer loop
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= (n - i + 1); j++) {
        System.out.print(j + " ");
      }
      System.out.println();
    }

  }

  public static void Floyds_Triangle(int n) {
    int counter = 1;
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= i; j++) {
        System.out.print(counter + " ");
        counter++;
      }
      System.out.println();
    }
  }

  public static void Triangle_pattern(int n) {
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= i; j++) {
        if ((i + j) % 2 == 0) {
          System.out.print("1");
        } else {
          System.out.print("0");
        }
      }
      System.out.println();
    }
  }

  public static void butterfly(int n) {

    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= i; j++) {
        System.out.print("*");
      }

      for (int j = 1; j <= 2 * (n - i); j++) {
        System.out.print(" ");
      }

      for (int j = 1; j <= i; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
    for (int i = n; i >= 1; i--) {
      for (int j = 1; j <= i; j++) {
        System.out.print("*");
      }

      for (int j = 1; j <= 2 * (n - i); j++) {
        System.out.print(" ");
      }

      for (int j = 1; j <= i; j++) {
        System.out.print("*");
      }

      System.out.println();
    }
  }

  public static void Solid_Rombus(int n) {
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= (n - i); j++) {
        System.out.print(" ");
      }
      for (int j = 1; j <= n; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void Holow_Rombus(int n) {
    for (int i = 1; i <= n; i++) {

      for (int j = 1; j <= (n - i); j++) {
        System.out.print(" ");
      }
      for (int j = 1; j <= n; j++) {
        if (i == 1 || i == n || j == 1 || j == n) {
          System.out.print("*");
        } else {
          System.out.print(" ");
        }
      }
      System.out.println();
    }
  }

  public static void Diamond(int n) {
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= (n - i); j++) {
        System.out.print(" ");
      }
      for (int j = 1; j <= (2 * i) - 1; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
    for (int i = n; i >= 1; i--) {

      for (int j = 1; j <= (n - i); j++) {
        System.out.print(" ");
      }
      for (int j = 1; j <= (2 * i) - 1; j++) {
        System.out.print("*");
      }
      System.out.println();
    }
  }

  public static void Reverse_number(int n) {

    for (int i = 1; i <= n; i++) {
      // Step 1. Print empty spaces
      for (int j = 0; j < (n - i); j++) {
        System.out.print(" ");
      }

      // Step 2. Start printing the numbers
      int number = 1;
      // boolean increasing = true;
      // while (number > 0) {
      // System.out.print(number);
      // if (number == i) {
      // increasing = false;
      // }
      // if (increasing == true) {
      // number++;
      // } else {
      // number--;
      // }
      // }
      for (int j = 1; j <= (2 * i) - 1; j++) {
        System.out.print(number);
        if (j < i) {
          number++;
        } else {
          number--;
        }
      }
      System.out.println();
    }
  }

  public static void Holow_Diamond(int n) {
    int spaces = 1;
    for (int row = 1; row <= (2 * n) - 1; row++) {
      // Print empty spaces before printing the stars
      if (row <= n) {
        // Print (N-row) spaces
        for (int j = 0; j < n - row; j++) {
          System.out.print(" ");
        }
      } else {
        // Print row-N spaces
        for (int j = 0; j < row - n; j++) {
          System.out.print(" ");
        }
      }

      // Print the stars
      if (row == 1 || row == (2 * n - 1)) {
        // we have to print only 1 star
        System.out.print("*");
      } else {
        // We have to print 2 stars with spaces in between
        // Print the stars along with spaces
        System.out.print("*");

        // Print empty spaces
        for (int j = 0; j < spaces; j++) {
          System.out.print(" ");
        }

        // Print another star
        System.out.print("*");

        // Now our row is done.
        if (row < n) {
          spaces += 2;
        } else {
          spaces -= 2;
        }
      }
      System.out.println();
    }
  }
}
