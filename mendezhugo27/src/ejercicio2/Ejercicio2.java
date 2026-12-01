/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 15/10/2026
 * Objetivo: Entrevista de Recursos Humanos al usuario mejorado
 */

package ejercicio2;

import java.util.Scanner;

public class Ejercicio2 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Pedir datos
		String nombre;
		System.out.print("Nombre: ");
		nombre = teclado.nextLine();
		
		String apellidos;
		System.out.print("Apellidos: ");
		apellidos = teclado.nextLine();
		
		int edad;
		System.out.print("Edad: ");
		edad = teclado.nextInt();
		
		int salario;
		System.out.print("Salario deseado: ");
		salario = teclado.nextInt();
		
		if (salario > 30000 || edad >= 45) { //Condición principal (salario y edad)
			
			System.out.println("\nLo sentimos pero no cumple nuestro perfil");
			
		} else { //Si no se cumple, seguir entrevista
			
			int experiencia;
			System.out.print("Años de experiencia: ");
			experiencia = teclado.nextInt();
			
			int proyectos;
			System.out.print("Proyectos trabajados anteriormente: ");
			proyectos = teclado.nextInt();
			
			if (experiencia >= 2 && proyectos >= 3) { //Segunda condición (experiencia y proyectos)
				
				System.out.println("\nEnhorabuena. Ha sido contratado");
				
				if (experiencia >= 5 && proyectos >= 5) { //Tercera condición (5 años)
					
					System.out.println("Salario anual: 30.000 euros");
					
				} else { //Si no
					
					System.out.println("Salario anual: 25.000 euros");
					
				}
				
			} else { //Si no se cumple
				
				System.out.println("\nLo sentimos pero no cumple nuestro perfil");
				
			}
			
		}
		
		teclado.close();

	}

}
