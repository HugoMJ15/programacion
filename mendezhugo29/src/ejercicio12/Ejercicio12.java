/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 28/10/2026
 * Objetivo: Pedir, calcular y mostrar A elevado a B, sin usar ^
 */

package ejercicio12;

import java.util.Scanner;

public class Ejercicio12 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int potencia = 1; //Declarar e inicializar el acumulador a 1
		//Pedir los números
		System.out.print("Dime el primer número: ");
		int A = teclado.nextInt();
		
		System.out.print("Dime el segundo número: ");
		int B = teclado.nextInt();
		
		for (int i=1; i<=B; i++) { //El contador empieza en 1, se ejecuta B veces, se suma 1 cada repetición
			potencia = A*potencia; //Multiplicar
		}
		//Mostrar resultado
		System.out.println(A + " elevado a " + B + " es: " + potencia);
		
		teclado.close();

	}

}
