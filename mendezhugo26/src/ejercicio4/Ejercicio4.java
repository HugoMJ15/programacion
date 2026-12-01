/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 14/10/2026
 * Objetivo: Calcular vale de descuento de 50 euros a partir de 300 euros
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Pedir datos
		String nombre;
		System.out.print("Nombre: ");
		nombre = teclado.nextLine();
		
		String apellidos;
		System.out.print("Apellidos: ");
		apellidos = teclado.nextLine();
		
		double importeGastado1;
		System.out.print("Importe gastado 1: ");
		importeGastado1 = teclado.nextDouble();
		
		double importeGastado2;
		System.out.print("Importe gastado 2: ");
		importeGastado2 = teclado.nextDouble();
		
		double importeGastado3;
		System.out.print("Importe gastado 3: ");
		importeGastado3 = teclado.nextDouble();
		
		double importeGastado4;
		System.out.print("Importe gastado 4: ");
		importeGastado4 = teclado.nextDouble();
		//Crear importe total y medio
		double importeTotal;
		double importeMedio;
		//Calcular importe total y medio
		importeTotal = importeGastado1 + importeGastado2 + importeGastado3 + importeGastado4;
		importeMedio = importeTotal / 4;
		//Condición
		if (importeTotal < 300) { //Si es menor a 300 euros
			
			System.out.println("\nNombre: " + nombre
					+ "\nApellidos: " + apellidos
					+ "\nImporte gastado 1: " + importeGastado1
					+ "\nImporte gastado 2: " + importeGastado2
					+ "\nImporte gastado 3: " + importeGastado3
					+ "\nImporte gastado 4: " + importeGastado4
					+ "\n\nImporte medio: " + importeMedio
					+ "\n\nLo sentimos, pero sus compras no han alcanzado los 300 euros este mes, no dispone de descuento.");
			
		} else { //Si no
			
			System.out.println("\nNombre: " + nombre
					+ "\nApellidos: " + apellidos
					+ "\nImporte gastado 1: " + importeGastado1
					+ "\nImporte gastado 2: " + importeGastado2
					+ "\nImporte gastado 3: " + importeGastado3
					+ "\nImporte gastado 4: " + importeGastado4
					+ "\n\nImporte medio: " + importeMedio
					+ "\n\nFelicidades, sus compras han alcanzado los 300 euros este mes, dispone de descuento.");
			
		}
		
		teclado.close();

	}

}
