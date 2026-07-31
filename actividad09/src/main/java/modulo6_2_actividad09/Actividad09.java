package modulo6_2_actividad09;

import java.util.Scanner;

public class Actividad09 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: valida el número.
    double val = 0;
    
    do{
    	System.out.println("Introduce un número para hallar la raiz cuadrada:");
   
    val = input.nextInt();
    if (val <= 0) {
    	System.out.println("Número no valido");
    	}
    } 
    while (val <= 0);
    System.out.println("Raíz: " + Math.sqrt(val));
    
  }
}
