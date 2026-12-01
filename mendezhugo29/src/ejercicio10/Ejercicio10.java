/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 28/10/2026
 * Objetivo: Escribir una secuencia de notas entre 0 y 10 hasta escribir -1 y mostrar si hubo o no una nota de 10
 */

package ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int nota; //Declarar la variable "nota"
		boolean diez = false; //Declarar e inicializar el interruptor "diez" en desactivado
		
		do { //Ejecutar
			System.out.print("Escribe una nota (-1 para terminar): "); //Pedir la nota y guardarla
			nota = teclado.nextInt();
			
			if (nota < -1 || nota > 10) { //Si la nota está fuera del rango, error
				System.out.println("Nota inválida");
				
			} else if (nota == 10) { //Si se escribe una nota de 10, activar el interruptor
				diez = true;
			}
			
		} while (nota != -1); //Mientras no se escriba el -1
		
		if (diez) { //Si el interruptor está activado
			System.out.println("\nHay alguna nota de 10");
			
		} else { //Si no
			System.out.println("\nNo hay ninguna nota de 10");
		}
		
		teclado.close();

	}

}
