/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 01/10/2026
 * Objetivo: Crear tipos enumerados y mostrarlos exolicando su valor
 */

package ejercicio4;

public class Ejercicio4 {
	public enum Tamanos {PEQUENO, MEDIANO, GRANDE, EXTRAGRANDE}; //Crear el tipo enumerado

	public static void main(String[] args) { //Crear variables y asignarles un valor
		Tamanos tamano1 = Tamanos.PEQUENO;
		Tamanos tamano2 = Tamanos.MEDIANO;
		Tamanos tamano3 = Tamanos.GRANDE;
		Tamanos tamano4 = Tamanos.EXTRAGRANDE;
		
		System.out.println(tamano1 + ": Tiny"); //Mostrar el valor de las variables explicándolo con un texto
		System.out.println(tamano2 + ": Medium");
		System.out.println(tamano3 + ": Long");
		System.out.println(tamano4 + ": XL");

	}

}
