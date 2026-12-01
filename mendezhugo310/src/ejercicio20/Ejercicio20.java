/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 23/11/2026
 * Objetivo: Array tamaño 1000 con valores randoms entre 0 y 99, pedir valor N, mostrar si está en el array y cuántas veces
 */

package ejercicio20;

import java.util.Scanner;

public class Ejercicio20 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numeros[] = new int[1000]; //Crear array
		
		for (int i=0; i<numeros.length; i++) { //Rellenar vector
			numeros[i] = (int) (Math.random()*100);
		}
		
		boolean encontrado = false; //Interruptor
		int cantidad = 0; //Contador
		
		System.out.print("Dime un número entre el 0 y el 99: "); //Pedir número N para buscar en el array
		int n = teclado.nextInt();
		
		if (n>=0 && n<=99) { //Valores válidos
			
			for (int i=0; i<numeros.length; i++) { //Recorrer el vector
				
				if (numeros[i] == n) { //Si se encuentra N
					
					encontrado = true; //Indicar
					cantidad++; //Contar +1
					
				} else {
					
				}
			}
			//Mensaje final
			if (encontrado) { //Si se encuentra N, indicar y mostrar cuántas veces está
				
				System.out.println("¡Número encontrado!");
				System.out.println("El número " + n + " se ha encontrado " + cantidad + " veces");
				
			} else { //Si no está, indicar
				System.out.println("No se ha encontrado el número " + n);
			}
			
		} else { //Mensaje de error
			System.out.println("Ese número no vale. Vuelve a iniciar el programa");
		}
		
		teclado.close();
	}
}
