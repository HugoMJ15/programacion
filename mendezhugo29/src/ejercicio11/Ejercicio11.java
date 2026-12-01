/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 28/10/2026
 * Objetivo: Sumar y mostrar los pares y los impares entre 100 y 200 por separado
 */

package ejercicio11;

public class Ejercicio11 {

	public static void main(String[] args) {
		//Declarar e inicializar los acumuladores a 0
		int sumaPares = 0;
		int sumaImpares = 0;
		
		for (int i=100; i<=200; i++) { //El contador empieza en 100, hasta llegar a 200, sumar 1 al contador cada repetición
			
			if (i % 2 == 0) { //Si el número es par
				sumaPares = i + sumaPares; //Sumar al acumulador de los pares
				
			} else { //Si no
				sumaImpares = i + sumaImpares; //Sumar al acumulador de los impares
			}
		}
		//Mostrar los resultados
		System.out.println("Suma total de los pares: " + sumaPares);
		System.out.println("Suma total de los impares: " + sumaImpares);

	}

}
