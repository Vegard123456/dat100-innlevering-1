import java.util.Scanner;

public class O2 {
    
  public static void main(String args[]) {

    Scanner in = new Scanner(System.in);
    
    for (int i = 1; i <= 10; i++) {
        
        int p;
        
        while (true) {
            System.out.print("Skriv poengsum: ");
            p = in.nextInt();
            
            if (p >= 0 && p <= 100) {
                break;
            } else {
                System.out.println("Ugyldig poengsum, prøv igjen");
            }
        }
        
        if (p >= 90 && p <= 100) {
            System.out.println("Karakter: A");
        } else if (p >= 80 && p < 90) {
            System.out.println("Karakter: B");
        } else if (p >= 60 && p < 80) {
            System.out.println("Karakter: C");
        } else if (p >= 50 && p < 60) {
            System.out.println("Karakter: D");
        } else if (p >= 40 && p < 50) {
            System.out.println("Karakter: E");
        } else if (p >= 0 && p < 40 ) {
            System.out.println("Karakter: F");
        } else {
            System.out.println("Ikke gyldig poengsum");
        }
    }
  } 
}

