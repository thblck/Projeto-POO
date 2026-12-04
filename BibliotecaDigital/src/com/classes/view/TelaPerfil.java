package com.classes.view;

import java.time.LocalDate;
import com.classes.Fabrica;
import com.classes.DTO.Livro;
import com.classes.DTO.Usuario;
import com.classes.util.Formatador;

public class TelaPerfil {

	public static void mostrar(Usuario usuario) {
		int opcao;
		do {
			System.out.println("\n--- Perfis ---");
			System.out.println("1 - Meu perfil");
			System.out.println("2 - Editar meu perfil");
			System.out.println("3 - Listar usuarios");
			System.out.println("4 - Ver perfil e seguir / deixar de seguir");
			System.out.println("0 - Voltar");
			opcao = Teclado.lerInteiro("Opcao: ");
			switch (opcao) {
			case 1:
				exibirPerfil(usuario);
				break;
			case 2:
				editar(usuario);
				break;
			case 3:
				for (Usuario u : Fabrica.usuarioBO().pesquisarTodos()) {
					System.out.println(u);
				}
				break;
			case 4:
				visitar(usuario);
				break;
			default:
				break;
			}
		} while (opcao != 0);
	}

	private static void exibirPerfil(Usuario u) {
		int ano = LocalDate.now().getYear();
		System.out.println("\n" + u + " - membro desde " + Formatador.data(u.getDataCadastro()));
		System.out.println(u.getBio());
		System.out.println("Seguidores: " + Fabrica.seguidorBO().contarSeguidores(u.getCodigo())
				+ " | Seguindo: " + Fabrica.seguidorBO().contarSeguindo(u.getCodigo()));
		System.out.println("Livros lidos em " + ano + ": " + Fabrica.leituraBO().contarLivrosLidos(u.getCodigo(), ano, 0));
		System.out.println("Livros publicados:");
		for (Livro livro : Fabrica.livroBO().pesquisarPorAutor(u.getCodigo())) {
			if (livro.getStatus() == com.classes.Enums.StatusLivro.PUBLICADO) {
				System.out.println("  " + livro.getTitulo());
			}
		}
	}

	private static void editar(Usuario usuario) {
		usuario.setNome(Teclado.lerTexto("Nome: "));
		usuario.setBio(Teclado.lerTexto("Fale sobre voce: "));
		usuario.setSenha(Teclado.lerTexto("Senha: "));
		if (Fabrica.usuarioBO().alterar(usuario))
			System.out.println("Perfil atualizado!");
	}

	private static void visitar(Usuario usuario) {
		String login = Teclado.lerTexto("Login do usuario: ");
		Usuario outro = Fabrica.usuarioBO().procurarPorLogin(login);
		if (outro == null) {
			System.out.println("Usuario nao encontrado.");
			return;
		}
		exibirPerfil(outro);
		if (outro.getCodigo() != usuario.getCodigo()
				&& Teclado.lerInteiro("1 - Seguir / deixar de seguir | 0 - Voltar: ") == 1) {
			if (Fabrica.seguidorBO().alternar(usuario.getCodigo(), outro.getCodigo()))
				System.out.println("Agora voce segue @" + outro.getLogin());
			else
				System.out.println("Voce deixou de seguir @" + outro.getLogin());
		}
	}
}
