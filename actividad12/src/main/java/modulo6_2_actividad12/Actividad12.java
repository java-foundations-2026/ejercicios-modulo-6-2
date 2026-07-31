package modulo6_2_actividad12;

import java.util.Scanner;

public class Actividad12 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: limita los intentos.
    String clave = "";
    int cont = 0;
    System.out.println("Escribe la contraseña");
    do {
    	
        clave = input.next();
        
        if (clave.equals("1234")) {
        	System.out.println("Acceso permitido.");
        	break;
        }else 
        	System.out.println("Contraseña incorrecta.");
            cont ++;
    }
     while (cont < 3);
    
    	if (cont == 3) {
    		System.out.println("No tienes más intentos");
    }
    }
  }

