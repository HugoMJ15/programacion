/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 25/11/2026
 * Objetivo: Array para almacenar notas de 4 alumnos y 5 asignaturas, y hacer cálculos
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int[][] notas = new int[4][5]; //Crear matriz
		
		String[] nombreAlumnos = {"Alumno 1","Alumno 2","Alumno 3","Alumno 4"}; //Nombres de los alumnos
		String[] nombreAsignaturas = {"Mates","Lengua","Inglés","Química","Biología"}; //Nombres de las asignaturas
		//Declarar variables
		int nota, notaMaxima, notaMinima, sumaNotas;
		double mediaNotas;
		//Asignar notas
		for (int i=0; i<notas.length; i++) { //Alumnos
			for (int j=0; j<notas[i].length; j++) { //Notas
				
				System.out.print("Dime una nota: "); //Pedir nota
				nota = teclado.nextInt();
				//Control de valores
				if (nota >= 0 && nota <= 10) { //Si está entre 0 y 10
					notas[i][j] = nota; //Meter nota en la posición del array
					
				} else { //Si no
					System.out.println("Nota inválida"); //Indicar e ignorar
					j--;
				}
			}
		}
		System.out.println();
		//Mostrar las asignaturas
		System.out.print("\t\t");
		
		for (int i=0; i<nombreAsignaturas.length; i++) { //Asignaturas
			System.out.print(nombreAsignaturas[i] + "\t");
		}
		System.out.println();
		//Mostrar las notas
		for (int i=0; i<notas.length; i++) { //Alumnos
			System.out.print(nombreAlumnos[i] + ": ");
			
			for (int j=0; j<notas[i].length; j++) { //Notas
				System.out.print("\t" + notas[i][j]);
			}
			System.out.println();
		}
		//Hacer cálculos
		for (int i=0; i<notas.length; i++) { //Alumnos
			//Inicializar notas máxima y mínima a la primera introducida
			notaMaxima = notas[i][0];
			notaMinima = notas[i][0];
			sumaNotas = 0; //Inicializar acumulador a 0
			
			for (int j=0; j<notas[i].length; j++) { //Notas
				
				if (notas[i][j] > notaMaxima) { //Si la nota es mayor a la máxima
					notaMaxima = notas[i][j]; //Actualizar la nota máxima
				}
				
				if (notas[i][j] < notaMinima) { //Si la nota es menor a la mínima
					notaMinima = notas[i][j]; //Actualizar la nota mínima
				}
				sumaNotas = sumaNotas + notas[i][j]; //Sumar las notas de cada alumno
			}
			mediaNotas = (double) sumaNotas / notas[i].length; //Hacer la media de cada alumno
			//Mostrar cálculos
			System.out.println("\n" + nombreAlumnos[i]);
			System.out.println("Nota máxima: " + notaMaxima);
			System.out.println("Nota mínima: " + notaMinima);
			System.out.println("Nota media: " + mediaNotas);
		}
		teclado.close();
	}
}
