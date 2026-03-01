import java.util.Scanner;

public class greatenumb {
  public static void checktwo(long a, long b) {
    if (a > b) {
      System.out.println("greater number is:" + a);

    } else if (b > a) {
      System.out.println("greater number is:" + b);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    long a = sc.nextLong();
    long b = sc.nextLong();
    checktwo(a, b);

  }
}
