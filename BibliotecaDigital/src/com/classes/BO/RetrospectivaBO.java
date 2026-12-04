package com.classes.BO;

import java.util.ArrayList;
import java.util.List;
import com.classes.Fabrica;
import com.classes.DTO.Acesso;
import com.classes.DTO.Leitura;
import com.classes.DTO.Livro;
import com.classes.DTO.Retrospectiva;
import com.classes.DTO.Usuario;
import com.classes.Enums.Genero;
import com.classes.util.Formatador;

// Calcula a retrospectiva mensal (mes de 1 a 12) ou anual (mes = 0) de um usuario
public class RetrospectivaBO {

	public static final int MAXIMO_RECOMENDACOES = 3;

	public Retrospectiva gerar(Usuario usuario, int ano, int mes) {
		LeituraBO leituraBO = Fabrica.leituraBO();
		AcessoBO acessoBO = Fabrica.acessoBO();
		LivroBO livroBO = Fabrica.livroBO();
		Retrospectiva r = new Retrospectiva();
		r.setUsuario(usuario);
		r.setAno(ano);
		r.setMes(mes);
		r.setMinutosDeUso(acessoBO.minutosDeUso(usuario.getCodigo(), ano, mes));
		r.setLivrosLidos(leituraBO.contarLivrosLidos(usuario.getCodigo(), ano, mes));

		// Graficos de linha do tempo: sempre os 12 meses do ano
		int[] minutosPorMes = new int[12];
		for (Acesso a : acessoBO.pesquisarPorUsuario(usuario.getCodigo())) {
			for (int m = 1; m <= 12; m++) {
				if (Formatador.noPeriodo(a.getInicio(), ano, m)) {
					minutosPorMes[m - 1] += (int) java.time.Duration.between(a.getInicio(), a.getFim()).toMinutes();
				}
			}
		}
		int[] livrosPorMes = new int[12];
		for (int m = 1; m <= 12; m++) {
			livrosPorMes[m - 1] = leituraBO.contarLivrosLidos(usuario.getCodigo(), ano, m);
		}
		r.setMinutosPorMes(minutosPorMes);
		r.setLivrosPorMes(livrosPorMes);

		// Livro mais lido = livro com mais sessoes de leitura no periodo
		List<Leitura> leituras = leituraBO.pesquisarPorUsuario(usuario.getCodigo());
		List<Livro> todos = livroBO.pesquisarTodos();
		int[] sessoesPorGenero = new int[Genero.values().length];
		int maior = 0;
		Livro maisLido = null;
		for (Livro livro : todos) {
			int sessoes = 0;
			for (Leitura l : leituras) {
				if (l.getCodigoLivro() == livro.getCodigo() && Formatador.noPeriodo(l.getInicio(), ano, mes)) {
					sessoes++;
				}
			}
			sessoesPorGenero[livro.getGenero().ordinal()] += sessoes;
			if (sessoes > maior) {
				maior = sessoes;
				maisLido = livro;
			}
		}
		r.setLivroMaisLido(maisLido);
		r.setSessoesDoMaisLido(maior);
		r.setSessoesPorGenero(sessoesPorGenero);

		// Genero preferido: o do periodo; se nao leu nada no periodo, o de todas as leituras
		int[] base = sessoesPorGenero;
		if (maior == 0) {
			base = new int[Genero.values().length];
			for (Leitura l : leituras) {
				base[livroBO.procurarPorCodigo(l.getCodigoLivro()).getGenero().ordinal()]++;
			}
		}
		Genero preferido = null;
		int topo = 0;
		for (Genero g : Genero.values()) {
			if (base[g.ordinal()] > topo) {
				topo = base[g.ordinal()];
				preferido = g;
			}
		}
		r.setGeneroPreferido(preferido);

		comparar(r, usuario, ano, mes);
		recomendar(r, usuario, leituras, todos, preferido);
		return r;
	}

	// Comparacao com os demais leitores (administradores ficam de fora)
	private void comparar(Retrospectiva r, Usuario usuario, int ano, int mes) {
		int outros = 0;
		int superados = 0;
		int somaLidos = 0;
		long somaMinutos = 0;
		int acima = 0;
		for (Usuario u : Fabrica.usuarioBO().pesquisarTodos()) {
			if (u.getCodigo() == usuario.getCodigo() || u.podeVerPainel()) {
				continue;
			}
			int lidos = Fabrica.leituraBO().contarLivrosLidos(u.getCodigo(), ano, mes);
			somaLidos += lidos;
			somaMinutos += Fabrica.acessoBO().minutosDeUso(u.getCodigo(), ano, mes);
			outros++;
			if (r.getLivrosLidos() > lidos) {
				superados++;
			}
			if (lidos > r.getLivrosLidos()) {
				acima++;
			}
		}
		r.setTotalOutrosLeitores(outros);
		r.setLeitoresSuperados(superados);
		r.setPosicao(acima + 1);
		if (outros > 0) {
			r.setMediaLivrosOutros(somaLidos / (float) outros);
			r.setMediaMinutosOutros(somaMinutos / (float) outros);
		}
	}

	// Livros ainda nao abertos pelo usuario: primeiro os do genero preferido, depois as melhores notas
	private void recomendar(Retrospectiva r, Usuario usuario, List<Leitura> leituras, List<Livro> todos, Genero preferido) {
		List<Integer> abertos = new ArrayList<Integer>();
		for (Leitura l : leituras) {
			abertos.add(l.getCodigoLivro());
		}
		AvaliacaoBO avaliacaoBO = Fabrica.avaliacaoBO();
		List<Livro> candidatos = new ArrayList<Livro>();
		for (Livro livro : Fabrica.livroBO().pesquisarPublicados()) {
			if (!abertos.contains(livro.getCodigo()) && livro.getCodigoAutor() != usuario.getCodigo()) {
				candidatos.add(livro);
			}
		}
		if (preferido == null)
			r.setCriterioRecomendacao("Livros com as melhores notas que voce ainda nao leu");
		else
			r.setCriterioRecomendacao("Baseado no seu genero preferido (" + preferido.getRotulo() + ") e nas melhores notas");
		for (int i = 0; i < MAXIMO_RECOMENDACOES && candidatos.size() > 0; i++) {
			Livro melhor = candidatos.get(0);
			float melhorPontos = -1;
			for (Livro livro : candidatos) {
				float pontos = avaliacaoBO.media(livro.getCodigo());
				if (livro.getGenero() == preferido) {
					pontos += 10;
				}
				if (pontos > melhorPontos) {
					melhorPontos = pontos;
					melhor = livro;
				}
			}
			r.getRecomendados().add(melhor);
			candidatos.remove(melhor);
		}
	}
}
