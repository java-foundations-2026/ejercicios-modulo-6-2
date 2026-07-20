package modulo6_2_actividad12;

import java.util.Scanner;

public class Actividad12 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: limita los intentos.
    
    int intentos = 0;
    String clave;

    do {
        clave = input.nextLine();

        if (clave.equals("1234")) {
            System.out.println("Acceso concedido");
            break;
        } else {
            System.out.println("Contraseña incorrecta");
        }

        intentos++;
    } while (intentos < 3);
    
  }
}
