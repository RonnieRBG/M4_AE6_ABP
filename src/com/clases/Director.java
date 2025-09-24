package com.clases;

public class Director extends Gerente {
	
	public double acciones;
	public Director(String cargo, String nombre, int identificador, double salario, double bono, double acciones) {
		super(cargo, nombre, identificador, salario, bono);
		this.acciones = acciones;
		// TODO Auto-generated constructor stub
	}
	
	@Override
	public void informacionEmpleado() {
		super.informacionEmpleado();
		//System.out.println("El bono de genrente es: " + this.bono);
		System.out.println("El valor de las acciones es: " + this.acciones);
		//System.out.println(this.salarioTotal() + this.bono() + this.acciones());
		
		
				
			
		}
	
	public void salarioDirector() {
		double salarioGerente = this.salarioTotal() + this.bono;
		double salarioDirector = salarioGerente + this.acciones;
		System.out.println("Salario total del director es: " + (salarioGerente + this.acciones));
		
		
		
	}
	



	private double acciones() {
		// TODO Auto-generated method stub
		return 0;
	}

	private double bono() {
		// TODO Auto-generated method stub
		return 0;
	}
}
	