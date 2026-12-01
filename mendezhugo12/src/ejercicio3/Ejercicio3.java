/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 30/09/2026
 * Objetivo: Crear variables y mostrarlas con un mensaje
 */

package ejercicio3;

public class Ejercicio3 {

	public static void main(String[] args) {
		
		int num1; //Crear e inicializar las variables int
		num1 = 1;
		
		int num2;
		num2 = 1;
		
		char char1; //Crear e inicializar las variables char
		char1 = 'a';
		
		char char2;
		char2 = 'b';
		
		String cargo; //Crear e inicializar las variables String
		cargo = "coach";
		
		String nombre;
		nombre = "Hugo";
		
		System.out.println("Primer número: " + num1); //Mostrar el valor de las variables num1 y num2 acompañado de un texto
		System.out.println("Segundo número: " + num2);
		
		System.out.println("Bienvenido, " + cargo + " " + nombre); //Mostrar un mensaje usando las variables nombre y cargo

	}

}
