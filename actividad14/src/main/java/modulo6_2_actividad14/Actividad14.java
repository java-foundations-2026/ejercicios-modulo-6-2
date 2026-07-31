package modulo6_2_actividad14;

import java.util.Scanner;

public class Actividad14 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: compara ambos tipos de bucle.
    int num = 0;
    num = input.nextInt();
    
    while (num > 4){
    	num ++;
    }
    System.out.println("While válido: " + num);
    
    do {
    	num ++;
    }
    	while (num > 5);
    	System.out.println("Do-while válido: " + num);
    
  }
}
