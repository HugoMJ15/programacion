/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 28/10/2026
 * Objetivo: Leer números hasta escribir un 0 y mostrar cuántos son positivos y cuántos son negativos
 */

package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int positivos = 0; //Declarar los acumuladores e inicializarlos a 0
		int negativos = 0;
		int numero; //Declarar el número a introducir
		
		do { //Ejecutar bucle
			System.out.print("Dime un número (0 para terminar): "); //Pedir el número y guardarlo
			numero = teclado.nextInt();
			
			if (numero > 0) { //Si el número es positivo, sumar 1 al acumulador "positivos"
				positivos++;
				
			} else if (numero < 0) { //Si el número es negativo, sumar 1 al acumulador "negativos"
				negativos++;
				
			}
			
		} while (numero != 0); //Mientras el número introducido no sea 0
		
		//Mostrar los resultados
		System.out.println("Cantidad de números positivos: " + positivos);
		System.out.println("Cantidad de números negativos: " + negativos);
		
		teclado.close();

	}

}
