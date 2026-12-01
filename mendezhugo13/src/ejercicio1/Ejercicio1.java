/*
 * Autor: Hugo Méndez Jiménez
 * Fecha: 02/10/2026
 * Objetivo: Pedir datos para luego mostrarlos en un mensaje
 */

package ejercicio1;

import java.util.Scanner;

public class Ejercicio1 {

	public static void main(String[] args) {
		Scanner datos = new Scanner (System.in); //Pedir datos
		
		String nombre;
		System.out.print("Nombre: ");
		nombre = datos.nextLine();
		
		String apellidos;
		System.out.print("Apellidos: ");
		apellidos = datos.nextLine();
		
		String fechaNacimiento;
		System.out.print("Fecha de nacimiento: ");
		fechaNacimiento = datos.nextLine();
		
		double salarioBruto;
		System.out.print("Salario bruto: ");
		salarioBruto = datos.nextDouble();
		
		int tiempoTrabajando;
		System.out.print("Años trabajando en la empresa: ");
		tiempoTrabajando = datos.nextInt();
		
		double salarioNeto;
		double aumento;
		double salarioTotal;
		
		salarioNeto = salarioBruto - (salarioBruto * 0.15); //Calcular variables
		aumento = salarioBruto * 0.02 * tiempoTrabajando;
		salarioTotal = salarioNeto + aumento;
		
	//Mostrar mensaje
		
		System.out.println("Estimad@ " + nombre + " " + apellidos + ", su "
				+ "salario bruto es " + salarioBruto + " teniendo en "
				+ "cuenta un IRPF del 15% \nsu salario neto es "
				+ salarioNeto + ". Debido a sus " + tiempoTrabajando
				+ " años trabajando en la empresa su salario se "
				+ "incrementará \nen un 2% por cada año. El aumento es de "
				+ aumento + " y el salario total es " + salarioTotal + ".");
		
		datos.close(); //Cerrar Scanner

	}

}
