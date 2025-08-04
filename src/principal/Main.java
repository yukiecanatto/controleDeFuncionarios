package principal;

import controllers.FuncionarioController;

public class Main {
	
	public static void main(String[] args) {
		
		// Criando um objeto da classe de controle
		var funcionarioController = new FuncionarioController();
		
		// Executando o cadastro do funcionário
		funcionarioController.cadastrarFuncionario();
	}

}
