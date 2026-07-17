package modulo6_2_actividad11;

import java.util.Scanner;

public class Actividad11 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: suma diez números.
    int inp = 0;
    int counter = 0;
    int suma = 0;
    do {
    	inp = input.nextInt();
    	counter++;
    	suma += inp;
    	System.out.println("Suma: " + suma);
    }
    while(counter < 10);
  }
}
