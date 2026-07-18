package modulo6_2_actividad14;

import java.util.Scanner;

public class Actividad14 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: compara ambos tipos de bucle.
    String palabraAcomparar = "hola";
    System.out.println("Escribe una palabra");
    String inputPalabra = input.next() ;
    //medoto con  WHILE

    while(!palabraAcomparar.equals(inputPalabra)){
    	System.out.println("La palabra escrita no coincide con (while)");
         inputPalabra = input.next() ;
    }
    System.out.println("Palabra comparada con while:  " + palabraAcomparar);
    
    //medoto con DO WHILE
    System.out.println("Escribe la palabra a comparar(do while)");
    do{
         inputPalabra = input.next() ;
         if(!palabraAcomparar.equals(inputPalabra)) {
        	 System.out.println("La palabra a comparar no coincide (do while)");
         }
    }while (!palabraAcomparar.equals(inputPalabra));
    
    System.out.println("Palabra comparada con do while:  " + palabraAcomparar);

  }
}
