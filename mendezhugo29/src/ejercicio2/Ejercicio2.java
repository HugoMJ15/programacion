/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 26/10/2026
 * Objetivo: Mostrar los números pares entre el 1 y el 200
 */

package ejercicio2;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		int numero = 2; //Declarar e inicializar la variable número a 2
		
		while (numero <= 200) { //Sumar y mostrar los números hasta llegar a 200
			System.out.println(numero);
			numero = numero + 2;
		}

	}

}
