package modulo6_2_actividad10;

import java.util.Scanner;

public class Actividad10 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: implementa el menú.
    int menu = 0;
    do {
    	System.out.println("1. Saludar");
    	System.out.println("2. Despedir");
    	System.out.println("0. Salir");
    	menu = input.nextInt();
    	
    	if(menu == 1) {
    		System.out.println("Hola");
    	}else if(menu == 2) {
    		System.out.println("Adios");
    	}
    	
    } while (menu != 0);
    System.out.println("Programa terminado");
  }
}
