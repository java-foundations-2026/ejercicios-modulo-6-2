package modulo6_2_actividad12;

import java.util.Scanner;

public class Actividad12 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: limita los intentos.
    String contras = "abcd";
    String inp = "";
    int counter = 0;
    boolean access = false;
    System.out.println("Escribes tu contraseña: ");
    while (access == false) {
    	inp = input.next();
    	if (inp.equals(contras)) {
    		access = true;
    		System.out.println("Acceso concedido");
    		break;
    		
    	}
    	System.out.println("Contraseña incorrecta");
    }
  }
}
