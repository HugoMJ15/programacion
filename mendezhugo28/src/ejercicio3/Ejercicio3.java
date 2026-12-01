/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 19/10/2026
 * Objetivo: Mostrar los números del 100 al 1 con do while
 */

package ejercicio3;

public class Ejercicio3 {

	public static void main(String[] args) {
		//Declarar e inicializar la variable numero a 100
		int numero = 100;
		//Mostrar el número que disminuye en 1 hasta llegar a 1
		do {
			System.out.println(numero);
			numero--;
		} while (numero >= 1);

	}

}
