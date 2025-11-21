package fag;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import fag.objeto.Construcao;
import fag.objeto.Funcionario;

public class Principal {
	
	public static Scanner scanner = new Scanner(System.in);
	private static List<Funcionario> trabalhador = new ArrayList<>();
	private static List<Construcao> construcao = new ArrayList<>();

	
	public static void main(String [] args) {
		System.out.println("======== SISTEMA DE GERENCIAMENTE DE CONSTRUTORA ========");
		mostrarMenu();
	
		
	}

	private static void mostrarMenu() {
		int escolha = 0;
		
		do {
			System.out.println("\n---------Menu---------");
			System.out.println("1 - Funcionário");
			System.out.println("2 - Obra");
			System.out.println("0 - Sair ");
			System.out.println("\nEscolha uma das opcoes acima para gerenciar: ");
			escolha = scanner.nextInt();
			scanner.nextLine();
			validarEscolha(escolha);
		}while(escolha != 0);
		
		
		
	}
	
	private static void validarEscolha(int escolha) {		//valida escolha do crud da construtora em si
		switch (escolha) {
		case 2:
			verObra();
			break;
		case 1:
			verFuncionario();
			break;
		case 0:
			System.out.println("\nEncerrando...");
			System.out.println("Sistema encerrado com sucesso! ");

			break;

		default:
			System.out.println("\nERRO!");
			System.out.println("Escolha uma opcao valida!");
			break;
		}

	}
	
	
	

												// cuida do crud da obra
	private static void verObra() {
		mostrarMenuObra();
	}

	private static void mostrarMenuObra() {
		int escolha =0;
		do {
			System.out.println("\n---------Menu---------");
			System.out.println("1 - Cadastrar Obra");
			System.out.println("2 - Consultar Obras");
			System.out.println("3 - Excluir Obra ");
			System.out.println("4 - Atualizar Obra");
			System.out.println("0 - Sair ");
			System.out.println("\nEscolha uma das opcoes acima: ");
			escolha = scanner.nextInt();
			scanner.nextLine();
			validarEscolhaObra(escolha);
			
		}while(escolha != 0);
	}
	
	private static void validarEscolhaObra(int escolha) {		// valida escolha do crud da obra em si
		switch(escolha) {
		case 4:
			atualizarObra();
			break;
		case 3:
			excluirObras();
			break;
		case 2:
			consultarObras();
			break;
		case 1:
			cadastrarObra();
			break;
		case 0:
			System.out.println("\nOperacoes na aba --Obra-- encerrada com sucesso!");
			break;
		default:
			System.out.println("\nERRO!!!");
			System.out.println("Escolha uma opcao valida!");
			break;
		
		}	
	}
	

		private static void atualizarObra() {
		consultarObras();
		
		if(construcao.isEmpty()) {		//se lista vazia, cancela
			return;
		}
		
		System.out.println("\nEscolha qual obra voce quer alterar: ");
		System.out.println("Digite 0 para cancelar: ");
		int escolha = scanner.nextInt();
		scanner.nextLine();
		
		if(escolha == 0) {
			System.out.println("\nOperacao de atualizacao cancelada!");
			return;
		}
		
		if(escolha<0 || escolha>construcao.size()) {
			System.out.println("\nEscolha uma opcao valida!");
			atualizarObra();
		}
		
		if(escolha>0 && escolha<=construcao.size()) {
			menuEdicaoObra();
			int escolhaEdicao = scanner.nextInt();
			scanner.nextLine();
			
			if(escolhaEdicao<0 || escolhaEdicao>3) {
				System.out.println("\nEscolha uma opcao valida!");
				atualizarObra();
			}
			else {
				alterarDadosObra(escolha, escolhaEdicao);
			}
		}
			
	}

		private static void alterarDadosObra(int escolha, int escolhaEdicao) {
			if(escolhaEdicao == 1) {
				Construcao obra = construcao.get(escolha - 1);
				String nomeAntigo = obra.getNome();
				
				System.out.println("\nDigite o novo nome da obra: ");
				construcao.get(escolha-1).setNome(scanner.nextLine());
				System.out.println("\nNome alterado com sucesso!");
				
				for (Funcionario peao : trabalhador) {
				    if (peao.getConstrucao().equals(nomeAntigo)) {
				        peao.setConstrucao(obra.getNome());
				    }
				}
				atualizarObra();
			}
			if(escolhaEdicao == 2) {
				System.out.println("\nDigite o novo endereco da obra: ");
				construcao.get(escolha-1).setEndereco(scanner.nextLine());
				System.out.println("\nEndereco alterado com sucesso!");
				atualizarObra();
			}
			if(escolhaEdicao == 3) {
				System.out.println("\nDigite a nova data de inicio da obra: ");
				construcao.get(escolha-1).setDataInicio(scanner.nextLine());
				System.out.println("\nData de inicio alterada com sucesso!");
				atualizarObra();
			}
			if(escolhaEdicao == 0) {
				System.out.println("\nSaindo do menu Edicao... ");
				return;
			}
		}

		private static void menuEdicaoObra() {
			System.out.println("\n1- Editar nome da obra");
			System.out.println("2- Editar endereco da obra");
			System.out.println("3- Editar data de inicio da obra");
			System.out.println("0- Sair");
			System.out.println("\nEscolha o que deseja editar:  ");
		}

		private static void excluirObras() {
		consultarObras();
		
		if(construcao.isEmpty()) {
			return;
		}
		
		System.out.println("\nQual das obras acima deseja excluir? ");
		System.out.println("Digite 0 para sair: ");
		int escolha = scanner.nextInt();
		scanner.nextLine();
		
		if(escolha == 0) {
			return;
		}
		
		if(escolha>0 && escolha<=construcao.size()) {
			Construcao obraRemovida = construcao.get(escolha - 1);


			// Remove vinculo dos funcionario
			for (Funcionario peao : trabalhador) {
				if (peao.getConstrucao().equals(obraRemovida.getNome())) {
					peao.setConstrucao("Sem obra cadastrada");
				}
			}
			
			construcao.remove(escolha -1);
			System.out.println("\nObra removida com sucesso!");
		}
		else {
			System.out.println("\nEscolha uma opcao valida!");
			excluirObras();
		}
		
		
		
	}

		private static void consultarObras() {
		System.out.println("\n====== OBRAS ======");
		if(construcao.isEmpty()) {
			System.out.println("\nNao ha obras cadastradas no momento!");
		}
		
		for(Construcao obra: construcao) {
			System.out.printf("\n	Obra- %d\n", construcao.indexOf(obra)+1);
			obra.mostrarResumoObras();
			System.out.println("----------");
		}
		
		System.out.println("\n====== FIM DA LISTA ======");
	}

		
		
		
		private static void cadastrarObra() {
		Construcao obra = new Construcao();
		
		System.out.println("\nDigite o nome da obra:");
		obra.setNome(scanner.nextLine());
		if(obra.getNome() == null || obra.getNome().isBlank()) {
			return;
		}
		
		System.out.println("\nDigite o endereco da obra: ");
		obra.setEndereco(scanner.nextLine());
		if(obra.getEndereco() == null || obra.getEndereco().isBlank()) {
			return;
		}
		
		System.out.println("\nInsira a data de inicio da obra: ");
		obra.setDataInicio(scanner.nextLine());
		if(obra.getDataInicio() == null || obra.getDataInicio().isBlank()) {
			return;
		}
		
		
		construcao.add(obra);
		System.out.println("\nObra cadastrada com sucesso!");
		
		
		
	}

		
		
		
		
		
		
		
		
		
		
		
		
		
		
										//cuida do crud do funcionario
	
	private static void verFuncionario() {
		mostrarMenuFuncionario();
		
	}

	private static void mostrarMenuFuncionario() {
		int escolha =0;
		do {
			System.out.println("\n---------Menu---------");
			System.out.println("1 - Cadastrar Funcionario");
			System.out.println("2 - Consultar Funcionarios");
			System.out.println("3 - Excluir Funcionario");
			System.out.println("4 - Atualizar Funcionario"); //  editar dados
			System.out.println("0 - Sair ");
			System.out.println("\nEscolha uma das opcoes acima: ");
			escolha = scanner.nextInt();
			scanner.nextLine();
			validarEscolhaFuncionario(escolha);
			
		}while(escolha != 0);
	}

	private static void validarEscolhaFuncionario(int escolha) {		//valida escolha do crud funcionario
		switch(escolha) {
		case 4:
			atualizarFuncionario();
			break;
		case 3:
			excluirFuncionario();
			break;
		case 2:
			consultarFuncionarios();
			break;
		case 1:
			cadastrarFuncionario();
			break;
		case 0:
			System.out.println("\nOperacoes na aba --Funcionarios-- encerrada com sucesso!");
			break;
			
		default:
			System.out.println("\nERRO !!! Escolha uma opcao valida!");
			System.out.println("Escolha uma opcao valida!");
			break;
		}
	
	}

	private static void atualizarFuncionario() {
		int escolha = 0;
		consultarFuncionarios();
		
		if(trabalhador.isEmpty()) {
			return;
		}
		
		System.out.println("\nEscolha o funcionario que deseja editar: ");
		System.out.println("Digite 0 para cancelar operacao: ");
		
		escolha = scanner.nextInt();
		scanner.nextLine();
		
		if(escolha == 0) {
			System.out.println("\nOperacao de edicao cancelada!");
		}
		
		if(escolha<0 || escolha>trabalhador.size()) {
			System.out.println("\nEscolha uma opcao valida!");
			atualizarFuncionario();
		}
		
		if(escolha>0 && escolha<=trabalhador.size()) {
			mostrarMenuEdicao();
			int escolhaEdicao = scanner.nextInt();
			scanner.nextLine();
			
			if(escolhaEdicao<0 || escolhaEdicao>4) {				// se as escolhas forem diferentes das opcoes existentes
				System.out.println("\nEscolha uma opcao valida!");
				atualizarFuncionario();
			}
			else {
				editarDados(escolhaEdicao, escolha);

			}
		}
			
	}

	private static void mostrarMenuEdicao() {
		System.out.println("\n1 - Editar nome ");
		System.out.println("2 - Editar cargo ");
		System.out.println("3 - Editar salario ");
		System.out.println("4 - Editar construcao ");
		System.out.println("0 - Sair ");
		System.out.println("\nEscolha o que deseja editar:  ");		
	}

	private static void editarDados(int escolhaEdicao, int escolha) {
		if(escolhaEdicao == 1) {
			System.out.println("\nDigite o novo nome:");
			trabalhador.get(escolha-1).setNome(scanner.nextLine());
			System.out.println("\nNome atualizado com sucesso!");
			atualizarFuncionario();
		}
		else if(escolhaEdicao == 2) {
			System.out.println("\nDigite o novo cargo: ");
			trabalhador.get(escolha-1).setCargo(scanner.nextLine());
			System.out.println("\nCargo atualizado com sucesso!");
			atualizarFuncionario();
		}
		else if(escolhaEdicao == 3){
			System.out.println("\nDigite o novo salario: ");
			trabalhador.get(escolha-1).setSalario(scanner.nextDouble());
			System.out.println("\nSalario atualizado com sucesso!");
			atualizarFuncionario();
		}
		else if(escolhaEdicao == 4) {
			
			if (construcao.isEmpty()) {
				System.out.println("\nNão há obras cadastradas!");
				System.out.println("Cadastre uma obra!");
				return;
				}
			
			
			
			consultarObras();
			System.out.println("\nEscolha a construcao que deseja se vincular:");
			int opcao = scanner.nextInt();
			scanner.nextLine();

			if (opcao > 0 && opcao <= construcao.size()) {
				
				Funcionario peao = trabalhador.get(escolha - 1);
				for (Construcao obra : construcao) {//vai remover obra antiga
		            if (obra.getNome().equals(peao.getConstrucao())) {
		                obra.removerFuncionario(peao);
		            }
		        }
				
				Construcao obraEscolhida = construcao.get(opcao - 1);
				peao.setConstrucao(obraEscolhida.getNome());
				obraEscolhida.adicionarFuncionario(peao);
				System.out.println("\nObra atualizada!");
			}
			else {
				System.out.println("insira uma obra valida!");
				return;
			}
			
			
			
			/*System.out.println("\nDigite a nova construcao: ");
			trabalhador.get(escolha-1).setConstrucao(scanner.nextLine());
			System.out.println("\nConstrucao atualizada com sucesso!");*/
			atualizarFuncionario();
		}
		else {
			System.out.println("\nSaindo do menu edicao...");
			return;
		}
	}

	private static void excluirFuncionario() {
		consultarFuncionarios();
		if(trabalhador.isEmpty()) {
			return;
		}
		
		System.out.println("\nQual funcionario deseja excluir do cadastro? :");
		System.out.println("Digite 0 para sair: ");

		int escolha = scanner.nextInt();
		scanner.nextLine();
		
		if(escolha == 0) {
			return;
		}
		
		if(escolha>0 && escolha<=trabalhador.size()) {
			Funcionario peao = trabalhador.get(escolha - 1);


			// Remove da obra
			for (Construcao obra : construcao) {
				if (obra.getNome().equals(peao.getConstrucao())) {
					obra.removerFuncionario(peao);
				}
			}
			
			trabalhador.remove(escolha -1);
			System.out.println("\nFuncionario removido com sucesso!");
		}
		else {
			System.out.println("\nEscolha uma opcao valida!");
			excluirFuncionario();
		}
	}

	private static void consultarFuncionarios() {
		System.out.println("\n====== TRABALHADORES ======");
		if(trabalhador.isEmpty()) {
			System.out.println("\nNao ha funcionarios cadastrados!");
			return;
		}
		
		for(Funcionario funcionario: trabalhador) {
			System.out.printf("\n	Funcionario %d", trabalhador.indexOf(funcionario)+1);
			funcionario.mostrarResumo();
			System.out.println("\n--------");
			
		}
		
		System.out.println("\n====== FIM DA LISTA ======");
	}

	private static void cadastrarFuncionario() {
		Funcionario funcionario = new Funcionario();
		
		System.out.println("\nInsira o nome do funcionario: ");
		funcionario.setNome(scanner.nextLine());
		
		if(funcionario.getNome() == null || funcionario.getNome().isBlank()) {
			return;
		}
		
		System.out.println("\nInsira o cargo do funcionario: ");
		funcionario.setCargo(scanner.nextLine());
		
		if(funcionario.getCargo() == null || funcionario.getCargo().isBlank()) {
			return;
		}
		
		System.out.println("\nInsira o salario do funcionario: ");
		funcionario.setSalario(scanner.nextDouble());
		scanner.nextLine();
		
		if(funcionario.getSalario() <=0) {
			return;
		}
		
		System.out.println("\nDeseja vincular o funcionário a uma obra?");
		System.out.println("1 - Sim");
		System.out.println("2 - Não");
		int opcao = scanner.nextInt(); 
		scanner.nextLine();
		
		gerenciarVinculo(opcao, funcionario);


		
		/*System.out.println("\nInsira a construcao em que o funcionario trabalha: ");
		funcionario.setConstrucao(scanner.nextLine());
		
		if(funcionario.getConstrucao() == null || funcionario.getConstrucao().isBlank()) {
			return;
		}*/
		
		trabalhador.add(funcionario);
		System.out.println("\nFuncionario cadastrado com sucesso!");

		
	}

	private static void gerenciarVinculo(int opcao, Funcionario funcionario) {

		if (opcao == 1) {
			if (construcao.isEmpty()) {
					System.out.println("\nNão há obras cadastradas! Funcionário ficará sem vínculo.");
						funcionario.setConstrucao("Sem obra cadastrada no momento!");
			} 
			else {
				consultarObras();
				System.out.println("\nEscolha a obra: ");
				int numero = scanner.nextInt(); 
				scanner.nextLine();

					if (numero > 0 && numero <= construcao.size()) {
						Construcao obraEscolhida = construcao.get(numero - 1);
						funcionario.setConstrucao(obraEscolhida.getNome());
						obraEscolhida.adicionarFuncionario(funcionario);
					}
					else {
						System.out.println("insira uma obra valida!");
						return;
					}
			}
		} 
		else {
			
			funcionario.setConstrucao("Sem obra cadastrada");
			}	
		
		
	}
	
	
	
	
	
}








//obra.funcionario.adicionar: se não ha obra, não tem que adicionar então recebe "sem obra registrada"
//se apagar obra. funcionario recebe msm frase


//CADASTRAR FUNCIONARIO
//mostrar menu de obras na hr de colocar a obra
//obra.funcionario.adicionar: se não ha obra, não tem que adicionar então recebe "sem obra registrada"
//se apagar obra. funcionario recebe msm frase
//atualiza obras com novo funcionario na lista;









