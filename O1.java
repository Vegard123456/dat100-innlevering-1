import static java.lang.Math.*;
import java.util.Scanner;

public class O1 {
    
  public static void main(String args[]) {

    Scanner in = new Scanner(System.in);
    
    System.out.print("Skriv bruttoinntekt: ");
    
    double s = in.nextInt();
    
    if (s <= 217400) {
        System.out.println("0 Skatt");
    } else if (s > 217400 && s <= 306050) {
        System.out.println(s * 0.017 + "kr Skatt");
    } else if (s > 306050 && s <= 697150) {
        System.out.println(s * 0.04 + "kr Skatt");
    } else if (s > 697150 && s <=942400) {
        System.out.println(s * 0.137 + "kr Skatt");
    } else if (s > 942400 && s <= 1410750) {
        System.out.println(s * 0.167 + "kr Skatt");
    } else {
        System.out.print(s * 0.177 + "kr Skatt");
    }
  } 
}

