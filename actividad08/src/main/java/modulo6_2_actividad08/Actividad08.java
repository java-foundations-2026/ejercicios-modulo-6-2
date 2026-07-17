package modulo6_2_actividad08;

import java.util.Scanner;

public class Actividad08 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: suma hasta -1.
    int inp = 0;
    int suma = 0;
    while (inp != -1) {
    	inp = input.nextInt();
    	if (inp == -1)
    		break;
    	suma += inp;
    }
    
    System.out.println("Suma: " + suma);
  }
}
