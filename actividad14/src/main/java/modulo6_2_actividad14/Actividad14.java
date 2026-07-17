package modulo6_2_actividad14;

import java.util.Scanner;

public class Actividad14 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: compara ambos tipos de bucle.
    int counter = 0;
    while (counter < 4) {
    	counter++;
    }
    System.out.println("While válido: " + counter);
    counter = 0;
    do {
    	counter++;
    }while (counter < 5);
    System.out.println("Do-while válido: " + counter);
    
    
  }
}
