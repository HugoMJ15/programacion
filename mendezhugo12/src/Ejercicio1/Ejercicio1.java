/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 28/09/2026
 * Objetivo: Pedir datos de usuario para mostrarlos en pantalla
 */

package Ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner datos = new Scanner(System.in); //Pedir datos
		
		String nombre;
		System.out.print("Nombre: ");
		nombre = datos.nextLine();
		
		String apellidos;
		System.out.print("Apellidos: ");
		apellidos = datos.nextLine();
		
		byte edad;
		System.out.print("Edad: ");
		edad = datos.nextByte();
		
		datos.nextLine();
		
		String direccion;
		System.out.print("Dirección: ");
		direccion = datos.nextLine();
		
		float altura;
		System.out.print("Altura: ");
		altura = datos.nextFloat();
		
		double peso;
		System.out.print("Peso: ");
		peso = datos.nextDouble();
		
		datos.close();
		
	}

}
