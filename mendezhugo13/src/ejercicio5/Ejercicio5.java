/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 08/10/2026
 * Objetivo: Pedir dos números al usuario y aplicarle funciones Math
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		double num1; //Pedir números
		System.out.print("Dime un número: ");
		num1 = teclado.nextDouble();
		
		double num2;
		System.out.print("Dime otro número: ");
		num2 = teclado.nextDouble();
		
		double numMenor = Math.min(num1, num2); //Aplicar funciones Math
		double numPotencia = Math.pow(num1, num2);
		double numRaiz = Math.sqrt(num1);
		double numRandom = Math.random()*num2;
		
		System.out.println("El número menor es: " + numMenor); //Mostrar resultado
		System.out.println("El primer número elevado al segundo es: " + numPotencia);
		System.out.println("La raíz cuadrada del primer número es: " + numRaiz);
		System.out.println("Valor random del segundo número: " + numRandom);
		
		teclado.close();

	}

}
