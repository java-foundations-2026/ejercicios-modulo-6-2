package modulo6_2_actividad13;

import java.util.Scanner;

public class Actividad13 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: calcula cantidad y promedio.
    
    int cantidad = 0;
    double suma = 0;
    double nota;

    do {
        nota = input.nextDouble();

        if (nota != -1) {
            suma += nota;
            cantidad++;
        }
    } while (nota != -1);

    double promedio = suma / cantidad;

    System.out.println("Cantidad: " + cantidad);
    System.out.println("Promedio: " + promedio);
    
  }
}
