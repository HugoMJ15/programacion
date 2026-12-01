/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 29/10/2026
 * Objetivo: Adivinar un número pensado por el usuario
 */

package ejercicio13;

import java.util.Scanner;

public class Ejercicio13 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		int minimo = 1; //Declarar e inicializar el límite inferior del intervalo
        int maximo = 100; //Declarar e inicializar el límite superior del intervalo
        int numero; //Declarar el número que dirá el programa
        String respuesta; //Declarar la respuesta del usuario
        //Adivinar el número
        do {
            numero = (minimo + maximo) / 2; //Calcular el punto medio del rango
            //Proponer el número y guardar la respuesta
            System.out.println("¿Tu número es " + numero + "?");
            System.out.print("El número de arriba es mayor, menor o igual al tuyo: ");
            respuesta = teclado.nextLine();
            //Actualizar el rango según la respuesta introducida
            if (respuesta.equalsIgnoreCase("menor")) { //Si el número propuesto es menor al pensado
                minimo = numero + 1; //Aumentar 1 el mínimo

            } else if (respuesta.equalsIgnoreCase("mayor")) { //Si es mayor
                maximo = numero - 1; //Reducir 1 el máximo
            }

        } while (!respuesta.equalsIgnoreCase("igual")); //Mientras el número no se haya adivinado

        System.out.println("¡He adivinado el número!"); //Mostrar mensaje al adivinar el número
		
		teclado.close();
	}
}
