package com.classes.BO;

import java.util.List;
import com.classes.DTO.Comentario;
import com.interfaces.IPersistenciaComentario;

public class ComentarioBO implements IPersistenciaComentario {

	private IPersistenciaComentario p;

	public ComentarioBO(IPersistenciaComentario p) {
		this.p = p;
	}

	@Override
	public boolean inserir(Comentario comentario) {
		if (comentario.getTexto().equals("")) {
			return false;
		}
		return p.inserir(comentario);
	}

	@Override
	public boolean alterar(Comentario comentario) {
		return p.alterar(comentario);
	}

	@Override
	public boolean excluir(Comentario comentario) {
		return p.excluir(comentario);
	}

	@Override
	public Comentario procurarPorCodigo(Comentario comentario) {
		return p.procurarPorCodigo(comentario);
	}

	public Comentario procurarPorCodigo(int codigo) {
		return p.procurarPorCodigo(new Comentario(codigo));
	}

	@Override
	public List<Comentario> pesquisarPorLivro(int codigoLivro) {
		return p.pesquisarPorLivro(codigoLivro);
	}

	@Override
	public List<Comentario> pesquisarPorUsuario(int codigoUsuario) {
		return p.pesquisarPorUsuario(codigoUsuario);
	}

	@Override
	public List<Comentario> pesquisarTodos() {
		return p.pesquisarTodos();
	}
}
