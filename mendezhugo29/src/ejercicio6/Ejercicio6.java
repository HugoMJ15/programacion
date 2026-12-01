/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 27/10/2026
 * Objetivo: Leer 100 números y mostrar un mensaje de si ha leído algún número negativo o no
 */

package ejercicio6;

public class Ejercicio6 {

	public static void main(String[] args) {
		
		boolean negativo = false; //Declarar interruptor "negativo", que está desactivado
		
		for (int i=1; i<=100; i++) { //Empieza en 1, se repite 100 veces y se suma 1 por repetición
			
			int numero = (int)(Math.random()*100-2); //Calcular números random enteros entre -1 y 97
			System.out.println(numero); //Mostrar los números calculados
			
			if (numero < 0) { //Si un número es negativo, el interruptor se activa
				
				negativo = true;
				
			}
			
		}
		
		if (negativo) { //Si hay algún número negativo
			
			System.out.println("Se ha leído algún número negativo");
			
		} else { //Si no
			
			System.out.println("No se ha leído ninún número negativo");
			
		}

	}

}
