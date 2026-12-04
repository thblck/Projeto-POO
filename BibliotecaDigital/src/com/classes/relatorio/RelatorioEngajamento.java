package com.classes.relatorio;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import com.classes.BO.EstatisticaBO;
import com.classes.DTO.Usuario;
import com.classes.Enums.TipoPostagem;
import com.classes.util.PaginaGoogleCharts;

public class RelatorioEngajamento {

	public static String gerar(int ano) {
		EstatisticaBO e = new EstatisticaBO();
		PaginaGoogleCharts pagina = new PaginaGoogleCharts("Relatorio de engajamento",
				"Rede social e uso do sistema em " + ano + " (gerado em " + LocalDate.now() + ")");
		pagina.addIndicador("Postagens", String.valueOf(e.totalPostagens()));
		pagina.addIndicador("Respostas", String.valueOf(e.totalRespostas()));
		pagina.addIndicador("Curtidas", String.valueOf(e.totalCurtidas()));
		pagina.addIndicador("Conexoes (seguir)", String.valueOf(e.totalSeguidores()));
		pagina.addIndicador("Comentarios em livros", String.valueOf(e.totalComentarios()));
		pagina.addIndicador("Horas de uso", String.valueOf(e.totalMinutosDeUso() / 60));

		pagina.addSecao("Feed");
		List<Object[]> tipos = new ArrayList<Object[]>();
		int[] porTipo = e.postagensPorTipo();
		for (TipoPostagem t : TipoPostagem.values()) {
			tipos.add(new Object[] { t.getRotulo(), porTipo[t.ordinal()] });
		}
		pagina.addGrafico("PieChart", "Postagens por tipo", new String[] { "Tipo", "Quantidade" }, tipos);
		pagina.addGrafico("LineChart", "Postagens, comentarios e curtidas por mes", new String[] { "Mes", "Postagens e respostas", "Comentarios em livros", "Curtidas" },
				PaginaGoogleCharts.serieMensal(e.postagensPorMes(ano), e.comentariosPorMes(ano), e.curtidasPorMes(ano)));

		pagina.addSecao("Pessoas");
		List<Object[]> seguidos = new ArrayList<Object[]>();
		for (Usuario u : e.usuariosMaisSeguidos(5)) {
			seguidos.add(new Object[] { u.getNome(), e.seguidoresDoUsuario(u.getCodigo()), e.curtidasDoUsuario(u.getCodigo()) });
		}
		pagina.addGrafico("BarChart", "Usuarios mais seguidos", new String[] { "Usuario", "Seguidores", "Curtidas recebidas" }, seguidos);
		List<Object[]> leitores = new ArrayList<Object[]>();
		for (Usuario u : e.leitoresMaisAtivos(5, ano)) {
			leitores.add(new Object[] { u.getNome(), com.classes.Fabrica.leituraBO().contarLivrosLidos(u.getCodigo(), ano, 0),
					com.classes.Fabrica.acessoBO().minutosDeUso(u.getCodigo(), ano, 0) });
		}
		pagina.addGrafico("Table", "Leitores mais ativos em " + ano, new String[] { "Leitor", "Livros concluidos", "Minutos de uso" }, leitores);
		String caminho = "relatorios/engajamento.html";
		pagina.salvar(caminho);
		return caminho;
	}
}
