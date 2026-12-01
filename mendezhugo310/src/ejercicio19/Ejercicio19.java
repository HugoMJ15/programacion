/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 19/11/2026
 * Objetivo: Ranking TOP 8 puntuaciones torneo de ajedrez con métodos de Arrays
 */

package ejercicio19;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio19 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int ranking[] = new int[8]; //Crear array
		
		int puntuacion;
		
		int top = 1; //Nº del TOP
		
		for (int i=0; i<ranking.length; i++) { //Pedir las puntuaciones
			
			System.out.print("Di la puntuación: ");
			puntuacion = teclado.nextInt(); //Guardarlas en "puntuacion"
			//Control de valores
			if (puntuacion >= 1000 && puntuacion <= 2800) { //Si está en el rango, cuenta
				ranking[i] = puntuacion;
				
			} else { //Si no, se ignora
				System.out.println("Número inválido");
				i--;
			}
		}
		
		System.out.println("--------------------------------------");
		System.out.println("Ranking:");
		
		Arrays.sort(ranking); //Ordenar array
		
		for (int i=ranking.length-1; i>=0; i--) { //Mostrar el array invertido
			
			System.out.println("TOP " + top + ": " + ranking[i]);
			top++; //Actualizar el número del TOP
		}
		
		teclado.close();
	}
}
