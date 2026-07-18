package modulo6_2_actividad11;

import java.util.Scanner;

public class Actividad11 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: suma diez números.
    int i=0;
    int number;
    int total=0;
    
	System.out.println("Escribe los 10 numeros a sumar");

    do {
    	number = input.nextInt();
    	total += number;
    	i++;
    }while(i < 10);
    System.out.println("Suma: " + total);
  }
}
