/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 19/10/2026
 * Objetivo: Mostrar los números del 1 al 100 con do while
 */

package ejercicio2;

public class Ejercicio2 {

	public static void main(String[] args) {
		//Declarar e inicializar la variable numero a 1
		int numero = 1;
		//Mostrar el número que aumenta en 1 hasta llegar a 100
		do {
			System.out.println(numero);
			numero++;
		} while (numero <= 100);

	}

}
