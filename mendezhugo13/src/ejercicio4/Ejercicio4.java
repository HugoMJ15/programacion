/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 07/10/2026
 * Objetivo: Pedir un valor decimal al usuario y aplicarle funciones Math
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		double num; //Declarar variable y pedir valor
		System.out.print("Dime un número decimal: ");
		num = teclado.nextDouble();
		
		double arriba = Math.ceil(num); //Aplicar funciones Math
		double abajo = Math.floor(num);
		double redondeo = Math.round(num);
		
		System.out.println("Redondeo hacia arriba Ceil: " + arriba); //Mostrar resultados
		System.out.println("Redondeo hacia abajo Floor: " + abajo);
		System.out.println("Redondeo normal Round: " + redondeo);
		
		teclado.close();

	}

}
