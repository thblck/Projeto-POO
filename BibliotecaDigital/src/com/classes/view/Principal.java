package com.classes.view;

import java.time.LocalDateTime;
import com.classes.Fabrica;
import com.classes.DTO.Acesso;
import com.classes.DTO.Leitor;
import com.classes.DTO.Usuario;

public class Principal {

	public static void iniciar() {
		int opcao;
		do {
			System.out.println("\n===== BIBLIOTECA DIGITAL =====");
			System.out.println("1 - Entrar");
			System.out.println("2 - Criar conta");
			System.out.println("0 - Sair");
			opcao = Teclado.lerInteiro("Opcao: ");
			switch (opcao) {
			case 1:
				entrar();
				break;
			case 2:
				criarConta();
				break;
			case 0:
				System.out.println("Ate logo!");
				break;
			default:
				System.out.println("Opcao invalida.");
				break;
			}
		} while (opcao != 0);
	}

	public static void criarConta() {
		Usuario usuario = new Leitor();
		usuario.setNome(Teclado.lerTexto("Nome: "));
		usuario.setLogin(Teclado.lerTexto("Login: "));
		usuario.setSenha(Teclado.lerTexto("Senha: "));
		usuario.setBio(Teclado.lerTexto("Fale sobre voce: "));
		if (Fabrica.usuarioBO().inserir(usuario))
			System.out.println("Conta criada!");
		else
			System.out.println("Erro: login ja usado ou campos vazios.");
	}

	public static void entrar() {
		String login = Teclado.lerTexto("Login: ");
		String senha = Teclado.lerTexto("Senha: ");
		Usuario usuario = Fabrica.usuarioBO().autenticar(login, senha);
		if (usuario == null) {
			System.out.println("Login ou senha incorretos.");
			return;
		}
		LocalDateTime inicio = LocalDateTime.now();
		menu(usuario);

		// Registra quanto tempo o usuario ficou no sistema (gravado ao sair da conta)
		Acesso acesso = new Acesso();
		acesso.setCodigoUsuario(usuario.getCodigo());
		acesso.setInicio(inicio);
		acesso.setFim(LocalDateTime.now());
		Fabrica.acessoBO().inserir(acesso);
	}

	public static void menu(Usuario usuario) {
		int opcao;
		do {
			System.out.println("\n===== Ola, " + usuario.getNome() + " =====");
			System.out.println("1 - Biblioteca (ler, avaliar, comentar)");
			System.out.println("2 - Estudio do autor (criar e publicar)");
			System.out.println("3 - Feed");
			System.out.println("4 - Perfis");
			System.out.println("5 - Minha retrospectiva");
			if (usuario.podeVerPainel()) {
				System.out.println("6 - Painel administrativo");
			}
			System.out.println("0 - Sair da conta");
			opcao = Teclado.lerInteiro("Opcao: ");
			switch (opcao) {
			case 1:
				TelaBiblioteca.mostrar(usuario);
				break;
			case 2:
				TelaEstudio.mostrar(usuario);
				break;
			case 3:
				TelaFeed.mostrar(usuario);
				break;
			case 4:
				TelaPerfil.mostrar(usuario);
				break;
			case 5:
				TelaRetrospectiva.mostrar(usuario);
				break;
			case 6:
				if (usuario.podeVerPainel()) {
					TelaAdmin.mostrar();
				}
				break;
			case 0:
				break;
			default:
				System.out.println("Opcao invalida.");
				break;
			}
		} while (opcao != 0);
	}
}
