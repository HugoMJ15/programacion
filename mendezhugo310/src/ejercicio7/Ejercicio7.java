/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 16/11/2026
 * Objetivo: Pedir dos números P y Q, crear array con los valores desde P hasta Q, y mostrarlo
 */

package ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Dime un número (P): ");
		int p = teclado.nextInt(); //Número de inicio del rango
		
		System.out.print("Dime otro número (Q): ");
		int q = teclado.nextInt(); //Número de fin del rango
		
		int numeros[] = new int[q-p+1]; //Declarar e instanciar "numeros" (indicar el tamaño del array)
		
		for (int i=0; i<numeros.length; i++) { //Escribir el valor en todas las posiciones de numeros[]
			
			numeros[i] = p + i; //Guardar P + el valor de i
		}
		
		for (int i=0; i<numeros.length; i++) { //Mostrar resultado
			
			System.out.println("Posición " + i + ": " + numeros[i]);
		}
		
		teclado.close();
	}
}
