/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 26/11/2026
 * Objetivo: Array para almacenar notas de hombres y mujeres y calcular brecha salarial
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Variables
		int genero;
		double sueldo;
		//Acumuladores
		int hombres = 0, mujeres = 0;
		double sumaHombres = 0, sumaMujeres = 0;
		//Variables de medias
		double mediaHombres, mediaMujeres;
		
		System.out.print("Dime un número (N) de personas: "); //Tamaño del array
		int n = teclado.nextInt();
		
		double[][] personas = new double[n][2]; //Crear matriz
		
		//Escribir los datos
		for (int i=0; i<personas.length; i++) { //Personas (filas)
			
			System.out.print("\nPersona " + (i+1));
			
			System.out.print(": Género (0 = hombre, 1 = mujer): "); //Pedir género
			genero = teclado.nextInt();
			
			while (genero != 0 && genero != 1) { //Filtro de valores inválidos
				
				System.out.println("Género inválido"); //Indicar
				System.out.print("Escribe 0 o 1: ");
				genero = teclado.nextInt(); //Pedir y guardar género otra vez
			}
			personas[i][0] = genero; //Guardar género en la posición (columna) 0 array
			
			System.out.print("Dime el sueldo: "); //Pedir sueldo
			sueldo = teclado.nextDouble();
			
			personas[i][1] = sueldo; //Guardar sueldo en la posición (columna) 1 array
		}
		
		//Calcular los sueldos medios
		for (int i=0; i<personas.length; i++) { //Recorrer las personas (filas)
			
			if (personas[i][0] == 0) { //Si la posición (columna) 0 es 0 (hombre)
				
				sumaHombres = personas[i][1] + sumaHombres; //Sumar sueldo al acumulador de hombres
				hombres++; //Aumentar el contador de hombres
				
			} else { //Si no, si la posición (columna) 0 es 1 (mujer)
				
				sumaMujeres = personas[i][1] + sumaMujeres; //Sumar sueldo al acumulador de mujeres
				mujeres++; //Aumentar el contador de mujeres
			}
		}
		
		//Mostrar resultados
		if (hombres > 0) { //Si se ha registrado algún hombre
			
			mediaHombres = sumaHombres / hombres; //Hacer media
			System.out.println("\nSueldo medio de los hombres: " + mediaHombres); //Mostrar
			
		} else { //Si no hay hombres
			System.out.println("\nNo hay hombres registrados"); //Indicar
		}
		
		if (mujeres > 0) { //Si se ha registrado alguna mujer
			
			mediaMujeres = sumaMujeres / mujeres; //Hacer media
			System.out.println("Sueldo medio de las mujeres: " + mediaMujeres); //Mostrar
			
		} else { //Si no hay mujeres
			System.out.println("No hay mujeres registradas"); //Indicar
		}
		teclado.close();
	}
}
