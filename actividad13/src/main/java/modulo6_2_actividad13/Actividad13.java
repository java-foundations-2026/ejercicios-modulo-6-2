package modulo6_2_actividad13;

import java.util.Scanner;

public class Actividad13 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: calcula cantidad y promedio.
    double nota = 0;
    double suma = 0;
    int cantNotas = 0;
    
    System.out.println("Escribe tus notas");
    nota = input.nextDouble();
    
    while (nota != -1) {
    	suma += nota;
    	cantNotas ++;
    	nota = input.nextDouble();
    }
    System.out.println("Cantidad: " + cantNotas);
	System.out.println("Promedio: " + suma/cantNotas);
  }
}
