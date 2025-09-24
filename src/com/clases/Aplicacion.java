package com.clases;

public class Aplicacion {
	public static void main(String[] args) {
		Empleado empleado1 = new Empleado ("Empleado ", "Johnatan", 1332, 4);
		Gerente gerente1 = new Gerente ("Gerente" , "Juan", 2656, 5, 200);
		Director director1 = new Director ("Director" , "Jose" , 7777, 6, 200, 150);
		
		empleado1.informacionEmpleado ();
		empleado1.salarioTotal();
		System.out.println();
		gerente1.informacionEmpleado();
		gerente1.salarioGerente();
		System.out.println();
		director1.informacionEmpleado();
		director1.salarioDirector();

}
}
