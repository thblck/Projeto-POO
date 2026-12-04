package com.classes.main;

import com.classes.BO.AcessoBO;
import com.classes.DAO.MySQL.AcessoDAOMySQL;
import com.classes.DTO.Acesso;
import com.classes.DTO.Usuario;
import com.classes.util.DadosDeTeste;
import java.time.LocalDateTime;
import java.util.List;

// Teste de Acesso: inserir, pesquisar, alterar, procurar por codigo e excluir
public class MainTesteAcesso {
	public static void main(String[] args) {
		Usuario autor = DadosDeTeste.criarUsuario("autor");
		AcessoDAOMySQL dao = new AcessoDAOMySQL();
		AcessoBO acessoBO = new AcessoBO(dao);
		int antes = acessoBO.pesquisarTodos().size();

		Acesso acesso = new Acesso();
		acesso.setCodigoUsuario(autor.getCodigo());
		acesso.setInicio(LocalDateTime.now().minusMinutes(20));
		acesso.setFim(LocalDateTime.now());
		if (acessoBO.inserir(acesso))
			System.out.println("Inserido com Sucesso");
		else
			System.out.println("Erro ao Inserir");

		List<Acesso> lista = acessoBO.pesquisarTodos();
		System.out.println("Registros: " + antes + " -> " + lista.size());
		Acesso ultimo = lista.get(lista.size() - 1);
		System.out.println(ultimo);

		ultimo.setFim(LocalDateTime.now().plusMinutes(10));
		acessoBO.alterar(ultimo);
		System.out.println("Depois de alterar: " + acessoBO.procurarPorCodigo(ultimo));

		if (acessoBO.excluir(ultimo))
			System.out.println("Excluido com Sucesso");
		else
			System.out.println("Erro ao Excluir");
		System.out.println("Registros no fim: " + acessoBO.pesquisarTodos().size());
		DadosDeTeste.limpar(autor);
	}
}
