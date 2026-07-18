package modulo6_2_actividad08;

import java.util.Scanner;

public class Actividad08 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: suma hasta -1.
    int total = 0;
    int value = 0;
    System.out.println("Escribe los digitos a sumar (-1 para sumar los digitos)");
    while (value != -1) {
    	value = input.nextInt();
    	if ( value != -1) {
    		total += value;
    	}
    }
	System.out.println("Resultado: " + total);

  }
}
