/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 08/10/2026
 * Objetivo: Pedir dos números al usuario y comprobar si el primer número es
 * mayor, menor o igual que el segundo
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("Dime un número: "); //Pedir números
		int num1 = teclado.nextInt();
		
		System.out.print("Dime otro número: ");
		int num2 = teclado.nextInt();
		
		if (num1 > num2 || num1 < num2) { //Condición
			if (num1 > num2) { //Si el número es válido, segunda condición
				System.out.println("El primer número es mayor que el segundo");
			} else { //Si no
				System.out.println("El segundo número es mayor que el primero");
			}
		} else { //Si no es válido
			System.out.println("Los dos números son iguales");
		}
		
		teclado.close();

	}

}
