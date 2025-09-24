package com.clases;

public class Gerente extends Empleado {
	public double bono;
	public Gerente(String cargo, String nombre, int identificador, double salario, double bono) {
		super(cargo, nombre, identificador, salario);
		this.bono = bono;
		
	}
	
	@Override
	public void informacionEmpleado() {
		super.informacionEmpleado();
		System.out.println("El bono de Gerente es: " + this.bono);
		;
	}
	
	public void salarioGerente ( ) {
		System.out.println("El salario final del gerente es:  " + (this.salarioTotal() + this.bono));
		
	}

}
