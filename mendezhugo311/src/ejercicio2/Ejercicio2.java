/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 24/11/2026
 * Objetivo: Array tamaño 10x10 con las tablas de multiplicar y mostrarlo
 */

package ejercicio2;

public class Ejercicio2 {

	public static void main(String[] args) {
		
		int[][] tablasMult = new int[10][10]; //Crear matriz
		
		int multiplicando = 0; //Primer acumulador (filas, número a multiplicar)
		
		for (int i=0; i<tablasMult.length; i++) { //Rellenar la matriz
			
			int multiplicador = 1; //Segundo acumulador (columnas, multiplicador)
			
			multiplicando++; //Aumentar el número a multiplicar
			
			for (int j=0; j<tablasMult[i].length; j++) {
				
				tablasMult[i][j] = multiplicando * multiplicador;
				multiplicador++; //Aumentar el multiplicador
			}
		}
		
		multiplicando = 0; //Resetear el número a multiplicar (tablas)
		
		for (int i=0; i<tablasMult.length; i++) { //Mostrar el resultado
			
			multiplicando++; //Aumentar el número a multiplicar
			
			System.out.print("Tabla del " + multiplicando + ":\t"); //Tablas de multiplicar
			
			for (int j=0; j<tablasMult[i].length; j++) { //Contenido de las tablas
				System.out.print(tablasMult[i][j] + "\t");
			}
			System.out.println();
		}
	}
}
