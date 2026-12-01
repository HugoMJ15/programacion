/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 16/11/2026
 * Objetivo: Crear array con 100 números randoms entre 0.0 y 1.0, pedir un número R y mostrar cuántos números son >= a R
 */

package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		double numeros[] = new double[100]; //Crear el array de 100 posiciones
		int contador = 0; //Contador de números >= a R
		//Rellenar las posiciones del array con números randoms [0.0, 1.0)
		for (int i=0; i<numeros.length; i++) {
            numeros[i] = Math.random();
        }
		//Pedir el número R
		System.out.print("Introduce un número (R): ");
        double r = teclado.nextDouble();
        //Contar los números >= a R
        for (int i=0; i<numeros.length; i++) {

            if (numeros[i] >= r) { //Si se cumple la condición, el contador sube 1
                contador++;
            }
        }
		//Mostrar resultado
        System.out.println("Cantidad de números iguales o superiores a R: " + contador);
        
		teclado.close();
	}
}
