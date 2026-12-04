package com.classes.main;

import com.classes.BO.CapituloBO;
import com.classes.DAO.MySQL.CapituloDAOMySQL;
import com.classes.DTO.Capitulo;
import com.classes.DTO.Livro;
import com.classes.DTO.Usuario;
import com.classes.util.DadosDeTeste;
import java.time.LocalDateTime;
import java.util.List;

// Teste de Capitulo: inserir, pesquisar, alterar, procurar por codigo e excluir
public class MainTesteCapitulo {
	public static void main(String[] args) {
		Usuario autor = DadosDeTeste.criarUsuario("autor");
		Livro l = DadosDeTeste.criarLivro(autor);
		CapituloDAOMySQL dao = new CapituloDAOMySQL();
		CapituloBO capituloBO = new CapituloBO(dao);
		int antes = capituloBO.pesquisarTodos().size();

		Capitulo capitulo = new Capitulo();
		capitulo.setCodigoLivro(l.getCodigo());
		capitulo.setNumero(1);
		capitulo.setTitulo("Capitulo de teste");
		capitulo.setTexto("Texto original");
		if (capituloBO.inserir(capitulo))
			System.out.println("Inserido com Sucesso");
		else
			System.out.println("Erro ao Inserir");
		System.out.println("Existe? " + capituloBO.existe(capitulo));

		List<Capitulo> lista = capituloBO.pesquisarTodos();
		System.out.println("Registros: " + antes + " -> " + lista.size());
		Capitulo ultimo = lista.get(lista.size() - 1);
		System.out.println(ultimo);

		ultimo.setTexto("Texto alterado pelo teste");
		capituloBO.alterar(ultimo);
		System.out.println("Depois de alterar: " + capituloBO.procurarPorCodigo(ultimo));

		if (capituloBO.excluir(ultimo))
			System.out.println("Excluido com Sucesso");
		else
			System.out.println("Erro ao Excluir");
		System.out.println("Registros no fim: " + capituloBO.pesquisarTodos().size());
		DadosDeTeste.limpar(autor);
	}
}
