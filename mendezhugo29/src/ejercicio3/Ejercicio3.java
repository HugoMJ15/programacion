/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 26/10/2026
 * Objetivo: Mostrar los números pares entre el 1 y el 200 parte 2
 */

package ejercicio3;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		int numero = 1; //Declarar e inicializar la variable número a 1
		
		while (numero <= 200) { //Repetir bucle hasta llegar a 200
			if (numero % 2 == 0) { //Solo mostrar los números pares
				System.out.println(numero);
			}
			
			numero++;
			
		}

	}

}
