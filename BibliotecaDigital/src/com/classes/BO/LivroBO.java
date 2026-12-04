package com.classes.BO;

import java.util.List;
import com.classes.DTO.Livro;
import com.interfaces.IPersistenciaLivro;
import com.classes.Fabrica;
import java.time.LocalDateTime;
import com.classes.DTO.Capitulo;
import com.classes.DTO.Leitura;
import com.classes.DTO.Avaliacao;
import com.classes.DTO.Comentario;
import com.classes.Enums.StatusLivro;
import com.classes.Enums.StatusLivro;

public class LivroBO implements IPersistenciaLivro {

	private IPersistenciaLivro p;

	public LivroBO(IPersistenciaLivro p) {
		this.p = p;
	}

	@Override
	public boolean inserir(Livro livro) {
		if (livro.getTitulo().equals("") || existe(livro)) {
			return false;
		}
		return p.inserir(livro);
	}

	@Override
	public boolean alterar(Livro livro) {
		return p.alterar(livro);
	}

	@Override
	public boolean excluir(Livro livro) {
		// Composicao: o Todo destroi as Partes antes de ser destruido
		CapituloBO capituloBO = Fabrica.capituloBO();
		for (Capitulo c : capituloBO.pesquisarPorLivro(livro.getCodigo())) {
			capituloBO.excluir(c);
		}
		LeituraBO leituraBO = Fabrica.leituraBO();
		for (Leitura l : leituraBO.pesquisarPorLivro(livro.getCodigo())) {
			leituraBO.excluir(l);
		}
		AvaliacaoBO avaliacaoBO = Fabrica.avaliacaoBO();
		for (Avaliacao a : avaliacaoBO.pesquisarPorLivro(livro.getCodigo())) {
			avaliacaoBO.excluir(a);
		}
		ComentarioBO comentarioBO = Fabrica.comentarioBO();
		for (Comentario c : comentarioBO.pesquisarPorLivro(livro.getCodigo())) {
			comentarioBO.excluir(c);
		}
		return p.excluir(livro);
	}

	@Override
	public Livro procurarPorCodigo(Livro livro) {
		return p.procurarPorCodigo(livro);
	}

	public Livro procurarPorCodigo(int codigo) {
		return p.procurarPorCodigo(new Livro(codigo));
	}

	@Override
	public boolean existe(Livro livro) {
		return p.existe(livro);
	}

	@Override
	public List<Livro> pesquisarPorAutor(int codigoAutor) {
		return p.pesquisarPorAutor(codigoAutor);
	}

	@Override
	public List<Livro> pesquisarPorStatus(StatusLivro status) {
		return p.pesquisarPorStatus(status);
	}

	@Override
	public List<Livro> pesquisarTodos() {
		return p.pesquisarTodos();
	}

	public List<Livro> pesquisarPublicados() {
		return p.pesquisarPorStatus(StatusLivro.PUBLICADO);
	}

	// So publica livro que tem pelo menos um capitulo
	public boolean publicar(Livro livro) {
		if (Fabrica.capituloBO().pesquisarPorLivro(livro.getCodigo()).size() == 0) {
			return false;
		}
		livro.setStatus(StatusLivro.PUBLICADO);
		livro.setDataPublicacao(LocalDateTime.now());
		return alterar(livro);
	}
}
