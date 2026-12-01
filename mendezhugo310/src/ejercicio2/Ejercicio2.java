/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 03/11/2026
 * Objetivo: Pedir 10 números, almacenarlos en un array y mostrar la suma
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		final int TAMANO = 10; //Indicar el tamaño del array
		
		int numero[] = new int[TAMANO]; //Declarar e instanciar "numero"
		int sumaNumeros = 0; //Declarar e inicializar el acumulador
		
		for (int i=0; i<numero.length; i++) { //Pedir los números y guardarlos en el vector
			
			System.out.print("Dime un número: ");
			numero[i] = teclado.nextInt();
			sumaNumeros = numero[i] + sumaNumeros; //Sumar al acumulador
		}
		
		System.out.println("Suma de todos los números: " + sumaNumeros); //Mostrar el resultado
		
		teclado.close();
	}
}
