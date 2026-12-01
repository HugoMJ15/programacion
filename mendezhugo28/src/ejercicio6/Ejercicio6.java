/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 20/10/2026
 * Objetivo: Leer un número y mostrar su cuadrado hasta leer uno negativo
 */

package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Pedir el número
		int numero;
		System.out.print("Introduce un número (negativo para terminar): ");
		numero = teclado.nextInt();
		//Declarar la variable del resultado
		int resultado;
		//Bucle
		while (numero >= 0) { //Mientras el número sea positivo
			resultado = numero * numero; //Calcular el cuadrado del numero y guradarlo en el resultado
			System.out.println("El cuadrado de " + numero + " es " + resultado); //Mostrar resultado
			System.out.print("Introduce otro número (negativo para terminar): "); //Pedir otro número
			numero = teclado.nextInt();
		}
		
		teclado.close();

	}

}
