import java.util.Scanner;

public class threenumavg {
  public static void threeavg(int a, int b, int c){
    int avgs = (a + b + c) / 3;
    System.out.println(avgs);
    return;
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = sc.nextInt();
    threeavg(a, b, c);
    
  }
}
