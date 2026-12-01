/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 14/10/2026
 * Objetivo: Pedir datos y calcular nota con palabra
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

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
		//Condición de rangos de las notas
		if (nota < 5) {
			calificacion = "Insuficiente";
		} else if (nota < 6) {
			calificacion = "Aprobado";
		} else if (nota < 7) {
			calificacion = "Bien";
		} else if (nota < 9) {
			calificacion = "Notable";
		} else {
			calificacion = "Sobresaliente";
		}
		//Mostrar mensaje
		System.out.println("\nNombre: " + nombre);
		System.out.println("Apellidos: " + apellidos);
		System.out.println("Ciclo Formativo: " + cicloFormativo);
		System.out.println("Nota académica: " + nota + " (" + calificacion + ")");
		
		teclado.close();

	}

}
