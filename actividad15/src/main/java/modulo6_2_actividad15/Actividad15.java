package modulo6_2_actividad15;

import java.util.Scanner;

public class Actividad15 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: usa los tres tipos de bucle.
    String str = "";
    for (int i = 1; i < 6; i++) {
    	str += i + " ";
    }
	System.out.println("For: " + str);
	int j = 0;
	int suma = 0;
	while (suma < 8) {
		j = input.nextInt();
		suma += j;
	}
	System.out.println("Suma while: ");
	j = 0;
	suma = 0;
	do {
		j = input.nextInt();
		suma += j;
	}while (suma < 8);
	System.out.println("Menú mostrado");
  }
}
