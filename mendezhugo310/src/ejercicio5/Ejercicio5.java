/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 09/11/2026
 * Objetivo: Pedir 20 números, almacenarlos en un array y mostrar la media
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		final int TAMANO = 20; //Indicar el tamaño del array
		
		int numero[] = new int[TAMANO]; //Declarar e instanciar "numero"
		
		double sumaNumeros = 0; //Declarar e inicializar el acumulador a 0
		
		for (int i=0; i<numero.length; i++) { //Pedir los números y guardarlos en el vector
			
			System.out.print("Dime un número: ");
			numero[i] = teclado.nextInt();
			sumaNumeros = numero[i] + sumaNumeros; //Sumar los números al acumulador
		}
		//Mostrar la media
		System.out.println("La media de los números escritos es: " + (sumaNumeros / numero.length));
		
		teclado.close();
	}
}
