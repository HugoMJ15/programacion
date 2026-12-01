/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 10/11/2026
 * Objetivo: Pedir dos números N y M, crear array de tamaño N, escribir M en sus posiciones y mostrarlo
 */

package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Dime un número (N): ");
		int n = teclado.nextInt(); //Número de veces que se va a repetir el número (tamaño del array)
		
		int m[] = new int[n]; //Declarar e instanciar M
		
		System.out.print("Dime otro número (M): ");
		int valor = teclado.nextInt(); //El valor que va a estar en las posiciones de M[]
		
		for (int i=0; i<m.length; i++) { //Escribir el valor en todas las posiciones de M[]
			
			m[i] = valor;
			System.out.println("En la posición " + i + " está el valor " + m[i]); //Mostrar resultado
		}
		
		teclado.close();
	}
}
