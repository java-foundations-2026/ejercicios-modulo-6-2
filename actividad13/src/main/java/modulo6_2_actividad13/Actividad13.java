package modulo6_2_actividad13;

import java.util.Scanner;

public class Actividad13 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    // TODO: calcula cantidad y promedio.
    double total= 0;
    int contarNotas=0;
    System.out.println("Escribe tus notas");
    double nota = input.nextDouble();
  
	  while(nota !=-1) {
		  total +=nota;
		  contarNotas ++;
		  nota= input.nextDouble();
	  }
	  if (contarNotas > 0) {
		  double promedio = total / contarNotas;
		  System.out.println("Cantidad de notas: " + contarNotas);
		  System.out.println("Promedio de todas las notas: " + promedio);
	  }
  }
}