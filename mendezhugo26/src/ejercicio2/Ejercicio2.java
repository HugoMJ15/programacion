/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 13/10/2026
 * Objetivo: Cumplir dos condiciones
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Pedir los datos
		String nombre;
		System.out.print("Nombre: ");
		nombre = teclado.nextLine();
		
		int edad;
		System.out.print("Edad: ");
		edad = teclado.nextInt();
		
		double nota;
		System.out.print("Nota académica: ");
		nota = teclado.nextInt();
		//Ejecutar condición para el mensaje
		if (edad >= 18 && nota >= 7) {
			System.out.println(nombre + ", usted ha sido admitido en el curso, cumple las condiciones requeridas");
		} else {
			System.out.println(nombre + ", lo sentimos, no ha sido admitido en el curso ya que no cumple los requisitos mínimos");
		}
		
		teclado.close();

	}

}
