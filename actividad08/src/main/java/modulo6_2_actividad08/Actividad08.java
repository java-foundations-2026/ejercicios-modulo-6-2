package modulo6_2_actividad08;

import java.util.Scanner;

public class Actividad08 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: suma hasta -1.
    
    int suma = 0;
    int valor = 0;

    while (valor != -1) {
        valor = input.nextInt();

        if (valor != -1) {
            suma += valor;
        }
    }

    System.out.println("Suma: " + suma);

  }
}
