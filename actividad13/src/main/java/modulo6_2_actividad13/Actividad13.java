package modulo6_2_actividad13;

import java.util.Scanner;

public class Actividad13 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: calcula cantidad y promedio.
    int cantidad = 0;
    double promedio = 0;
    double total = 0;
    double inp = 0;
    System.out.println("Escribes tu notas: ");
    while (inp != -1) {
    	inp = input.nextDouble();
    	if (inp == -1) {
    		break;
    	}
    	
    	total += inp;
    	cantidad++;
    }
    promedio = total / cantidad;
    
    System.out.println("Cantidad: " + cantidad);
    System.out.println("Promedio: " + promedio);
  }
}
