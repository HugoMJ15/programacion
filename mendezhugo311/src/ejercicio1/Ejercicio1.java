/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 24/11/2026
 * Objetivo: Array tamaño 5x5 con los números del 1 al 25 y mostrarlo
 */

package ejercicio1;

public class Ejercicio1 {

	public static void main(String[] args) {
		
		int[][] matriz = new int[5][5]; //Crear matriz
		
		int numero = 1; //Contador
		//Recorrer y rellenar matriz
		for (int i=0; i<matriz.length; i++) { //Recorrer filas
			
			for (int j=0; j<matriz[i].length; j++) { //Recorrer columnas
				//Asignar valores
				matriz[i][j] = numero;
				numero++;
			}
		}
		//Mostrar resultado
		for (int i=0; i<matriz.length; i++) { //Filas
			
			for (int j=0; j<matriz[i].length; j++) { //Columnas
				System.out.print(matriz[i][j] + "\t");
			}
			System.out.println();
		}
	}
}
