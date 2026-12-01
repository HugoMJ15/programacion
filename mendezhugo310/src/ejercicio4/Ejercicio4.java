/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 05/11/2026
 * Objetivo: Pedir 20 números, almacenarlos en un array y mostrar la suma de los positivos y los negativos
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		final int TAMANO = 20; //Indicar el tamaño del array
		
		int numero[] = new int[TAMANO]; //Declarar e instanciar "numero"
		//Declarar e inicializar los acumuladores a 0
		int sumaPositivos = 0;
		int sumaNegativos = 0;
		
		for (int i=0; i<numero.length; i++) { //Pedir los números y guardarlos en el vector
			
			System.out.print("Dime un número: ");
			numero[i] = teclado.nextInt();
		}
		
		for (int i=0; i<numero.length; i++) { //Recorrer el vector
			
			if (numero[i]>0) { //Si el número escrito es mayor que 0
				
				sumaPositivos = numero[i] + sumaPositivos; //Sumarlo a los positivos
				
			} else if (numero[i]<0) { //Si el número escrito es menor que 0
				
				sumaNegativos = numero[i] + sumaNegativos; //Sumarlo a los negativos
			}
		}
		//Mostrar el resultado. Si no hay números positivos o negativos, se indica
		if (sumaPositivos == 0) {
			
			System.out.println("No hay números positivos");
			
		} else {
			
			System.out.println("Suma de los números positivos: " + sumaPositivos);
		}
		
		if (sumaNegativos == 0) {
			
			System.out.println("No hay números negativos");
			
		} else {
			
			System.out.println("Suma de los números negativos: " + sumaNegativos);
		}
		
		teclado.close();
	}
}

// Matrícula (moderna|antigua): [0-9]{4}[A-Z]{3}|[(MA)|(GR)][0-9]{4}[A-Z]{2}
