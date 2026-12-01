/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 14/10/2026
 * Objetivo: Pedir datos y calcular nota con palabra, pero tiene que ser una nota válida
 */

package ejercicio6;

import java.util.Scanner;

public class Ejercicio6 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Pedir datos
		String nombre;
		System.out.print("Nombre: ");
		nombre = teclado.nextLine();
		
		String apellidos;
		System.out.print("Apellidos: ");
		apellidos = teclado.nextLine();
		
		String cicloFormativo;
		System.out.print("Ciclo Formativo: ");
		cicloFormativo = teclado.nextLine();
		
		int nota;
		System.out.print("Nota académica: ");
		nota = teclado.nextInt();
		//Crear la nota en formato palabra
		String calificacion;
		
		if (nota < 0 || nota > 10) { //Condición principal, si la nota no es válida, mostrar este mensaje
			
			System.out.println("\nLa nota académica indicada es incorrecta");
			
		} else { //Condición de rangos de las notas
			
			if (nota < 5) {
				calificacion = "Insuficiente";
			} else if (nota < 6) {
				calificacion = "Aprobado";
			} else if (nota < 7) {
				calificacion = "Bien";
			} else if (nota < 9) {
				calificacion = "Notable";
			} else if (nota < 10) {
				calificacion = "Sobresaliente";
			} else {
				calificacion = "Matrícula de honor";
			}
			
			//Mostrar mensaje dentro del else principal (si la nota es válida)
			System.out.println("\nNombre: " + nombre);
			System.out.println("Apellidos: " + apellidos);
			System.out.println("Ciclo Formativo: " + cicloFormativo);
			System.out.println("Nota académica: " + nota + " (" + calificacion + ")");
			
		}
		
		teclado.close();

	}

}
