import static java.lang.Math.*;
import java.util.Scanner;

public class O3 {
    
  public static void main(String args[]) {

    Scanner in = new Scanner(System.in);
    
    int n;
    
    while (true) {
        System.out.print("Skriv et heltall n > 0: ");
        n = in.nextInt();
        
        if (n > 0) {
            break;
        } else {
            System.out.print("Ugyldig tall, prøv igjen");
        }
    }
    
    int fakultet = 1;
    
    for (int i = 1; i <= n; i++) {
        fakultet *= i;
    }
    
    System.out.println("Fakultet for heltallet er: " + fakultet);
    
    in.close();
  } 
}


