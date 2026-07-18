package modulo6_2_actividad12;

import java.util.Scanner;

public class Actividad12 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: limita los intentos.
    int intentos = 3;
    String claveUsuario;
    String claveCorrecta= "secreto";
	System.out.println("Introduce la contraseña");
    do {
    	claveUsuario = input.nextLine();
    	intentos --;
    	if(!claveUsuario.equals(claveCorrecta) && intentos >0) {
    		System.out.println("Contraseña incorrecta.");
    		System.out.println("\nIntentos restantes " + intentos);

    	}else if (intentos == 0) {
    		System.out.println("Cuenta bloqueada");
    	}

    }while(!claveUsuario.equals(claveCorrecta) && intentos < 3);
    
    if(claveUsuario.equals(claveCorrecta)) {
    	System.out.println("Acceso concedido");
    }else {
    	System.out.println("Contraseña incorrecta");

    }
  }
}
