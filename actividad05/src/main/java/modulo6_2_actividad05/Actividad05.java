package modulo6_2_actividad05;

import java.util.Scanner;

public class Actividad05 {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println("Escriba los numero que desee sumar y escribe -1 para terminar");
    int total = 0;
    int value = 0;
    while (value != -1) {
      value = input.nextInt();
      if (value != -1) {
    	  total += value;
      }
    }
    System.out.println("Suma: " + total);
    input.close();
  }
}
