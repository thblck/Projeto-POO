package com.classes.view;

import java.time.LocalDateTime;
import java.util.List;
import com.classes.Fabrica;
import com.classes.BO.AvaliacaoBO;
import com.classes.BO.CapituloBO;
import com.classes.BO.LeituraBO;
import com.classes.DTO.Avaliacao;
import com.classes.DTO.Capitulo;
import com.classes.DTO.Comentario;
import com.classes.DTO.Leitura;
import com.classes.DTO.Livro;
import com.classes.DTO.Usuario;

public class TelaBiblioteca {

	public static void mostrar(Usuario usuario) {
		List<Livro> livros = Fabrica.livroBO().pesquisarPublicados();
		System.out.println("\n--- Biblioteca ---");
		if (livros.size() == 0) {
			System.out.println("Ainda nao ha livros publicados.");
			return;
		}
		for (Livro livro : livros) {
			System.out.println(livro.exibir() + " | media " + Fabrica.avaliacaoBO().media(livro.getCodigo()));
		}
		int codigo = Teclado.lerInteiro("Codigo do livro (0 volta): ");
		for (Livro livro : livros) {
			if (livro.getCodigo() == codigo) {
				abrirLivro(usuario, livro);
			}
		}
	}

	private static void abrirLivro(Usuario usuario, Livro livro) {
		int opcao;
		do {
			Usuario autor = Fabrica.usuarioBO().procurarPorCodigo(livro.getCodigoAutor());
			System.out.println("\n--- " + livro.getTitulo() + " ---");
			System.out.println("Autor: " + autor.getNome() + " | Genero: " + livro.getGenero().getRotulo());
			System.out.println(livro.getDescricao());
			System.out.println("1 - Ler");
			System.out.println("2 - Avaliar");
			System.out.println("3 - Comentar");
			System.out.println("4 - Ver avaliacoes e comentarios");
			System.out.println("0 - Voltar");
			opcao = Teclado.lerInteiro("Opcao: ");
			switch (opcao) {
			case 1:
				ler(usuario, livro);
				break;
			case 2:
				avaliar(usuario, livro);
				break;
			case 3:
				comentar(usuario, livro);
				break;
			case 4:
				verOpinioes(livro);
				break;
			default:
				break;
			}
		} while (opcao != 0);
	}

	private static void ler(Usuario usuario, Livro livro) {
		CapituloBO capituloBO = Fabrica.capituloBO();
		livro.setCapitulos(capituloBO.pesquisarPorLivro(livro.getCodigo()));
		if (livro.getCapitulos().size() == 0) {
			System.out.println("Este livro nao tem capitulos.");
			return;
		}
		LeituraBO leituraBO = Fabrica.leituraBO();
		int continuar = leituraBO.capituloParaContinuar(usuario.getCodigo(), livro.getCodigo());
		LocalDateTime inicio = LocalDateTime.now();
		int ultimo = continuar;
		int concluiu = 1;
		for (Capitulo capitulo : livro.getCapitulos()) {
			if (capitulo.getNumero() < continuar) {
				continue;
			}
			ultimo = capitulo.getNumero();
			System.out.println("\n" + capitulo.exibir());
			System.out.println(capitulo.getTexto());
			if (Teclado.lerInteiro("1 - Avancar | 0 - Parar: ") != 1) {
				concluiu = 0;
				break;
			}
		}
		Leitura leitura = new Leitura();
		leitura.setCodigoUsuario(usuario.getCodigo());
		leitura.setCodigoLivro(livro.getCodigo());
		leitura.setInicio(inicio);
		leitura.setFim(LocalDateTime.now());
		leitura.setUltimoCapitulo(ultimo);
		leitura.setConcluiu(concluiu);
		leituraBO.inserir(leitura);
		if (concluiu == 1)
			System.out.println("Voce terminou o livro!");
		else
			System.out.println("Progresso salvo no capitulo " + ultimo + ".");
	}

	private static void avaliar(Usuario usuario, Livro livro) {
		Avaliacao avaliacao = new Avaliacao();
		avaliacao.setCodigoUsuario(usuario.getCodigo());
		avaliacao.setCodigoLivro(livro.getCodigo());
		avaliacao.setNota(Teclado.lerInteiro("Nota (1 a 5): "));
		avaliacao.setResenha(Teclado.lerTexto("Resenha: "));
		avaliacao.setDataHora(LocalDateTime.now());
		AvaliacaoBO avaliacaoBO = Fabrica.avaliacaoBO();
		if (avaliacaoBO.inserir(avaliacao))
			System.out.println("Avaliacao registrada!");
		else
			System.out.println("Erro: a nota deve ser de 1 a 5.");
	}

	private static void comentar(Usuario usuario, Livro livro) {
		Comentario comentario = new Comentario();
		comentario.setCodigoUsuario(usuario.getCodigo());
		comentario.setCodigoLivro(livro.getCodigo());
		comentario.setTexto(Teclado.lerTexto("Comentario: "));
		comentario.setDataHora(LocalDateTime.now());
		if (Fabrica.comentarioBO().inserir(comentario))
			System.out.println("Comentario publicado!");
		else
			System.out.println("Erro: comentario vazio.");
	}

	private static void verOpinioes(Livro livro) {
		System.out.println("\nAvaliacoes:");
		for (Avaliacao a : Fabrica.avaliacaoBO().pesquisarPorLivro(livro.getCodigo())) {
			System.out.println(Fabrica.usuarioBO().procurarPorCodigo(a.getCodigoUsuario()).getNome() + " - " + a.exibir());
		}
		System.out.println("Comentarios:");
		for (Comentario c : Fabrica.comentarioBO().pesquisarPorLivro(livro.getCodigo())) {
			System.out.println(Fabrica.usuarioBO().procurarPorCodigo(c.getCodigoUsuario()).getNome() + ": " + c.exibir());
		}
	}
}
