package com.classes.main;

import com.classes.BO.LivroBO;
import com.classes.DAO.MySQL.LivroDAOMySQL;
import com.classes.DTO.Livro;
import com.classes.DTO.Usuario;
import com.classes.Enums.Genero;
import com.classes.Enums.StatusLivro;
import com.classes.util.DadosDeTeste;
import java.time.LocalDateTime;
import java.util.List;

// Teste de Livro: inserir, pesquisar, alterar, procurar por codigo e excluir
public class MainTesteLivro {
	public static void main(String[] args) {
		Usuario autor = DadosDeTeste.criarUsuario("autor");
		LivroDAOMySQL dao = new LivroDAOMySQL();
		LivroBO livroBO = new LivroBO(dao);
		int antes = livroBO.pesquisarTodos().size();

		Livro livro = new Livro();
		livro.setCodigoAutor(autor.getCodigo());
		livro.setTitulo("Livro de teste");
		livro.setGenero(Genero.FANTASIA);
		livro.setDescricao("Descricao original");
		livro.setStatus(StatusLivro.RASCUNHO);
		if (livroBO.inserir(livro))
			System.out.println("Inserido com Sucesso");
		else
			System.out.println("Erro ao Inserir");
		System.out.println("Existe? " + livroBO.existe(livro));

		List<Livro> lista = livroBO.pesquisarTodos();
		System.out.println("Registros: " + antes + " -> " + lista.size());
		Livro ultimo = lista.get(lista.size() - 1);
		System.out.println(ultimo);

		ultimo.setDescricao("Descricao alterada pelo teste");
		livroBO.alterar(ultimo);
		System.out.println("Depois de alterar: " + livroBO.procurarPorCodigo(ultimo));

		if (livroBO.excluir(ultimo))
			System.out.println("Excluido com Sucesso");
		else
			System.out.println("Erro ao Excluir");
		System.out.println("Registros no fim: " + livroBO.pesquisarTodos().size());
		DadosDeTeste.limpar(autor);
	}
}
