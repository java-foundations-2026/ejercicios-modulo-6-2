package modulo6_2_actividad06;

public class Actividad06 {
  public static void main(String[] args) {
    // TODO: crea la cuenta atrás.
	  
	  int i = 10;

	  while (i >= 0) {
	      System.out.print(i);

	      if (i > 0) {
	          System.out.print(" ");
	      }

	      i--;
	  }

	  System.out.println();
	  System.out.println("Blast Off!");
  }
}
