/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 20/10/2026
 * Objetivo: Introducir números positivos, mostrarlos y mostrar la media
 */

package ejercicio4;

import java.util.Scanner;

public class Ejercicio4 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Declarar las variables donde se almacenarán la cantidad de números positivos y la suma de los mismos, e inicializarlas a 0
		int cantidad = 0;
		int suma = 0;
		//Pedir un número
		int numero;
		System.out.print("Introduce un número positivo (0 para terminar): ");
		numero = teclado.nextInt();
		//Bucle
		while (numero !=0) { //Mientras el número no sea 0, iniciar el if
			if (numero > 0) { //Si el número es mayor que 0, sumarlo y aumentar la cantidad en 1
				suma = suma + numero;
				cantidad = cantidad + 1;
			}
			//Pedir otro número
			System.out.print("Introduce otro número (0 para terminar): ");
			numero = teclado.nextInt();
			
		}
		//Mostrar la cantidad de número positivos una vez introducido el 0
		System.out.println("Cantidad de números positivos: " + cantidad);
		//Condición
		if (cantidad > 0) { //Si ha introducido uno o varios números positivos
			double media = (double) suma / cantidad; //Calcular la media y mostrarla
			System.out.println("La media es: " + media);
		} else { //Si no se ha introducido ninguno, mostrar el siguiente mensaje
			System.out.println("No se han introducido números positivos.");
		}
		
		teclado.close();

	}

}
