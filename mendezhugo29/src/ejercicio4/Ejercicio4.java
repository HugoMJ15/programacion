/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 26/10/2026
 * Objetivo: Mostrar los números entre el 1 y el número N introducido por el usuario
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numero = 1; //Declarar e inicializar la variable número a 1
		
		System.out.print("Escribe un número entero mayor que 1: "); //Pedir el número N
		int N = teclado.nextInt();
		
		if (N > 1) { //Ejecutar bucle si N es mayor que 1
			
			while (numero <= N) { //Ejecutar bucle hasta llegar al número N
				System.out.println(numero);
				numero++;
			}
			
		} else { //Si no, mostrar mensaje de error
			
			System.out.println("Número incorrecto");
		}
		
		teclado.close();

	}

}
