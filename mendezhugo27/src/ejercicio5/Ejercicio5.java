/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 15/10/2026
 * Objetivo: Crear una calculadora
 */

package ejercicio5;

import java.util.Scanner;

public class Ejercicio5 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Pedir los dos valores
		double num1;
		System.out.print("Introduzca el valor 1: ");
		num1 = teclado.nextDouble();
		
		double num2;
		System.out.print("\nIntroduzca el valor 2: ");
		num2 = teclado.nextDouble();
		//Mostrar las opciones
		System.out.println("\nIndique la operación que quiere realizar:");
		System.out.println("(1) Suma");
        System.out.println("(2) Resta");
        System.out.println("(3) Multiplicación");
        System.out.println("(4) División");
        //Guardar la opción escogida
        int operacion;
        System.out.print("\nInserte un número: ");
        operacion = teclado.nextInt();
        //Inicializar la variable donde se va a guardar el resultado de la operación
        double resultado;
        //Ejecutar la operación elegida
        switch (operacion) {
        	case 1:
        		resultado = num1 + num2;
        		System.out.println("\nResultado: " + resultado);
        		break;
        		
        	case 2:
        		resultado = num1 - num2;
        		System.out.println("\nResultado: " + resultado);
        		break;
        		
        	case 3:
        		resultado = num1 * num2;
        		System.out.println("\nResultado: " + resultado);
        		break;
        	//Evitar dividir entre 0
        	case 4:
        		if (num2 !=0) { //Si el segundo número no es 0, se hace la división
        			resultado = num1 / num2;
        			System.out.println("\nResultado: " + resultado);
        		} else { //Si es 0, se muestra el mensaje de error
        			System.out.println("\nError: no se puede dividir entre 0");
        		
        		}
        		break;
        	//Avisar al usuario si escoge una opción incorrecta
        	default:
        		System.out.println("\nLa operación seleccionada no es válida");
        
        }
		
		teclado.close();

	}

}
