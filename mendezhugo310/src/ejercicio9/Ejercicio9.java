/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 16/11/2026
 * Objetivo: Crear array con 100 números randoms entre 1 y 10, pedir un número N y mostrar dónde aparece
 */

package ejercicio9;

import java.util.Scanner;

public class Ejercicio9 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int numeros[] = new int[100]; //Crear el array de 100 posiciones
		//Rellenar las posiciones del array con números randoms entre 1 y 10
		for (int i=0; i<numeros.length; i++) {
            numeros[i] = (int) (Math.random()*10+1);
        }
		//Pedir el número N
		System.out.print("Introduce un número entre 1 y 10: ");
        int n = teclado.nextInt();
        
        boolean encontrado = false; //Interruptor
        
        for (int i=0; i<numeros.length; i++) { //Recorrer vector
        	//Si se encuentra el número, se muestra y el interruptor se activa
            if (numeros[i] == n) {
            	System.out.println("El número " + n + " está en la posición " + i);
            	encontrado = true;
            }
        }
        //Si no se encuentra, se indica
        if (encontrado == false) {
            System.out.println("El número " + n + " no está en el array");
        }
		
		teclado.close();
	}
}
