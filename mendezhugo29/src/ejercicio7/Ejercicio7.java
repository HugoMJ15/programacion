/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 27/10/2026
 * Objetivo: Leer 100 números y mostrar cuántos son positivos y cuántos son negativos
 */

package ejercicio7;

public class Ejercicio7 {

	public static void main(String[] args) {
		
		int positivos = 0; //Declarar los acumuladores e inicializarlos a 0
		int negativos = 0;
		int ceros = 0;
		
		for (int i=1; i<=100; i++) { //Empieza en 1, se repite 100 veces y se suma 1 por repetición
			
			int numero = (int)(Math.random()*100-50); //Calcular números random enteros entre -49 y 49
			System.out.println(numero); //Mostrar los números calculados
			
			if (numero > 0) { //Si un número es negativo, sumar 1 al acumulador "negativos"
				
				negativos++;
				
			} else if (numero == 0) { //Si un número es 0, sumar 1 al acumulador "ceros"
				
				ceros++;
				
			} else { //Si un número es positivo, sumar 1 al acumulador "positivos"
				
				positivos++;
				
			}
			
		}
		//Mostrar los resultados
		System.out.println("Cantidad de números positivos: " + positivos);
		System.out.println("Cantidad de números negativos: " + negativos);
		System.out.println("Cantidad de ceros: " + ceros);
			
	}

}
