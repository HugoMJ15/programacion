/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 28/10/2026
 * Objetivo: Calcular y mostrar la suma y el producto de los 10 primeros números naturales
 */

package ejercicio9;

public class Ejercicio9 {

	public static void main(String[] args) {
		
		int suma = 0; //Declarar e inicializar el acumulador "suma" a 0
		int producto = 1; //Declarar e inicializar el acumulador "producto" a 1
		
		for (int i=1; i<=10; i++) { //El contador empieza en 1, se repite 10 veces, se suma 1 al contador cada repetición
			suma = i + suma; //Sumar
			producto = i * producto; //Multiplicar
		}
		//Mostrar los resultados
		System.out.println("Resultado final de la suma: " + suma);
		System.out.println("Resultado final del producto: " + producto);

	}

}
