/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 19/11/2026
 * Objetivo: Pedir dos números N y M, crear array de tamaño N, escribir M en sus posiciones y mostrarlo con métodos de Arrays
 */

package ejercicio15;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio15 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Dime un número (N): "); //Número de veces que se va a repetir el número M (tamaño del array)
		int n = teclado.nextInt();
		
		int numero[] = new int[n]; //Crear array de tamaño N
		
		System.out.print("Dime otro número (M): "); //Valor que se escribirá en el array
		int m = teclado.nextInt();
		
		Arrays.fill(numero, m); //Escribir M en todas las posiciones del array "numero"
			
		System.out.println(Arrays.toString(numero)); //Mostrar resultado convirtiendo el contenido del array en una cadena de caracteres
		
		teclado.close();
	}
}
