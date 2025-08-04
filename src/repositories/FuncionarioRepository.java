package repositories;

import java.sql.DriverManager;

import entities.Funcionario;

public class FuncionarioRepository {
	
	/*
	* Método para inserir um funcionário com endereço
	* no banco de dados do MySQL
	*/
	public void inserir(Funcionario funcionario) {
	
		try {
			
			//Parâmetros para conexão com o banco de dados. São necessários esses três
			var host = "jdbc:mysql://localhost:3306/bd_aula03?useSSL=false&serverTimezone=UTC";
			var user = "root";
			var pass = "coti";
			
			//Abrindo conexão com o banco de dados
			var connection = DriverManager.getConnection(host, user, pass);
			
			//Fazendo o cadastro do endereço(escrevendo o comando SQL)
			var statementEnd = connection.prepareStatement("insert into endereco(id, logradouro, numero, complemento, bairro, cidade, estado, cep) values(?,?,?,?,?,?,?,?)");
			statementEnd.setString(1, funcionario.getEndereco().getId().toString());
			statementEnd.setString(2, funcionario.getEndereco().getLogradouro());
			statementEnd.setString(3, funcionario.getEndereco().getNumero());
			statementEnd.setString(4, funcionario.getEndereco().getComplemento());
			statementEnd.setString(5, funcionario.getEndereco().getBairro());
			statementEnd.setString(6, funcionario.getEndereco().getCidade());
			statementEnd.setString(7, funcionario.getEndereco().getEstado());
			statementEnd.setString(8, funcionario.getEndereco().getCep());
			statementEnd.execute(); //Executa o comando
			
			//Fazendo o cadastro do funcionário(escrevendo o comando SQL)
			var statementFun = connection.prepareStatement("insert into funcionario(id, nome, cpf, dataAdmissao, endereco_id) values(?,?,?,?,?)");
			statementFun.setString(1, funcionario.getId().toString());
			statementFun.setString(2, funcionario.getNome());
			statementFun.setString(3, funcionario.getCpf());
			statementFun.setDate(4, java.sql.Date.valueOf(funcionario.getDataAdmissao()));
			statementFun.setString(5, funcionario.getEndereco().getId().toString());
			statementFun.execute(); //executando o comando
			
			connection.close(); //fechando a conexão com o banco de dados, tudo tem de fechar, nada de deixar processo e tralha aberta pesando para nada.
			
			System.out.println("\nDados gravados com sucesso!");
		}
		catch(Exception e) {
			System.out.println("\nFalha ao gravar funcionário" + e.getMessage());
		}
	}

}
