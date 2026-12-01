/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 26/10/2026
 * Objetivo: Leer un número positivo N y mostrar su factorial
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Declarar las variables
		int N;
		int factorial = 1; //Inicializar a 1
		
		System.out.print("Dime un número positivo: "); //Pedir el valor de N
		N = teclado.nextInt();
		
		if (N >= 0) { //Hacer bucle si N es positivo
			
			for (int i=N; i>=1; i--) { //Empieza en N, mientras i>=1, bajar 1 en cada repetición
				
				factorial = factorial*i; //Multiplica el resultado acumulado por el número actual
				
			}
			
			System.out.println("El factorial de " + N + " es: " + factorial); //Mostrar resultado
			
		} else { //Si no
			
			System.out.println("Número incorrecto");
		}
		
		teclado.close();

	}

}
