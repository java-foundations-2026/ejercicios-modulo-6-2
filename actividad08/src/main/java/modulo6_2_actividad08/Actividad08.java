package modulo6_2_actividad08;

import java.util.Scanner;

public class Actividad08 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: suma hasta -1.
    int val = 0;
    int suma = 0;
    while (val != -1) {
    	val = input.nextInt();
    	 if( val != -1) {
    	      suma += val;
    	      }
    	
    }System.out.println("Suma: " + suma);
  }
}
