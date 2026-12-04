package com.classes.main;

import com.classes.BO.ComentarioBO;
import com.classes.DAO.MySQL.ComentarioDAOMySQL;
import com.classes.DTO.Comentario;
import com.classes.DTO.Livro;
import com.classes.DTO.Usuario;
import com.classes.util.DadosDeTeste;
import java.time.LocalDateTime;
import java.util.List;

// Teste de Comentario: inserir, pesquisar, alterar, procurar por codigo e excluir
public class MainTesteComentario {
	public static void main(String[] args) {
		Usuario autor = DadosDeTeste.criarUsuario("autor");
		Livro l = DadosDeTeste.criarLivro(autor);
		ComentarioDAOMySQL dao = new ComentarioDAOMySQL();
		ComentarioBO comentarioBO = new ComentarioBO(dao);
		int antes = comentarioBO.pesquisarTodos().size();

		Comentario comentario = new Comentario();
		comentario.setCodigoUsuario(autor.getCodigo());
		comentario.setCodigoLivro(l.getCodigo());
		comentario.setTexto("Comentario original");
		comentario.setDataHora(LocalDateTime.now());
		if (comentarioBO.inserir(comentario))
			System.out.println("Inserido com Sucesso");
		else
			System.out.println("Erro ao Inserir");

		List<Comentario> lista = comentarioBO.pesquisarTodos();
		System.out.println("Registros: " + antes + " -> " + lista.size());
		Comentario ultimo = lista.get(lista.size() - 1);
		System.out.println(ultimo);

		ultimo.setTexto("Comentario alterado pelo teste");
		comentarioBO.alterar(ultimo);
		System.out.println("Depois de alterar: " + comentarioBO.procurarPorCodigo(ultimo));

		if (comentarioBO.excluir(ultimo))
			System.out.println("Excluido com Sucesso");
		else
			System.out.println("Erro ao Excluir");
		System.out.println("Registros no fim: " + comentarioBO.pesquisarTodos().size());
		DadosDeTeste.limpar(autor);
	}
}
