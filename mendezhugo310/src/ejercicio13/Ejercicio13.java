/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 18/11/2026
 * Objetivo: Crear un array que almacene una secuencia aritmética
 */

package ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Dime un valor inicial (V): "); //Pedir valor inicial V
		int v = teclado.nextInt();
		
		System.out.print("Dime un valor incremental (I): "); //Pedir valor incremental I
		int in = teclado.nextInt();
		
		System.out.print("Dime un número (N): "); //Pedir número N (tamaño del array)
		int n = teclado.nextInt();
		
		int array[] = new int[n]; //Crear array de tamaño N
		
		for (int i=0; i<array.length; i++) { //Almacenar secuencia aritmética en el array
			array[i] = v;
			v = v+in;
		}
		
		for (int i=0; i<array.length; i++) { //Mostrar resultado
			System.out.println("Posición " + i + ": " + array[i]);
		}
		
		teclado.close();
	}
}
