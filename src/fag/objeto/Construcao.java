package fag.objeto;

import java.util.ArrayList;
import java.util.List;

import fag.Principal;

public class Construcao {
	
	private String nome;
	private String endereco;
	private String dataInicio;
	
	private List<Funcionario> funcionarios = new ArrayList<>();
	
	
	public Construcao (){
		
	}
	
	public Construcao(String nome, String endereco, String dataInicio){
		setNome(nome);
		setEndereco(endereco);
		setDataInicio(dataInicio);
	}
	
	
	
	//getters
	public String getNome() {
		return nome;
	}
	
	public String getEndereco() {
		return endereco;
	}
	
	public String getDataInicio() {
		return dataInicio;
	}
	
	public List<Funcionario> getFuncionarios() {
	    return funcionarios;
	}
	
	
	
	//setters
	public void setNome(String nome) {
		if(nome != null && !nome.isBlank()) {
			this.nome = nome;
		}
		else {
			System.out.println("\nDeve constar um nome na construcao!");
			setNome(Principal.scanner.nextLine());
		}
		
	}
	
	
	
	public void setEndereco(String endereco) {
		if(endereco != null && !endereco.isBlank()) {
			this.endereco = endereco;
		}
		else {
			System.out.println("\nDeve constar um Endereco valido!");
			setEndereco(Principal.scanner.nextLine());
		}
	}
	
	
	
	public void setDataInicio(String dataInicio) {
		if(dataInicio != null && !dataInicio.isBlank()) {
			this.dataInicio = dataInicio;
		}
		else {
			System.out.println("\nA construcao deve ter data de inicio!");
			setDataInicio(Principal.scanner.nextLine());
		}
	}
	
	
	
	
	
	
	
	//metodos
	public void adicionarFuncionario(Funcionario peao) {
	    funcionarios.add(peao);
	}

	public void removerFuncionario(Funcionario peao) {
	    funcionarios.remove(peao);
	}
	
	
	public void mostrarResumoObras() {
		System.out.println("\nNome da obra: " + nome);
		System.out.println("Endereco da obra: " + endereco);
		System.out.println("Data de inicio da obra: " + dataInicio);
		System.out.println("Funcionarios nesta obra:");
	    if(funcionarios.isEmpty()){
	        System.out.println("Nenhum funcionario vinculado.");
	    } else {
	        for(Funcionario peao : funcionarios){
	            System.out.println("  - " + peao.getNome() + " (" + peao.getCargo() + ")");
	        }
	    }
	}
	

}
