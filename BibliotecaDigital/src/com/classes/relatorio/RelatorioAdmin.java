package com.classes.relatorio;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import com.classes.BO.EstatisticaBO;
import com.classes.DTO.Livro;
import com.classes.Enums.Genero;
import com.classes.util.PaginaGoogleCharts;

public class RelatorioAdmin {

	public static String gerar(int ano) {
		EstatisticaBO e = new EstatisticaBO();
		PaginaGoogleCharts pagina = new PaginaGoogleCharts("Painel administrativo",
				"Biblioteca Digital - dados de " + ano + " (gerado em " + LocalDate.now() + ")");

		pagina.addIndicador("Usuarios", String.valueOf(e.totalUsuarios()));
		pagina.addIndicador("Leitores", String.valueOf(e.totalLeitores()));
		pagina.addIndicador("Livros", String.valueOf(e.totalLivros()));
		pagina.addIndicador("Publicados", String.valueOf(e.totalPublicados()));
		pagina.addIndicador("Rascunhos", String.valueOf(e.totalRascunhos()));
		pagina.addIndicador("Capitulos", String.valueOf(e.totalCapitulos()));
		pagina.addIndicador("Avaliacoes", String.valueOf(e.totalAvaliacoes()));
		pagina.addIndicador("Nota media", String.format("%.2f", e.notaMedia()).replace(',', '.'));
		pagina.addIndicador("Postagens", String.valueOf(e.totalPostagens()));
		pagina.addIndicador("Respostas", String.valueOf(e.totalRespostas()));
		pagina.addIndicador("Comentarios", String.valueOf(e.totalComentarios()));
		pagina.addIndicador("Curtidas", String.valueOf(e.totalCurtidas()));
		pagina.addIndicador("Sessoes de leitura", String.valueOf(e.totalSessoesLeitura()));
		pagina.addIndicador("Livros concluidos", String.valueOf(e.totalLivrosConcluidos()));
		pagina.addIndicador("Horas de uso", String.valueOf(e.totalMinutosDeUso() / 60));

		pagina.addSecao("Desenvolvimento da biblioteca");
		int[] livrosMes = e.livrosPublicadosPorMes(ano);
		int[] usuariosMes = e.usuariosPorMes(ano);
		pagina.addGrafico("ColumnChart", "Livros publicados por mes", new String[] { "Mes", "Livros" },
				PaginaGoogleCharts.serieMensal(livrosMes));
		pagina.addGrafico("LineChart", "Crescimento acumulado em " + ano, new String[] { "Mes", "Usuarios", "Livros" },
				PaginaGoogleCharts.serieMensal(PaginaGoogleCharts.acumular(usuariosMes), PaginaGoogleCharts.acumular(livrosMes)));

		pagina.addSecao("Acervo e avaliacoes");
		List<Object[]> generos = new ArrayList<Object[]>();
		int[] porGenero = e.livrosPorGenero();
		for (Genero g : Genero.values()) {
			generos.add(new Object[] { g.getRotulo(), porGenero[g.ordinal()] });
		}
		pagina.addGrafico("PieChart", "Livros publicados por genero", new String[] { "Genero", "Livros" }, generos);
		List<Object[]> notas = new ArrayList<Object[]>();
		int[] distribuicao = e.distribuicaoDeNotas();
		for (int i = 0; i < 5; i++) {
			notas.add(new Object[] { (i + 1) + " estrela(s)", distribuicao[i] });
		}
		pagina.addGrafico("ColumnChart", "Distribuicao das notas", new String[] { "Nota", "Avaliacoes" }, notas);
		List<Object[]> top = new ArrayList<Object[]>();
		for (Livro l : e.livrosMelhorAvaliados(5, 2)) {
			top.add(new Object[] { l.getTitulo(), e.mediaDoLivro(l.getCodigo()), e.avaliacoesDoLivro(l.getCodigo()) });
		}
		pagina.addGrafico("Table", "Livros mais bem avaliados (minimo de 2 avaliacoes)",
				new String[] { "Livro", "Nota media", "Avaliacoes" }, top);

		pagina.addSecao("Engajamento");
		pagina.addGrafico("LineChart", "Interacoes por mes", new String[] { "Mes", "Postagens e respostas", "Comentarios em livros", "Curtidas" },
				PaginaGoogleCharts.serieMensal(e.postagensPorMes(ano), e.comentariosPorMes(ano), e.curtidasPorMes(ano)));
		pagina.addGrafico("ColumnChart", "Leitura e tempo de uso por mes", new String[] { "Mes", "Livros concluidos", "Horas de uso" },
				PaginaGoogleCharts.serieMensal(e.livrosConcluidosPorMes(ano), e.horasDeUsoPorMes(ano)));

		String caminho = "relatorios/admin.html";
		pagina.salvar(caminho);
		return caminho;
	}
}
