import java.util.Scanner;

public class Condition4 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter number to check the values");
    int button = sc.nextInt();

    if(button == 1){
      System.out.println("Hello sir");
    }
    else if(button == 2){
      System.out.println("Namste");
    }
    else if(button == 3){
      System.out.println("Bojungee Bhiyaa");
    }
    else{
      System.out.print("Enter a correct Number");
    }


  }
  
}
