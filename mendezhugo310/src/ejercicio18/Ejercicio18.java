/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 19/11/2026
 * Objetivo: Crear array de tamaño 30, rellenarlo con valores randoms entre 0 y 9 y ordenarlos con métodos Arrays
 */

package ejercicio18;

import java.util.Arrays;

public class Ejercicio18 {

	public static void main(String[] args) {
		
		int numeros[] = new int[30]; //Crear array de tamaño 30
		
		for (int i=0; i<numeros.length; i++) { //Asignar valores randoms a cada posición
			
			numeros[i] = (int) (Math.random()*10);
			System.out.println("Posición " + i + ": " + numeros[i]);
		}
		
		System.out.println("---------------------------------");
		
		Arrays.sort(numeros); //Ordenar los números
		
		for (int i=0; i<numeros.length; i++) { //Mostrar array ordenado
			System.out.println("Posición " + i + ": " + numeros[i]);
		}
	}
}
