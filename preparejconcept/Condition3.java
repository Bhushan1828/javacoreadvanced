import java.util.Scanner;
public class Condition3 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a numbers to check the conditions");
    int a = sc.nextInt();
    int b = sc.nextInt();

    if (a > b) {
      System.out.println("A is greater");
    } else {
      if (a > b) {

        System.out.println("a is greater number");
      } else {
        System.out.println("both are same number");
      }
    }

  }

}
