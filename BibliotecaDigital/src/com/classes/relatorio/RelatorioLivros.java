package com.classes.relatorio;

import java.util.ArrayList;
import java.util.List;
import com.classes.BO.EstatisticaBO;
import com.classes.DTO.Livro;
import com.classes.DTO.Usuario;
import com.classes.Fabrica;
import com.classes.util.Formatador;
import com.classes.util.PaginaGoogleCharts;

public class RelatorioLivros {

	public static String gerar() {
		EstatisticaBO e = new EstatisticaBO();
		PaginaGoogleCharts pagina = new PaginaGoogleCharts("Relatorio de livros",
				"Avaliacoes, leituras e comentarios de cada livro publicado");

		List<Object[]> tabela = new ArrayList<Object[]>();
		List<Object[]> notas = new ArrayList<Object[]>();
		List<Object[]> leituras = new ArrayList<Object[]>();
		for (Livro l : e.livrosPublicados()) {
			Usuario autor = e.usuario(l.getCodigoAutor());
			int capitulos = Fabrica.capituloBO().pesquisarPorLivro(l.getCodigo()).size();
			float media = e.mediaDoLivro(l.getCodigo());
			tabela.add(new Object[] { l.getTitulo(), autor.getNome(), l.getGenero().getRotulo(),
					Formatador.data(l.getDataPublicacao()), capitulos, e.avaliacoesDoLivro(l.getCodigo()), media,
					e.comentariosDoLivro(l.getCodigo()), e.sessoesDoLivro(l.getCodigo()) });
			notas.add(new Object[] { l.getTitulo(), media });
			leituras.add(new Object[] { l.getTitulo(), e.sessoesDoLivro(l.getCodigo()), e.comentariosDoLivro(l.getCodigo()) });
		}
		pagina.addIndicador("Livros publicados", String.valueOf(e.totalPublicados()));
		pagina.addIndicador("Capitulos", String.valueOf(e.totalCapitulos()));
		pagina.addIndicador("Sessoes de leitura", String.valueOf(e.totalSessoesLeitura()));

		pagina.addSecao("Graficos");
		pagina.addGrafico("BarChart", "Nota media por livro", new String[] { "Livro", "Nota media" }, notas);
		pagina.addGrafico("BarChart", "Sessoes de leitura e comentarios por livro",
				new String[] { "Livro", "Sessoes de leitura", "Comentarios" }, leituras);
		pagina.addSecao("Relatorio");
		pagina.addGrafico("Table", "Todos os livros publicados",
				new String[] { "Livro", "Autor", "Genero", "Publicado em", "Capitulos", "Avaliacoes", "Nota media", "Comentarios", "Sessoes" },
				tabela);
		String caminho = "relatorios/livros.html";
		pagina.salvar(caminho);
		return caminho;
	}
}
