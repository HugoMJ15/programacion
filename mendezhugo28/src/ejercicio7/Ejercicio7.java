/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 20/10/2026
 * Objetivo: Hacer un juego para adivinar un número entero entre el 0 y el 50
 */

package ejercicio7;

import java.util.Scanner;

public class Ejercicio7 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		double N = Math.random()*50; //Calcular un número random entre el 0 y el 50
		
		System.out.print("Dime un número entre el 0 y el 50: "); //Pedir un número
		int numero = teclado.nextInt();
		
		do { //Hacer bucle mientras el número sea distinto a N
			
			if (numero >= 0 && numero <= 50) { //Hacer bucle dentro del rango permitido
				
				if (numero > (int)N) { //Si el número es mayor que N, indicarlo
					
					System.out.println("Mayor");
					
				} else if (numero < (int)N) { //Si es menor, indicarlo
					
					System.out.println("Menor");
					
				}
				
			} else { //Si el número está fuera del rango, indicarlo
				
				System.out.println("El número escrito es inválido");
				
			}
			
			System.out.print("\nDime otro número: "); //Pedir otro número
			numero = teclado.nextInt();
				
		} while (numero != (int)N);
			
		System.out.println("\n¡Felicidades, has adivinado el número!"); //Indicar que ha adivinado el número
			
		teclado.close();
		
	}

}
