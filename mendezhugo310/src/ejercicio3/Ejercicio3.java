/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 03/11/2026
 * Objetivo: Pedir 10 números, almacenarlos en un array y mostrar el máximo y el mínimo
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		final int TAMANO = 10; //Indicar el tamaño del array
		
		int numero[] = new int[TAMANO]; //Declarar e instanciar "numero"
		
		for (int i=0; i<numero.length; i++) { //Pedir los números y guardarlos en el vector
			
			System.out.print("Dime un número: ");
			numero[i] = teclado.nextInt();
		}
		//Declarar e inicializar las variables de los números máximo y mínimo al primer valor de "numero[]"
		int maximo = numero[0];
		int minimo = numero[0];
		
		for (int i=0; i<numero.length; i++) { //Recorrer el vector
			
			if (numero[i]>maximo) { //Si el número escrito es mayor que el anterior
				
				maximo = numero[i]; //Actualizar el valor del máximo
				
			} else if (numero[i]<minimo) { //Si el número escrito es menor que el anterior
				
				minimo = numero[i]; //Actualizar el valor del mínimo
			}
		}
		//Mostrar el resultado
		System.out.println("Número máximo: " + maximo);
		System.out.println("Número mínimo: " + minimo);
		
		teclado.close();
	}
}
