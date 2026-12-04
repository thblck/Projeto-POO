package com.classes.util;

import java.time.LocalDateTime;
import com.classes.Fabrica;
import com.classes.DTO.Leitor;
import com.classes.DTO.Livro;
import com.classes.DTO.Postagem;
import com.classes.DTO.Usuario;
import com.classes.Enums.Genero;
import com.classes.Enums.StatusLivro;
import com.classes.Enums.TipoPostagem;

// Cria dados temporarios para os programas de teste, sem depender do banco populado
public class DadosDeTeste {

	public static Usuario criarUsuario(String prefixo) {
		Usuario u = new Leitor();
		u.setNome("Usuario de teste");
		u.setLogin(prefixo + System.nanoTime());
		u.setSenha("teste");
		u.setBio("Criado por um programa de teste");
		Fabrica.usuarioBO().inserir(u);
		return Fabrica.usuarioBO().procurarPorLogin(u.getLogin());
	}

	public static Livro criarLivro(Usuario autor) {
		Livro l = new Livro();
		l.setCodigoAutor(autor.getCodigo());
		l.setTitulo("Livro de teste " + System.nanoTime());
		l.setGenero(Genero.OUTRO);
		l.setDescricao("Criado por um programa de teste");
		l.setStatus(StatusLivro.RASCUNHO);
		Fabrica.livroBO().inserir(l);
		return Fabrica.livroBO().pesquisarPorAutor(autor.getCodigo()).get(0);
	}

	public static Postagem criarPostagem(Usuario autor) {
		Postagem p = new Postagem();
		p.setCodigoUsuario(autor.getCodigo());
		p.setTipo(TipoPostagem.INFORMACAO);
		p.setTexto("Postagem de teste");
		p.setDataHora(LocalDateTime.now());
		Fabrica.postagemBO().inserir(p);
		return Fabrica.postagemBO().pesquisarPorUsuario(autor.getCodigo()).get(0);
	}

	// Apaga o usuario de teste (o banco apaga em cascata tudo o que depende dele)
	public static void limpar(Usuario u) {
		Fabrica.usuarioBO().excluir(u);
	}
}
