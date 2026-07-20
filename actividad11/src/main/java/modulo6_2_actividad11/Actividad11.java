package modulo6_2_actividad11;

import java.util.Scanner;

public class Actividad11 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: suma diez números.
    
    int suma = 0;
    int contador = 0;

    do {
        suma += input.nextInt();
        contador++;
    } while (contador < 10);

    System.out.println("Suma: " + suma);

  }
}
