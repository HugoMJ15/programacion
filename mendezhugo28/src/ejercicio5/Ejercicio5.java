/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 20/10/2026
 * Objetivo: Pedir 10 números, mostrar la media de los positivos, de los negativos y la cantidad de ceros
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in); //"i++" = "i = i+1"
		//Declarar e inicializar las variables a 0
		double sumaPositivos = 0;
		double sumaNegativos = 0;
		int cantidadPositivos = 0;
		int cantidadNegativos = 0;
		int ceros = 0;
		
		int numero;
		
		for (int i = 1; i <= 10; i++) { //El bucle se va a ejecutar 10 veces
			System.out.print("Escribe el número " + i + ": "); //Pedir número
			numero = teclado.nextInt();
			//Si el número es positivo, se suma para la media de los positivos y la cantidad de positivos aumenta 1
			if (numero > 0) {
				sumaPositivos = sumaPositivos + numero;
				cantidadPositivos++;
			//Si es negativo, lo mismo pero con los negativos	
			} else if (numero < 0) {
				sumaNegativos = sumaNegativos + numero;
				cantidadNegativos++;
			//Si es 0, la cantidad de ceros aumenta 1	
			} else {
				ceros++;
				
			}
			
		}
		//Evitar dividir entre 0
		if (cantidadPositivos > 0 && cantidadNegativos > 0) { //Se hace la media de los positivos y de los negativos
			double mediaPositivos = sumaPositivos / cantidadPositivos;
			double mediaNegativos = sumaNegativos / cantidadNegativos;
			
			System.out.println("\nMedia de los números positivos: " + mediaPositivos);
			System.out.println("Media de los números negativos: " + mediaNegativos);
			
		} else if (cantidadPositivos > 0 && cantidadNegativos < 1) { //Solo se hace la media de los positivos
			double mediaPositivos = sumaPositivos / cantidadPositivos;
			
			System.out.println("\nMedia de los números positivos: " + mediaPositivos);
			System.out.println("No se han escrito números negativos");
			
		} else if (cantidadPositivos < 1 && cantidadNegativos > 0) { //Solo se hace la media de los negativos
			double mediaNegativos = sumaNegativos / cantidadNegativos;
			
			System.out.println("\nNo se han escrito números positivos");
			System.out.println("Media de los números negativos: " + mediaNegativos);
			
		} else { //No se hace ninguna media
			System.out.println("\nNo se han escrito números positivos ni negativos");
			
		}
		
		System.out.println("Cantidad de ceros: " + ceros); //Mostrar la cantidad de ceros
		
		teclado.close();

	}

}
