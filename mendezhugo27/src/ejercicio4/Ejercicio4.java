/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 15/10/2026
 * Objetivo: Calcular notas medias de 4 asignaturas
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Pedir datos
		double nota1;
		System.out.print("Nota 1: ");
		nota1 = teclado.nextDouble();
		
		double nota2;
		System.out.print("Nota 2: ");
		nota2 = teclado.nextDouble();
		
		double nota3;
		System.out.print("Nota 3: ");
		nota3 = teclado.nextDouble();
		
		double nota4;
		System.out.print("Nota 4: ");
		nota4 = teclado.nextDouble();
		//Inicializar variables
		double notaMedia;
		double notaMediaArriba;
		double notaMediaAbajo;
		double sumaNotas;
		//Calcular variables
		sumaNotas = nota1 + nota2 + nota3 + nota4;
		notaMedia = sumaNotas / 4;
		notaMediaArriba = Math.ceil(notaMedia);
		notaMediaAbajo = Math.floor(notaMedia);
		//Mostrar medias
		System.out.println("\nNota media: " + notaMedia);
		System.out.println("Nota media redondeada hacia arriba: " + notaMediaArriba);
		System.out.println("Nota media redondeada hacia abajo: " + notaMediaAbajo);
		
		if (notaMedia >= 8) { //Si se cumple la condición (media mayor a 8), mostrar mensaje
			
			System.out.println("Puedes acceder a estudios superiores");
			
		} else { //Si no se cumple (media menor a 8), mostrar el otro mensaje
			
			System.out.println("La nota media obtenida no es suficiente para acceder a los estudios deseados");
			
		}
		
		teclado.close();

	}

}
