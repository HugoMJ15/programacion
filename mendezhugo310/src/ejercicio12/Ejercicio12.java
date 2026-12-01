/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 17/11/2026
 * Objetivo: Crear array de 10 enteros con menú de opciones
 */

package ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int array[] = new int[10]; //Crear array de tamaño 10
		//Variables que se usarán en el bucle
		String opcion;
		char letra;
		int v, p;
		
		do {
			//Mostrar menú
			System.out.println("Elige una opción:");
			System.out.println("a. Mostrar valores");
			System.out.println("b. Introducir valor");
			System.out.println("c. Salir");
			opcion = teclado.nextLine(); //Guardar opción elegida
			letra = opcion.charAt(0); //Inicializar "letra" con el valor de "opcion"
			
			if (letra == 'a') { //Opción 'a'
				
				System.out.println("Valores del array: ");
				
				for (int i=0; i<array.length; i++) { //Mostrar valores del array
					System.out.println("Posición " + i + ": " + array[i]);
				}
				
			} else if (letra == 'b') { //Opción 'b'
				
				System.out.print("Dime un valor entero (V): "); //Pedir el valor
				v = teclado.nextInt();
				
				System.out.print("Dime una posición del 0 al 9 (P): "); //Pedir la posición donde irá el valor
				p = teclado.nextInt();
				
				array[p] = v; //Asignar el valor V a la posición P
				
				System.out.println("Posición " + p + ": " + array[p]); //Mostrarlo
				teclado.nextLine();
				
			} else if (letra == 'c') { //Opción 'c' (salir)
				
			} else { //Evitar opciones inexistentes e indicarlo
				System.out.println("No existe esa opción");
			}
			
			System.out.println("-----------------------");
			
		} while (letra != 'c'); //Ejecutar programa mientras no se elija la opción 'c'
		
		System.out.println("Bye");
		
		teclado.close();
	}
}
