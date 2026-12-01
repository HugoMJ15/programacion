/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 30/09/2026
 * Objetivo: Pedir datos de un equipo de fútbol y mostrarlos en pantalla
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner equipo = new Scanner(System.in); //Pedir datos
		
		String nombreEquipo;
		System.out.print("Nombre del Equipo: ");
		nombreEquipo = equipo.nextLine();
		
		short anio;
		System.out.print("Fundado en: ");
		anio = equipo.nextShort();
		
		equipo.nextLine();
		
		String estadio;
		System.out.print("Estadio: ");
		estadio = equipo.nextLine();
		
		String capitan;
		System.out.print("Capitán: ");
		capitan = equipo.nextLine();
		
		//Mostrar datos
		
		System.out.println("\n****Nombre del Equipo: " + nombreEquipo + "****\n"
				+ "****Fundado en: " + anio + "****\n"
				+ "****Estadio: " + estadio + "****\n"
				+ "****Capitán: " + capitan + "****");
		
		equipo.close();

	}

}
