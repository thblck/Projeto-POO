package com.classes.main;

import com.classes.BO.CurtidaBO;
import com.classes.DAO.MySQL.CurtidaDAOMySQL;
import com.classes.DTO.Curtida;
import com.classes.DTO.Postagem;
import com.classes.DTO.Usuario;
import com.classes.util.DadosDeTeste;
import java.time.LocalDateTime;
import java.util.List;

// Teste de Curtida: inserir, pesquisar, alterar, procurar por codigo e excluir
public class MainTesteCurtida {
	public static void main(String[] args) {
		Usuario autor = DadosDeTeste.criarUsuario("autor");
		Postagem p = DadosDeTeste.criarPostagem(autor);
		CurtidaDAOMySQL dao = new CurtidaDAOMySQL();
		CurtidaBO curtidaBO = new CurtidaBO(dao);
		int antes = curtidaBO.pesquisarTodos().size();

		Curtida curtida = new Curtida();
		curtida.setCodigoUsuario(autor.getCodigo());
		curtida.setCodigoPostagem(p.getCodigo());
		curtida.setDataHora(LocalDateTime.now());
		if (curtidaBO.inserir(curtida))
			System.out.println("Inserido com Sucesso");
		else
			System.out.println("Erro ao Inserir");
		System.out.println("Existe? " + curtidaBO.existe(curtida));

		List<Curtida> lista = curtidaBO.pesquisarTodos();
		System.out.println("Registros: " + antes + " -> " + lista.size());
		Curtida ultimo = lista.get(lista.size() - 1);
		System.out.println(ultimo);

		ultimo.setDataHora(LocalDateTime.now().plusMinutes(1));
		curtidaBO.alterar(ultimo);
		System.out.println("Depois de alterar: " + curtidaBO.procurarPorCodigo(ultimo));

		if (curtidaBO.excluir(ultimo))
			System.out.println("Excluido com Sucesso");
		else
			System.out.println("Erro ao Excluir");
		System.out.println("Registros no fim: " + curtidaBO.pesquisarTodos().size());
		DadosDeTeste.limpar(autor);
	}
}
