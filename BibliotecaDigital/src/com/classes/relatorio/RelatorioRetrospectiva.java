package com.classes.relatorio;

import java.util.ArrayList;
import java.util.List;
import com.classes.BO.RetrospectivaBO;
import com.classes.DTO.Livro;
import com.classes.DTO.Retrospectiva;
import com.classes.DTO.Usuario;
import com.classes.Enums.Genero;
import com.classes.Fabrica;
import com.classes.util.Formatador;
import com.classes.util.PaginaGoogleCharts;

public class RelatorioRetrospectiva {

	public static String gerar(Retrospectiva r) {
		String periodo = r.getMes() == 0 ? String.valueOf(r.getAno()) : Formatador.MESES[r.getMes() - 1] + "/" + r.getAno();
		String nomeArquivo = r.getMes() == 0 ? r.getUsuario().getLogin() + "_" + r.getAno()
				: r.getUsuario().getLogin() + "_" + r.getAno() + "_" + (r.getMes() < 10 ? "0" : "") + r.getMes();
		PaginaGoogleCharts pagina = new PaginaGoogleCharts("Retrospectiva " + periodo + " - " + r.getUsuario().getNome(),
				"Seu resumo de leitura na Biblioteca Digital");

		pagina.addIndicador("Tempo no sistema", r.getMinutosDeUso() / 60 + " h " + r.getMinutosDeUso() % 60 + " min");
		pagina.addIndicador("Livros concluidos", String.valueOf(r.getLivrosLidos()));
		pagina.addIndicador("Livro mais lido", r.getLivroMaisLido() == null ? "-" : r.getLivroMaisLido().getTitulo());
		pagina.addIndicador("Genero preferido", r.getGeneroPreferido() == null ? "-" : r.getGeneroPreferido().getRotulo());
		pagina.addIndicador("Sua posicao", r.getPosicao() + "o de " + (r.getTotalOutrosLeitores() + 1));

		pagina.addSecao("Sua evolucao em " + r.getAno());
		pagina.addGrafico("ColumnChart", "Livros concluidos por mes", new String[] { "Mes", "Livros" },
				PaginaGoogleCharts.serieMensal(r.getLivrosPorMes()));
		pagina.addGrafico("ColumnChart", "Minutos de uso por mes", new String[] { "Mes", "Minutos" },
				PaginaGoogleCharts.serieMensal(r.getMinutosPorMes()));
		List<Object[]> generos = new ArrayList<Object[]>();
		for (Genero g : Genero.values()) {
			if (r.getSessoesPorGenero()[g.ordinal()] > 0) {
				generos.add(new Object[] { g.getRotulo(), r.getSessoesPorGenero()[g.ordinal()] });
			}
		}
		if (generos.size() > 0) {
			pagina.addGrafico("PieChart", "Sessoes de leitura por genero (" + periodo + ")", new String[] { "Genero", "Sessoes" }, generos);
		}

		pagina.addSecao("Comparacao com outros leitores (" + periodo + ")");
		List<Object[]> livros = new ArrayList<Object[]>();
		livros.add(new Object[] { "Livros concluidos", r.getLivrosLidos(), r.getMediaLivrosOutros() });
		pagina.addGrafico("ColumnChart", "Livros concluidos: voce x media", new String[] { "", "Voce", "Media dos leitores" }, livros);
		List<Object[]> minutos = new ArrayList<Object[]>();
		minutos.add(new Object[] { "Minutos de uso", r.getMinutosDeUso(), r.getMediaMinutosOutros() });
		pagina.addGrafico("ColumnChart", "Minutos de uso: voce x media", new String[] { "", "Voce", "Media dos leitores" }, minutos);

		pagina.addSecao("Recomendacoes para voce");
		List<Object[]> recomendados = new ArrayList<Object[]>();
		for (Livro l : r.getRecomendados()) {
			Usuario autor = Fabrica.usuarioBO().procurarPorCodigo(l.getCodigoAutor());
			recomendados.add(new Object[] { l.getTitulo(), autor.getNome(), l.getGenero().getRotulo(),
					Fabrica.avaliacaoBO().media(l.getCodigo()) });
		}
		pagina.addGrafico("Table", r.getCriterioRecomendacao(), new String[] { "Livro", "Autor", "Genero", "Nota media" }, recomendados);

		String caminho = "relatorios/retrospectiva_" + nomeArquivo + ".html";
		pagina.salvar(caminho);
		return caminho;
	}

	// Gera a retrospectiva anual e a do mes informado para todos os leitores
	public static List<String> gerarParaTodos(int ano, int mes) {
		List<String> arquivos = new ArrayList<String>();
		RetrospectivaBO bo = new RetrospectivaBO();
		for (Usuario u : Fabrica.usuarioBO().pesquisarTodos()) {
			if (!u.podeVerPainel()) {
				arquivos.add(gerar(bo.gerar(u, ano, 0)));
				arquivos.add(gerar(bo.gerar(u, ano, mes)));
			}
		}
		return arquivos;
	}
}
