package com.classes.BO;

import java.util.ArrayList;
import java.util.List;
import com.classes.Fabrica;
import com.classes.DTO.Acesso;
import com.classes.DTO.Avaliacao;
import com.classes.DTO.Capitulo;
import com.classes.DTO.Comentario;
import com.classes.DTO.Curtida;
import com.classes.DTO.Leitura;
import com.classes.DTO.Livro;
import com.classes.DTO.Postagem;
import com.classes.DTO.Seguidor;
import com.classes.DTO.Usuario;
import com.classes.Enums.Genero;
import com.classes.Enums.StatusLivro;
import com.classes.Enums.TipoPostagem;
import com.classes.util.Formatador;

// Numeros do painel administrativo e dos relatorios. Le cada tabela uma vez e calcula em memoria.
public class EstatisticaBO {

	private List<Usuario> usuarios = Fabrica.usuarioBO().pesquisarTodos();
	private List<Livro> livros = Fabrica.livroBO().pesquisarTodos();
	private List<Capitulo> capitulos = Fabrica.capituloBO().pesquisarTodos();
	private List<Leitura> leituras = Fabrica.leituraBO().pesquisarTodos();
	private List<Avaliacao> avaliacoes = Fabrica.avaliacaoBO().pesquisarTodos();
	private List<Postagem> postagens = Fabrica.postagemBO().pesquisarTodos();
	private List<Comentario> comentarios = Fabrica.comentarioBO().pesquisarTodos();
	private List<Curtida> curtidas = Fabrica.curtidaBO().pesquisarTodos();
	private List<Seguidor> seguidores = Fabrica.seguidorBO().pesquisarTodos();
	private List<Acesso> acessos = Fabrica.acessoBO().pesquisarTodos();

	// ---------- totais
	public int totalUsuarios() {
		return usuarios.size();
	}

	public int totalLeitores() {
		int total = 0;
		for (Usuario u : usuarios) {
			if (!u.podeVerPainel()) {
				total++;
			}
		}
		return total;
	}

	public int totalLivros() {
		return livros.size();
	}

	public int totalPublicados() {
		int total = 0;
		for (Livro l : livros) {
			if (l.getStatus() == StatusLivro.PUBLICADO) {
				total++;
			}
		}
		return total;
	}

	public int totalRascunhos() {
		return livros.size() - totalPublicados();
	}

	public int totalCapitulos() {
		return capitulos.size();
	}

	public int totalAvaliacoes() {
		return avaliacoes.size();
	}

	public float notaMedia() {
		if (avaliacoes.size() == 0) {
			return 0;
		}
		int soma = 0;
		for (Avaliacao a : avaliacoes) {
			soma += a.getNota();
		}
		return soma / (float) avaliacoes.size();
	}

	public int totalPostagens() {
		int total = 0;
		for (Postagem p : postagens) {
			if (p.getCodigoPai() == null) {
				total++;
			}
		}
		return total;
	}

	public int totalRespostas() {
		return postagens.size() - totalPostagens();
	}

	public int totalComentarios() {
		return comentarios.size();
	}

	public int totalCurtidas() {
		return curtidas.size();
	}

	public int totalSeguidores() {
		return seguidores.size();
	}

	public int totalSessoesLeitura() {
		return leituras.size();
	}

	public int totalLivrosConcluidos() {
		int total = 0;
		for (Leitura l : leituras) {
			if (l.getConcluiu() == 1) {
				total++;
			}
		}
		return total;
	}

	public long totalMinutosDeUso() {
		long total = 0;
		for (Acesso a : acessos) {
			total += java.time.Duration.between(a.getInicio(), a.getFim()).toMinutes();
		}
		return total;
	}

	// ---------- series por mes (vetor de 12 posicoes: indice 0 = janeiro)
	public int[] usuariosPorMes(int ano) {
		int[] v = new int[12];
		for (Usuario u : usuarios) {
			for (int m = 1; m <= 12; m++) {
				if (Formatador.noPeriodo(u.getDataCadastro(), ano, m)) {
					v[m - 1]++;
				}
			}
		}
		return v;
	}

	public int[] livrosPublicadosPorMes(int ano) {
		int[] v = new int[12];
		for (Livro l : livros) {
			for (int m = 1; m <= 12; m++) {
				if (Formatador.noPeriodo(l.getDataPublicacao(), ano, m)) {
					v[m - 1]++;
				}
			}
		}
		return v;
	}

	public int[] livrosConcluidosPorMes(int ano) {
		int[] v = new int[12];
		for (Leitura l : leituras) {
			for (int m = 1; m <= 12; m++) {
				if (l.getConcluiu() == 1 && Formatador.noPeriodo(l.getFim(), ano, m)) {
					v[m - 1]++;
				}
			}
		}
		return v;
	}

	public int[] postagensPorMes(int ano) {
		int[] v = new int[12];
		for (Postagem p : postagens) {
			for (int m = 1; m <= 12; m++) {
				if (Formatador.noPeriodo(p.getDataHora(), ano, m)) {
					v[m - 1]++;
				}
			}
		}
		return v;
	}

	public int[] comentariosPorMes(int ano) {
		int[] v = new int[12];
		for (Comentario c : comentarios) {
			for (int m = 1; m <= 12; m++) {
				if (Formatador.noPeriodo(c.getDataHora(), ano, m)) {
					v[m - 1]++;
				}
			}
		}
		return v;
	}

	public int[] curtidasPorMes(int ano) {
		int[] v = new int[12];
		for (Curtida c : curtidas) {
			for (int m = 1; m <= 12; m++) {
				if (Formatador.noPeriodo(c.getDataHora(), ano, m)) {
					v[m - 1]++;
				}
			}
		}
		return v;
	}

	public int[] horasDeUsoPorMes(int ano) {
		int[] v = new int[12];
		for (Acesso a : acessos) {
			for (int m = 1; m <= 12; m++) {
				if (Formatador.noPeriodo(a.getInicio(), ano, m)) {
					v[m - 1] += (int) java.time.Duration.between(a.getInicio(), a.getFim()).toMinutes();
				}
			}
		}
		for (int i = 0; i < 12; i++) {
			v[i] = v[i] / 60;
		}
		return v;
	}

	// ---------- distribuicoes
	public int[] livrosPorGenero() {
		int[] v = new int[Genero.values().length];
		for (Livro l : livros) {
			if (l.getStatus() == StatusLivro.PUBLICADO) {
				v[l.getGenero().ordinal()]++;
			}
		}
		return v;
	}

	public int[] sessoesPorGenero() {
		int[] v = new int[Genero.values().length];
		for (Leitura l : leituras) {
			v[livro(l.getCodigoLivro()).getGenero().ordinal()]++;
		}
		return v;
	}

	// indice 0 = quantidade de notas 1, ..., indice 4 = quantidade de notas 5
	public int[] distribuicaoDeNotas() {
		int[] v = new int[5];
		for (Avaliacao a : avaliacoes) {
			v[a.getNota() - 1]++;
		}
		return v;
	}

	public int[] postagensPorTipo() {
		int[] v = new int[TipoPostagem.values().length];
		for (Postagem p : postagens) {
			v[p.getTipo().ordinal()]++;
		}
		return v;
	}

	// ---------- rankings
	public Livro livro(int codigo) {
		for (Livro l : livros) {
			if (l.getCodigo() == codigo) {
				return l;
			}
		}
		return null;
	}

	public Usuario usuario(int codigo) {
		for (Usuario u : usuarios) {
			if (u.getCodigo() == codigo) {
				return u;
			}
		}
		return null;
	}

	public int avaliacoesDoLivro(int codigoLivro) {
		int total = 0;
		for (Avaliacao a : avaliacoes) {
			if (a.getCodigoLivro() == codigoLivro) {
				total++;
			}
		}
		return total;
	}

	public float mediaDoLivro(int codigoLivro) {
		int soma = 0;
		int total = 0;
		for (Avaliacao a : avaliacoes) {
			if (a.getCodigoLivro() == codigoLivro) {
				soma += a.getNota();
				total++;
			}
		}
		if (total == 0) {
			return 0;
		}
		return soma / (float) total;
	}

	public int sessoesDoLivro(int codigoLivro) {
		int total = 0;
		for (Leitura l : leituras) {
			if (l.getCodigoLivro() == codigoLivro) {
				total++;
			}
		}
		return total;
	}

	public int comentariosDoLivro(int codigoLivro) {
		int total = 0;
		for (Comentario c : comentarios) {
			if (c.getCodigoLivro() == codigoLivro) {
				total++;
			}
		}
		return total;
	}

	public int seguidoresDoUsuario(int codigoUsuario) {
		int total = 0;
		for (Seguidor s : seguidores) {
			if (s.getCodigoSeguido() == codigoUsuario) {
				total++;
			}
		}
		return total;
	}

	public int curtidasDoUsuario(int codigoUsuario) {
		int total = 0;
		for (Postagem p : postagens) {
			if (p.getCodigoUsuario() == codigoUsuario) {
				for (Curtida c : curtidas) {
					if (c.getCodigoPostagem() == p.getCodigo()) {
						total++;
					}
				}
			}
		}
		return total;
	}

	public List<Livro> livrosPublicados() {
		List<Livro> lista = new ArrayList<Livro>();
		for (Livro l : livros) {
			if (l.getStatus() == StatusLivro.PUBLICADO) {
				lista.add(l);
			}
		}
		return lista;
	}

	// Escolhe os n maiores valores (selecao repetida do maior) e devolve as posicoes
	private List<Integer> maiores(double[] valores, int n) {
		List<Integer> escolhidos = new ArrayList<Integer>();
		for (int i = 0; i < n && i < valores.length; i++) {
			int melhor = -1;
			for (int j = 0; j < valores.length; j++) {
				if (!escolhidos.contains(j) && (melhor == -1 || valores[j] > valores[melhor])) {
					melhor = j;
				}
			}
			escolhidos.add(melhor);
		}
		return escolhidos;
	}

	// Melhores notas medias (so entram livros com pelo menos minimo avaliacoes)
	public List<Livro> livrosMelhorAvaliados(int n, int minimo) {
		List<Livro> publicados = livrosPublicados();
		double[] notas = new double[publicados.size()];
		for (int i = 0; i < notas.length; i++) {
			int codigo = publicados.get(i).getCodigo();
			notas[i] = avaliacoesDoLivro(codigo) >= minimo ? mediaDoLivro(codigo) : -1;
		}
		List<Livro> lista = new ArrayList<Livro>();
		for (int i : maiores(notas, n)) {
			if (notas[i] >= 0) {
				lista.add(publicados.get(i));
			}
		}
		return lista;
	}

	public List<Livro> livrosMaisLidos(int n) {
		List<Livro> publicados = livrosPublicados();
		double[] sessoes = new double[publicados.size()];
		for (int i = 0; i < sessoes.length; i++) {
			sessoes[i] = sessoesDoLivro(publicados.get(i).getCodigo());
		}
		List<Livro> lista = new ArrayList<Livro>();
		for (int i : maiores(sessoes, n)) {
			lista.add(publicados.get(i));
		}
		return lista;
	}

	public List<Usuario> usuariosMaisSeguidos(int n) {
		double[] valores = new double[usuarios.size()];
		for (int i = 0; i < valores.length; i++) {
			valores[i] = seguidoresDoUsuario(usuarios.get(i).getCodigo());
		}
		List<Usuario> lista = new ArrayList<Usuario>();
		for (int i : maiores(valores, n)) {
			lista.add(usuarios.get(i));
		}
		return lista;
	}

	public List<Usuario> leitoresMaisAtivos(int n, int ano) {
		List<Usuario> leitores = new ArrayList<Usuario>();
		for (Usuario u : usuarios) {
			if (!u.podeVerPainel()) {
				leitores.add(u);
			}
		}
		double[] valores = new double[leitores.size()];
		for (int i = 0; i < valores.length; i++) {
			valores[i] = Fabrica.leituraBO().contarLivrosLidos(leitores.get(i).getCodigo(), ano, 0);
		}
		List<Usuario> lista = new ArrayList<Usuario>();
		for (int i : maiores(valores, n)) {
			lista.add(leitores.get(i));
		}
		return lista;
	}
}
