/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 07/10/2026
 * Objetivo: Intercambiar dos variables
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int num1, num2, intermedio; //Inicializar variables
		
		System.out.print("Dar valor a num1: "); //Pedir números
		num1 = teclado.nextInt();
		
		System.out.print("Dar valor a num2: ");
		num2 = teclado.nextInt();
		
		System.out.println("Valor de num1 antes del intercambio: " + num1); //Mostrar números
		System.out.println("Valor de num2 antes del intercambio: " + num2);
		
		intermedio = num2; //Hacer intercambio
		num2 = num1;
		num1 = intermedio;
		
		System.out.println("Valor de num1 después del intercambio: " + num1); //Mostrar números
		System.out.println("Valor de num2 después del intercambio: " + num2);
		
		teclado.close();
		
	}

}
