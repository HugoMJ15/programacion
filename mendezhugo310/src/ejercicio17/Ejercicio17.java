/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 19/11/2026
 * Objetivo: Pedir 20 valores, poner 10 en un array y 10 en otro y compararlos con métodos Arrays
 */

package ejercicio17;

import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio17 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		// Crear los dos arrays de 10 posiciones
        int numeros1[] = new int[10];
        int numeros2[] = new int[10];
        //Pedir los 20 números
        for (int i=0; i<numeros1.length; i++) { //Array 1
        	
            System.out.print("Dime un número para el primer array: ");
            numeros1[i] = teclado.nextInt();
        }
        
        for (int i=0; i<numeros2.length; i++) { //Array 2
        	
            System.out.print("Dime un número para el segundo array: ");
            numeros2[i] = teclado.nextInt();
        }
        //Comparar los dos arrays
        if (Arrays.equals(numeros1, numeros2)) { //Si son iguales, indicar
        	System.out.println("Los dos arrays son iguales");
        	
        } else { //Si no son iguales, indicar
        	System.out.println("Los dos arrays son diferentes");
        }
		
		teclado.close();
	}
}
