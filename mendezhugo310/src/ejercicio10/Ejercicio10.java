/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 17/11/2026
 * Objetivo: Cálculos relacionados con la altura
 */

package ejercicio10;

import java.util.Scanner;

public class Ejercicio10 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		
		System.out.print("¿Cuántas personas hay? (N): "); //Pedir el número N de personas que hay
        int n = teclado.nextInt();
        
        double alturas[] = new double[n]; //Crear el array de alturas con tamaño N
        //Alturas máxima y mínima
        double suma = 0; //Acumulador que suma las alturas
        double alturaMaxima = 0;
        double alturaMinima = 0;
        
        for (int i=0; i<alturas.length; i++) { //Pedir y guardar las alturas
        	
        	System.out.print("Altura de la persona " + (i+1) + ": ");
        	alturas[i] = teclado.nextDouble();
        	
        	suma = suma + alturas[i]; //Sumar las alturas
        	//Calcular máximo y mínimo
        	if (i==0) { //Asignar la primera altura como máxima y mínima
        		
        		alturaMaxima = alturas[i];
                alturaMinima = alturas[i];
                
        	} else { //Actualizar máximo y mínimo
        		
        		if (alturas[i] > alturaMaxima) {
        			alturaMaxima = alturas[i];
        		}
        		
        		if (alturas[i] < alturaMinima) {
        			alturaMinima = alturas[i];
        		}
        	}
        }
        
        double media = suma / n; //Calcular media
        //Acumuladores por encima y por debajo de la media
        int porEncima = 0;
        int porDebajo = 0;
        
        for (int i=0; i<alturas.length; i++) { //Calcular por encima y por debajo de la media
        	
        	if (alturas[i] > media) {
        		porEncima++;
        		
        	} else if (alturas[i] < media) {
        		porDebajo++;
        	}
        }
		//Resultado
        System.out.println("Altura media: " + media + " metros");
        System.out.println("Altura máxima: " + alturaMaxima + " metros");
        System.out.println("Altura mínima: " + alturaMinima + " metros");
        System.out.println("Personas por encima de la media: " + porEncima);
        System.out.println("Personas por debajo de la media: " + porDebajo);
        
		teclado.close();
	}
}
