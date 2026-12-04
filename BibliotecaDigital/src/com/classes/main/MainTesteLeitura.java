package com.classes.main;

import com.classes.BO.LeituraBO;
import com.classes.DAO.MySQL.LeituraDAOMySQL;
import com.classes.DTO.Leitura;
import com.classes.DTO.Livro;
import com.classes.DTO.Usuario;
import com.classes.util.DadosDeTeste;
import java.time.LocalDateTime;
import java.util.List;

// Teste de Leitura: inserir, pesquisar, alterar, procurar por codigo e excluir
public class MainTesteLeitura {
	public static void main(String[] args) {
		Usuario autor = DadosDeTeste.criarUsuario("autor");
		Livro l = DadosDeTeste.criarLivro(autor);
		LeituraDAOMySQL dao = new LeituraDAOMySQL();
		LeituraBO leituraBO = new LeituraBO(dao);
		int antes = leituraBO.pesquisarTodos().size();

		Leitura leitura = new Leitura();
		leitura.setCodigoUsuario(autor.getCodigo());
		leitura.setCodigoLivro(l.getCodigo());
		leitura.setInicio(LocalDateTime.now().minusMinutes(30));
		leitura.setFim(LocalDateTime.now());
		leitura.setUltimoCapitulo(1);
		leitura.setConcluiu(0);
		if (leituraBO.inserir(leitura))
			System.out.println("Inserido com Sucesso");
		else
			System.out.println("Erro ao Inserir");

		List<Leitura> lista = leituraBO.pesquisarTodos();
		System.out.println("Registros: " + antes + " -> " + lista.size());
		Leitura ultimo = lista.get(lista.size() - 1);
		System.out.println(ultimo);

		ultimo.setConcluiu(1);
		leituraBO.alterar(ultimo);
		System.out.println("Depois de alterar: " + leituraBO.procurarPorCodigo(ultimo));

		if (leituraBO.excluir(ultimo))
			System.out.println("Excluido com Sucesso");
		else
			System.out.println("Erro ao Excluir");
		System.out.println("Registros no fim: " + leituraBO.pesquisarTodos().size());
		DadosDeTeste.limpar(autor);
	}
}
