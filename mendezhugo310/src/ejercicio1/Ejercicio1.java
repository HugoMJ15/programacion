/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 03/11/2026
 * Objetivo: Pedir 10 números, almacenarlos en un array y mostrarlos
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		final int TAMANO = 10; //Indicar el tamaño del array
		
		int numero[] = new int[TAMANO]; //Declarar e instanciar "numero"
		
		for (int i=0; i<numero.length; i++) { //Pedir los números y guardarlos en el vector
			
			System.out.print("Dime un número: ");
			numero[i] = teclado.nextInt();
		}
		
		for (int i=0; i<numero.length; i++) { //Mostrar los números y su posición
			
			System.out.println("En la posición " + i + " está el valor " + numero[i]);
		}
		
		teclado.close();
	}
}
