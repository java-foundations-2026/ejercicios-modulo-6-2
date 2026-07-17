package modulo6_2_actividad09;

import java.util.Scanner;

public class Actividad09 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: valida el número.
    int num = 0;
    double raiz = 0;
    while(num >= -10) {
    	num = input.nextInt();
    	if (num < 0) {

    	    System.out.println("Numero no valido");
    	    continue;
    	}
    	raiz = Math.sqrt(num);
        System.out.println("Raíz: " + raiz);
    }
    
  }
}
