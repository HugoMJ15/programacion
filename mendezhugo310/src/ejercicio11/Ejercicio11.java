/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 17/11/2026
 * Objetivo: Crear dos arrays de tamaño 100
 */

package ejercicio11;

public class Ejercicio11 {

	public static void main(String[] args) {
		
		//Crear arrays de tamaño 100
		int array1[] = new int [100];
		int array2[] = new int [100];
		
		for (int i=0; i<array1.length; i++) { //Array con valores del 1 al 100
			array1[i] = i+1;
		}
		
		for (int i=0; i<array2.length; i++) { //Array con valores del 100 al 1
			array2[i] = 100-i;
		}
		
		for (int i=0; i<array1.length; i++) { //Mostrar primer array
			System.out.println("Array 1 posición " + i + ": " + array1[i]);
		}
		
		System.out.print("------------------------------\n");
		
		for (int i=0; i<array2.length; i++) { //Mostrar segundo array
			System.out.println("Array 2 posición " + i + ": " + array2[i]);
		}
	}
}
