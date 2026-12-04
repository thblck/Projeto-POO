package com.interfaces;

import java.util.List;
import com.classes.DTO.Comentario;

public interface IPersistenciaComentario {
	boolean inserir(Comentario comentario);
	boolean alterar(Comentario comentario);
	boolean excluir(Comentario comentario);
	Comentario procurarPorCodigo(Comentario comentario);
	List<Comentario> pesquisarPorLivro(int codigoLivro);
	List<Comentario> pesquisarPorUsuario(int codigoUsuario);
	List<Comentario> pesquisarTodos();
}
