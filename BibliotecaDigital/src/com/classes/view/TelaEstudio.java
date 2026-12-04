package com.classes.view;

import java.util.List;
import com.classes.api.LivroExterno;
import com.classes.api.OpenLibrary;
import com.classes.Fabrica;
import com.classes.BO.CapituloBO;
import com.classes.BO.LivroBO;
import com.classes.DTO.Capitulo;
import com.classes.DTO.Livro;
import com.classes.DTO.Usuario;
import com.classes.Enums.Genero;
import com.classes.Enums.StatusLivro;

public class TelaEstudio {

	public static void mostrar(Usuario usuario) {
		int opcao;
		do {
			System.out.println("\n--- Estudio do autor ---");
			System.out.println("1 - Novo livro");
			System.out.println("2 - Meus livros");
			System.out.println("0 - Voltar");
			opcao = Teclado.lerInteiro("Opcao: ");
			if (opcao == 1) {
				novoLivro(usuario);
			} else if (opcao == 2) {
				meusLivros(usuario);
			}
		} while (opcao != 0);
	}
	
	private static void novoLivro(Usuario usuario) {
		Livro livro = new Livro();
		livro.setCodigoAutor(usuario.getCodigo());
		LivroExterno sugestao = buscarNaOpenLibrary();
		if (sugestao != null) {
			livro.setTitulo(sugestao.getTitulo());
			System.out.println("Titulo: " + sugestao.getTitulo());
		} else {
			livro.setTitulo(Teclado.lerTexto("Titulo: "));
		}
		livro.setGenero(escolherGenero());
		livro.setDescricao(Teclado.lerTexto("Descricao: "));
		livro.setStatus(StatusLivro.RASCUNHO);
		if (Fabrica.livroBO().inserir(livro))
			System.out.println("Rascunho criado! Abra em 'Meus livros' para escrever.");
		else
			System.out.println("Erro: titulo vazio ou voce ja tem um livro com esse titulo.");
	}
	
	// Usa a API publica Open Library para sugerir o titulo de um livro (opcional)
	private static LivroExterno buscarNaOpenLibrary() {
		String resposta = Teclado.lerTexto("Buscar o titulo na Open Library? (s/n): ");
		if (!resposta.equalsIgnoreCase("s")) {
			return null;
		}
		List<LivroExterno> livros = OpenLibrary.buscar(Teclado.lerTexto("Titulo ou autor: "), 5);
		if (livros.isEmpty()) {
			System.out.println("Nada encontrado (ou sem internet). Digite o titulo manualmente.");
			return null;
		}
		for (int i = 0; i < livros.size(); i++) {
			System.out.println((i + 1) + " - " + livros.get(i));
		}
		int opcao = Teclado.lerInteiro("Escolha (0 para digitar manualmente): ");
		if (opcao < 1 || opcao > livros.size()) {
			return null;
		}
		return livros.get(opcao - 1);
	}
	
	private static Genero escolherGenero() {
		Genero[] generos = Genero.values();
		for (Genero g : generos) {
			System.out.println((g.ordinal() + 1) + " - " + g.getRotulo());
		}
		int opcao;
		do {
			opcao = Teclado.lerInteiro("Genero: ");
		} while (opcao < 1 || opcao > generos.length);
		return generos[opcao - 1];
	}

	private static void meusLivros(Usuario usuario) {
		List<Livro> livros = Fabrica.livroBO().pesquisarPorAutor(usuario.getCodigo());
		for (Livro livro : livros) {
			System.out.println(livro.exibir());
		}
		int codigo = Teclado.lerInteiro("Codigo do livro (0 volta): ");
		for (Livro livro : livros) {
			if (livro.getCodigo() == codigo) {
				editar(livro);
			}
		}
	}

	private static void editar(Livro livro) {
		LivroBO livroBO = Fabrica.livroBO();
		CapituloBO capituloBO = Fabrica.capituloBO();
		int opcao;
		do {
			System.out.println("\n" + livro.exibir());
			for (Capitulo c : capituloBO.pesquisarPorLivro(livro.getCodigo())) {
				System.out.println("  (codigo " + c.getCodigo() + ") " + c.exibir());
			}
			System.out.println("1 - Escrever capitulo");
			System.out.println("2 - Reescrever capitulo");
			System.out.println("3 - Alterar titulo, genero e descricao");
			System.out.println("4 - Publicar");
			System.out.println("5 - Excluir livro");
			System.out.println("0 - Voltar");
			opcao = Teclado.lerInteiro("Opcao: ");
			switch (opcao) {
			case 1:
				Capitulo novo = new Capitulo();
				novo.setCodigoLivro(livro.getCodigo());
				novo.setNumero(capituloBO.proximoNumero(livro.getCodigo()));
				novo.setTitulo(Teclado.lerTexto("Titulo do capitulo: "));
				novo.setTexto(Teclado.lerVariasLinhas("Texto"));
				if (capituloBO.inserir(novo))
					System.out.println("Capitulo salvo!");
				break;
			case 2:
				int codigo = Teclado.lerInteiro("Codigo do capitulo: ");
				Capitulo capitulo = capituloBO.procurarPorCodigo(codigo);
				if (capitulo == null || capitulo.getCodigoLivro() != livro.getCodigo()) {
					System.out.println("Capitulo nao encontrado neste livro.");
				} else {
					capitulo.setTitulo(Teclado.lerTexto("Novo titulo: "));
					capitulo.setTexto(Teclado.lerVariasLinhas("Novo texto"));
					if (capituloBO.alterar(capitulo))
						System.out.println("Capitulo alterado!");
				}
				break;
			case 3:
				livro.setTitulo(Teclado.lerTexto("Titulo: "));
				livro.setGenero(escolherGenero());
				livro.setDescricao(Teclado.lerTexto("Descricao: "));
				if (livroBO.alterar(livro))
					System.out.println("Livro alterado!");
				break;
			case 4:
				if (livro.getStatus() == StatusLivro.PUBLICADO)
					System.out.println("Este livro ja esta publicado.");
				else if (livroBO.publicar(livro))
					System.out.println("Livro publicado!");
				else
					System.out.println("Escreva pelo menos um capitulo antes de publicar.");
				break;
			case 5:
				if (Teclado.lerInteiro("Digite 1 para confirmar a exclusao: ") == 1 && livroBO.excluir(livro)) {
					System.out.println("Livro excluido.");
					opcao = 0;
				}
				break;
			default:
				break;
			}
		} while (opcao != 0);
	}
}
