import java.util.*;

public class Condition2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the number:");
    int num = sc.nextInt();
    if (num % 2 == 0) {
      System.out.print("Even number");
    } else {
      System.out.println("Odd");
    }

  }
}
