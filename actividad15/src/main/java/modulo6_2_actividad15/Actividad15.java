package modulo6_2_actividad15;

import java.util.Scanner;

public class Actividad15 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: usa los tres tipos de bucle.
    
    //metodo for
    System.out.print("For: ");
    for (int i = 1; i <=5 ; i++) {
    	System.out.print(i +" ");
    }
    
    //metodo while
    Scanner scWhile = new Scanner(System.in);
    int total = 0;
    int number=0;
    System.out.println("\nEscribe un numero (while)");
    while(number !=-1){
         number = scWhile.nextInt();
         if(number != -1) {
        	 total += number;
         }
    }
    System.out.println("Suma while: " + total);
    
    //metodo do while
    Scanner scDoWhile = new Scanner(System.in);
    int option = 0;
    do {
        System.out.println("Menu de metodos");

    	System.out.println("1. For. ");
    	System.out.println("2. While. ");
    	System.out.println("3. Do while. ");
    	System.out.println("0. Salir. ");
    	option = scDoWhile.nextInt();
    	if(option == 1) {
    		System.out.println("Elegiste el metodo For\n");
    	}else if(option == 2) {
    		System.out.println("Elegiste el metodo While\n");
    	}else if(option == 3) {
    		System.out.println("Elegiste el metodo Do While\n");
    	}
    	
    }while(option == 1 || option == 2 || option == 3 );
    System.out.println("Programa terminado");
    
    
    
  }
}
