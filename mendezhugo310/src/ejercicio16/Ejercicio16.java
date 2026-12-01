/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 19/11/2026
 * Objetivo: Crear un array que almacene una secuencia de 1, 2, 2, 3, 3, 3... hasta 10 con Arrays.fill()
 */

package ejercicio16;

import java.util.Arrays;

public class Ejercicio16 {

	public static void main(String[] args) {
		
		int numeros[] = new int[55]; //Crear el array de 55 posiciones
		
		int posicion = 0; //Variable para controlar las posiciones
		
		for (int numero=1; numero<=10; numero++) { //Rellenar el array
			//numeros: el array que se va a rellenar
			//posicion: posición inicial
			//posicion + numero: posición final (no se incluye)
			//numero: valor que se va a introducir
			Arrays.fill(numeros, posicion, posicion + numero, numero);
			posicion = posicion + numero; //Actualizar la posición
		}
		
		for (int i=0; i<numeros.length; i++) { //Mostrar el resultado
			System.out.print(numeros[i] + " ");
		}
	}
}
