/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 26/10/2026
 * Objetivo: Aplicación de senderismo
 */

package ejercicio8;

import java.util.Scanner;

public class Ejercicio8 {

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		//Declarar las variables
		String nombre;
        String apellidos;
        int edad;
        int rutasRealizadas;
        double distanciaUltimaRuta;

        double distancia;
        double sumaDistancias = 0;
        double distanciaMayor = 0;
        String ciudad;
        String ciudadMayor = ""; //Inicializar con un valor vacío
        //Pedir datos
        System.out.print("Introduce tu nombre: ");
        nombre = teclado.nextLine();

        System.out.print("Introduce tus apellidos: ");
        apellidos = teclado.nextLine();

        System.out.print("Introduce tu edad: ");
        edad = teclado.nextInt();
        //Bucle para que la edad sea correcta
        while (edad <= 17 || edad >= 45) {
        	System.out.println("Esa edad no es correcta");
            System.out.print("Introduce tu edad: ");
            edad = teclado.nextInt();
        }
        //Seduir pidiendo datos
        System.out.print("Introduce el número de rutas realizadas: ");
        rutasRealizadas = teclado.nextInt();

        System.out.print("Introduce la distancia de la última ruta: ");
        distanciaUltimaRuta = teclado.nextDouble();
        
        teclado.nextLine(); //Consumir el salto de línea
        //Bucle que se ejecuta 5 veces pidiendo la distancia, la ciudad y los participantes
        for (int i = 1; i <= 5; i++) {
        	System.out.println("Datos de la caminata " + i);

            System.out.print("Distancia: ");
            distancia = teclado.nextDouble();
            sumaDistancias = sumaDistancias + distancia; //Sumar las distancias
            
            if (i == 1 || distancia > distanciaMayor) { //Buscar la distancia mayor
            	distanciaMayor = distancia;
            }
            
            teclado.nextLine(); //Consumir el salto de línea
            
            System.out.print("Ciudad: ");
            ciudad = teclado.nextLine();
            
            if (distancia == distanciaMayor) { //Guardar la ciudad de la distancia mayor
            	ciudadMayor = ciudad;
            }
            
            System.out.print("Número de participantes: ");
            int participantes = teclado.nextInt();
            teclado.nextLine();
        }
        
        double distanciaMedia = sumaDistancias / 5; //Hacer la media de las distancias
        //Mostrar la ficha final
        System.out.println("\n----------------------------------------");
        System.out.println("Nombre: " + nombre + " " + apellidos);
        System.out.println("Edad: " + edad);
        System.out.println("Número de rutas realizadas: " + rutasRealizadas);
        System.out.println("Distancia media (5 últimas rutas): " + distanciaMedia);
        System.out.println("Distancia más larga de las últimas 5 rutas: " + distanciaMayor);
        System.out.println("Ciudad de la ruta más larga: " + ciudadMayor);
        System.out.println("----------------------------------------");

        teclado.close();

	}

}
