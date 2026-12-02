/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 24/11/2026
 * Objetivo: Array tamaño NxM (introducido por teclado) con valores por teclado y mostrar cuántos son mayores, menores o iguales que 0
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Acumuladores
		int mayores = 0;
		int menores = 0;
		int iguales = 0;
		
		System.out.print("Dime un número (N): "); //Filas de la matriz
		int n = teclado.nextInt();
		
		System.out.print("Dime otro número (M): "); //Columnas de la matriz
		int m = teclado.nextInt();
		
		int[][] matriz = new int[n][m]; //Crear matriz
		//Rellenar matriz
		for (int i=0; i<matriz.length; i++) {
			for (int j=0; j<matriz[i].length; j++) {
				
				System.out.print("Dime un número: "); //Pedir valores
				matriz[i][j] = teclado.nextInt();
			}
		}
		//Comparar con 0
		for (int i=0; i<matriz.length; i++) {
			
			for (int j=0; j<matriz[i].length; j++) {

				if (matriz[i][j] > 0) { //Si es mayor que 0, aumentar "mayores"
					mayores++;
					
				} else if (matriz[i][j] < 0) { //Si es menor que 0, aumentar "menores"
					menores++;
					
				} else { //Si no (osea, si es igual a 0), aumentar "iguales"
					iguales++;
				}
			}
		}
		//Resultado
		System.out.println("Cantidad de números introducidos mayores que 0: " + mayores);
		System.out.println("Cantidad de números introducidos menores que 0: " + menores);
		System.out.println("Cantidad de números introducidos iguales a 0: " + iguales);
		
		teclado.close();
	}
}
