package modulo6_2_actividad09;

import java.util.Scanner;

public class Actividad09 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    double number;
    // TODO: valida el número.
     do {
    	 System.out.println("Escribe un numero que no sea negativo");
    	 number = input.nextDouble();
    	 if (number < 0) {
    		 System.out.println("Por favor pon un numero no negativo");
    		 number = input.nextDouble();
    	 }
     }while(number < 0);
     double raiz = Math.sqrt(number);
     System.out.println("Resultado: " + raiz);
  }
}
