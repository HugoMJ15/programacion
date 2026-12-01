/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 06/10/2026
 * Objetivo: Conversión euros/pesetas
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		double euros; //Crear euros y pesetas
		double pesetas;
		
		System.out.print("Número de euros: "); //Pedir euros
		euros = teclado.nextDouble();
		
		pesetas = euros * 166.386; //Conversión
		
		System.out.println(euros + " euros son " + pesetas + " pesetas."); //Mostrar resultado
		
		System.out.print("Número de pesetas: "); //Pedir pesetas
		pesetas = teclado.nextDouble();
		
		euros = pesetas / 166.386; //Conversión
		
		System.out.println(pesetas + " pesetas son " + euros + " euros."); //Mostrar resultado
		
		teclado.close();

	}

}
