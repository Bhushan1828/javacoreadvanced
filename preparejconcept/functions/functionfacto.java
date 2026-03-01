import java.text.NumberFormat.Style;
import java.util.Scanner;

public class functionfacto {
  public static void factovalue(int n) {
    
    int factorialval = 1;
    for (int i = n; i >= 1; i--) {
      factorialval = factorialval * i;
    }
    System.out.println("The factorial of value number"+ factorialval);
    return;

  }

  public static void main(String args[]) {

    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    factovalue(n);

  }
}