package com.classes.main;

import com.classes.BO.AvaliacaoBO;
import com.classes.DAO.MySQL.AvaliacaoDAOMySQL;
import com.classes.DTO.Avaliacao;
import com.classes.DTO.Livro;
import com.classes.DTO.Usuario;
import com.classes.util.DadosDeTeste;
import java.time.LocalDateTime;
import java.util.List;

// Teste de Avaliacao: inserir, pesquisar, alterar, procurar por codigo e excluir
public class MainTesteAvaliacao {
	public static void main(String[] args) {
		Usuario autor = DadosDeTeste.criarUsuario("autor");
		Livro l = DadosDeTeste.criarLivro(autor);
		AvaliacaoDAOMySQL dao = new AvaliacaoDAOMySQL();
		AvaliacaoBO avaliacaoBO = new AvaliacaoBO(dao);
		int antes = avaliacaoBO.pesquisarTodos().size();

		Avaliacao avaliacao = new Avaliacao();
		avaliacao.setCodigoUsuario(autor.getCodigo());
		avaliacao.setCodigoLivro(l.getCodigo());
		avaliacao.setNota(3);
		avaliacao.setResenha("Resenha original");
		avaliacao.setDataHora(LocalDateTime.now());
		if (avaliacaoBO.inserir(avaliacao))
			System.out.println("Inserido com Sucesso");
		else
			System.out.println("Erro ao Inserir");
		System.out.println("Existe? " + avaliacaoBO.existe(avaliacao));

		List<Avaliacao> lista = avaliacaoBO.pesquisarTodos();
		System.out.println("Registros: " + antes + " -> " + lista.size());
		Avaliacao ultimo = lista.get(lista.size() - 1);
		System.out.println(ultimo);

		ultimo.setNota(5);
		avaliacaoBO.alterar(ultimo);
		System.out.println("Depois de alterar: " + avaliacaoBO.procurarPorCodigo(ultimo));

		if (avaliacaoBO.excluir(ultimo))
			System.out.println("Excluido com Sucesso");
		else
			System.out.println("Erro ao Excluir");
		System.out.println("Registros no fim: " + avaliacaoBO.pesquisarTodos().size());
		DadosDeTeste.limpar(autor);
	}
}
