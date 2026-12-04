package com.classes.main;

import com.classes.BO.PostagemBO;
import com.classes.DAO.MySQL.PostagemDAOMySQL;
import com.classes.DTO.Postagem;
import com.classes.DTO.Usuario;
import com.classes.Enums.TipoPostagem;
import com.classes.util.DadosDeTeste;
import java.time.LocalDateTime;
import java.util.List;

// Teste de Postagem: inserir, pesquisar, alterar, procurar por codigo e excluir
public class MainTestePostagem {
	public static void main(String[] args) {
		Usuario autor = DadosDeTeste.criarUsuario("autor");
		PostagemDAOMySQL dao = new PostagemDAOMySQL();
		PostagemBO postagemBO = new PostagemBO(dao);
		int antes = postagemBO.pesquisarTodos().size();

		Postagem postagem = new Postagem();
		postagem.setCodigoUsuario(autor.getCodigo());
		postagem.setTipo(TipoPostagem.PERGUNTA);
		postagem.setTexto("Alguem indica um livro?");
		postagem.setDataHora(LocalDateTime.now());
		if (postagemBO.inserir(postagem))
			System.out.println("Inserido com Sucesso");
		else
			System.out.println("Erro ao Inserir");

		List<Postagem> lista = postagemBO.pesquisarTodos();
		System.out.println("Registros: " + antes + " -> " + lista.size());
		Postagem ultimo = lista.get(lista.size() - 1);
		System.out.println(ultimo);

		ultimo.setTexto("Texto alterado pelo teste");
		postagemBO.alterar(ultimo);
		System.out.println("Depois de alterar: " + postagemBO.procurarPorCodigo(ultimo));

		if (postagemBO.excluir(ultimo))
			System.out.println("Excluido com Sucesso");
		else
			System.out.println("Erro ao Excluir");
		System.out.println("Registros no fim: " + postagemBO.pesquisarTodos().size());
		DadosDeTeste.limpar(autor);
	}
}
