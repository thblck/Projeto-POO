package com.classes.view;

import java.time.LocalDateTime;
import java.util.List;
import com.classes.Fabrica;
import com.classes.DTO.Postagem;
import com.classes.DTO.Usuario;
import com.classes.Enums.TipoPostagem;

public class TelaFeed {

	public static void mostrar(Usuario usuario) {
		int opcao;
		do {
			System.out.println("\n--- Feed ---");
			System.out.println("1 - Ver tudo");
			System.out.println("2 - Ver quem eu sigo");
			System.out.println("3 - Postar");
			System.out.println("4 - Responder uma postagem");
			System.out.println("5 - Curtir / descurtir");
			System.out.println("6 - Excluir minha postagem");
			System.out.println("0 - Voltar");
			opcao = Teclado.lerInteiro("Opcao: ");
			switch (opcao) {
			case 1:
				listar(usuario, false);
				break;
			case 2:
				listar(usuario, true);
				break;
			case 3:
				postar(usuario);
				break;
			case 4:
				responder(usuario);
				break;
			case 5:
				curtir(usuario);
				break;
			case 6:
				excluir(usuario);
				break;
			default:
				break;
			}
		} while (opcao != 0);
	}

	private static void listar(Usuario usuario, boolean somenteSeguidos) {
		List<Postagem> raizes = Fabrica.postagemBO().pesquisarRaizes();
		// Percorre de tras para frente: as mais novas aparecem primeiro
		for (int i = raizes.size() - 1; i >= 0; i--) {
			Postagem p = raizes.get(i);
			if (somenteSeguidos && !Fabrica.seguidorBO().existe(seguidor(usuario, p))) {
				continue;
			}
			mostrarComRespostas(p, 0);
		}
	}

	private static com.classes.DTO.Seguidor seguidor(Usuario usuario, Postagem p) {
		com.classes.DTO.Seguidor s = new com.classes.DTO.Seguidor();
		s.setCodigoSeguidor(usuario.getCodigo());
		s.setCodigoSeguido(p.getCodigoUsuario());
		return s;
	}

	// Mostra a postagem e, recuando o texto, as respostas dela
	private static void mostrarComRespostas(Postagem p, int nivel) {
		String recuo = "";
		for (int i = 0; i < nivel; i++) {
			recuo = recuo + "     ";
		}
		Usuario autor = Fabrica.usuarioBO().procurarPorCodigo(p.getCodigoUsuario());
		System.out.println("\n" + recuo + "@" + autor.getLogin() + " " + p.exibir());
		System.out.println(recuo + "   Curtidas: " + Fabrica.curtidaBO().pesquisarPorPostagem(p.getCodigo()).size());
		for (Postagem resposta : Fabrica.postagemBO().pesquisarPorPai(p.getCodigo())) {
			mostrarComRespostas(resposta, nivel + 1);
		}
	}

	private static void postar(Usuario usuario) {
		Postagem postagem = new Postagem();
		postagem.setCodigoUsuario(usuario.getCodigo());
		if (Teclado.lerInteiro("1 - Informacao | 2 - Pergunta: ") == 2)
			postagem.setTipo(TipoPostagem.PERGUNTA);
		else
			postagem.setTipo(TipoPostagem.INFORMACAO);
		postagem.setTexto(Teclado.lerTexto("Texto: "));
		postagem.setDataHora(LocalDateTime.now());
		if (Fabrica.postagemBO().inserir(postagem))
			System.out.println("Postado!");
		else
			System.out.println("Erro: texto vazio.");
	}

	private static Postagem escolherPostagem() {
		int codigo = Teclado.lerInteiro("Codigo da postagem: ");
		Postagem p = Fabrica.postagemBO().procurarPorCodigo(codigo);
		if (p == null) {
			System.out.println("Postagem nao encontrada.");
		}
		return p;
	}

	private static void responder(Usuario usuario) {
		Postagem pai = escolherPostagem();
		if (pai == null) {
			return;
		}
		Postagem resposta = new Postagem();
		resposta.setCodigoUsuario(usuario.getCodigo());
		resposta.setCodigoPai(pai.getCodigo());
		resposta.setTipo(TipoPostagem.RESPOSTA);
		resposta.setTexto(Teclado.lerTexto("Resposta: "));
		resposta.setDataHora(LocalDateTime.now());
		if (Fabrica.postagemBO().inserir(resposta))
			System.out.println("Resposta enviada!");
		else
			System.out.println("Erro: resposta vazia.");
	}

	private static void curtir(Usuario usuario) {
		Postagem p = escolherPostagem();
		if (p == null) {
			return;
		}
		if (Fabrica.curtidaBO().alternar(usuario.getCodigo(), p.getCodigo()))
			System.out.println("Voce curtiu.");
		else
			System.out.println("Curtida removida.");
	}

	private static void excluir(Usuario usuario) {
		Postagem p = escolherPostagem();
		if (p == null) {
			return;
		}
		if (p.getCodigoUsuario() != usuario.getCodigo())
			System.out.println("Voce so pode excluir as suas postagens.");
		else if (Fabrica.postagemBO().excluir(p))
			System.out.println("Postagem excluida.");
	}
}
