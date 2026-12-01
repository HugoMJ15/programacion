/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 19/11/2026
 * Objetivo: Crear un array que almacene una secuencia de 1, 2, 2, 3, 3, 3... hasta 10
 */

package ejercicio14;

public class Ejercicio14 {

	public static void main(String[] args) {
		
		int numeros[] = new int[55]; //Crear el array de 55 posiciones
		
		int posicion = 0; //Variable para controlar las posiciones
		
		for (int numero=1; numero<=10; numero++) { //Cuando el bucle de dentro termine, pasar al siguiente número hasta 10
			
			for (int i=1; i<=numero; i++) { //Colocar el número tantas veces como su valor
				
				numeros[posicion] = numero;
				posicion++;
			}
		}
		
		for (int i=0; i<numeros.length; i++) { //Mostrar el resultado
			System.out.print(numeros[i] + " ");
		}
	}
}
