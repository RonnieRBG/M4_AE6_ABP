package com.clases;

public class Empleado {
	private String cargo;
	protected String nombre;
	private int identificador;
	private double salario;
	
	
	public Empleado(String cargo, String nombre, int identificador, double salario) {
		super();
		this.cargo = cargo;
		this.nombre = nombre;
		this.identificador = identificador;
		this.salario = salario;
	}
		
	
		public double getSalario() {
		return salario;
	}


	public void setSalario(double salario) {
		this.salario = salario;
	}


		public double salarioTotal () {
			double salarioTotal = this.salario *160;
			System.out.println("El salario total del empleado es: " + salarioTotal);
			return salarioTotal;
			
		}
		
		public void informacionEmpleado () {
			System.out.print(this.cargo + ": " + this.nombre );
			System.out.println();
			System.out.println("ID:  " + this.identificador);
			System.out.println("Salario base: " + this.salario);
			
		}
}
