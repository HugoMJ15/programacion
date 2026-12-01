/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 15/10/2026
 * Objetivo: Indicar calificación de nota con switch case
 */

package ejercicio3;

import java.util.Scanner;

public class Ejercicio3 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Pedir nota
		int nota;
		System.out.print("Indica tu nota del 0 al 10: ");
		nota = teclado.nextInt();
		
		switch (nota) { //Abrir switch y definir los case
		
			case 0:
			case 1:
			case 2:
			case 3:
			case 4:
				
				System.out.println("Insuficiente"); //Indicar calificación y hacer break para continuar el proceso
				break;
				
			case 5:
				
				System.out.println("Aprobado");
				break;
				
			case 6:
				
				System.out.println("Bien");
				break;
				
			case 7:
			case 8:
				
				System.out.println("Notable");
				break;
				
			case 9:
				
				System.out.println("Sobresaliente");
				break;
				
			case 10:
				
				System.out.println("Matrícula de honor");
				break;
				
			default: //Terminar switch
				
				System.out.println("La nota introducida es incorrecta"); //Indicar nota incorrecta
		}
		
		teclado.close();

	}

}
