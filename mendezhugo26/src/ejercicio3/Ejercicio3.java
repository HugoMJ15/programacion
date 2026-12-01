/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 14/10/2026
 * Objetivo: Cumplir una condición para mostrar un mensaje
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Pedir datos
		int edad;
		System.out.print("Edad: ");
		edad = teclado.nextInt();
		
		String nombre;
		String apellidos;
		//Condición
		if (edad < 18) { //Si es menor
			
			System.out.println("No tiene la edad requerida para realizar estos estudios");
			
		} else { //Si no
			
			teclado.nextLine();
			
			System.out.print("Nombre: ");
			nombre = teclado.nextLine();
			
			System.out.print("Apellidos: ");
			apellidos = teclado.nextLine();
			
			System.out.println("\nNombre: " + nombre
					+ "\nApellidos: " + apellidos
					+ "\nEdad: " + edad
					+ "\n\nUsted ha sido admitido");
		}
		
		teclado.close();

	}

}
