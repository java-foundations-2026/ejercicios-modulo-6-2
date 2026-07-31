package modulo6_2_actividad11;

import java.util.Scanner;

public class Actividad11 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: suma diez números.
    double num = 0;
    double suma = 0;
    int contador = 0;
    System.out.println("Escribe 10 números: ");
    do {
    	num = input.nextDouble();
    	suma += num;
    	contador ++;
    	
    }while(contador < 10);
    System.out.println("Suma: " + suma);
  }
}
