package fag.objeto;

import fag.Principal;

public class Funcionario {
	
	private String nome;
	private String cargo;
	private double salario;
	private String construcao;
	
	
	
	public Funcionario() {
		
	}
	
	public Funcionario(String nome, String cargo, double salario, String construcao) {
		setNome(nome);
		setCargo(cargo);
		setSalario(salario);
		setConstrucao(construcao);
	}
	
	
	
	
	public String getNome() {
		return nome;
	}
	
	public String getCargo() {
		return cargo;
	}
	
	public double getSalario() {
		return salario;
	}
	
	public String getConstrucao() {
		return construcao;
	}
	
	
	
	
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
		else {
			System.out.println("\nInsira um nome valido!");
			setNome(Principal.scanner.nextLine());
		}
	}
	
	{
		
	}
	public void setCargo(String cargo) {
		if(cargo != null && !cargo.isBlank()) {
			this.cargo = cargo;
		}
		else {
			System.out.println("\nInsira um cargo valido!");
			setCargo(Principal.scanner.nextLine());
		}
		
	}
	
	
	public void setSalario(double salario) {
		if(salario > 0 ) {
			this.salario = salario;
		}
		else {
			System.out.println("\nInsira um valor valido!");
			setSalario(Principal.scanner.nextDouble());
		}
	}	
	
	public void setConstrucao(String construcao) {
		if(construcao != null && !construcao.isBlank()) {
			this.construcao = construcao;
		}
		else {
			System.out.println("\nInsira uma nome valido para a construcao!");
			setConstrucao(Principal.scanner.nextLine());
		}
	}
	
	public void mostrarResumo() {
		System.out.printf("\nNome: %s", nome);
		System.out.printf("\nCargo: %s", cargo);
		System.out.printf("\nSalario: %.2f", salario);
		System.out.printf("\nConstrucao: %s", construcao);
	}
	
	
	
	
	
	

}
