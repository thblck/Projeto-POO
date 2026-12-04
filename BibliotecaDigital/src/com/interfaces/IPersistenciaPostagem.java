package com.interfaces;

import java.util.List;
import com.classes.DTO.Postagem;

public interface IPersistenciaPostagem {
	boolean inserir(Postagem postagem);
	boolean alterar(Postagem postagem);
	boolean excluir(Postagem postagem);
	Postagem procurarPorCodigo(Postagem postagem);
	List<Postagem> pesquisarPorPai(int codigoPai);
	List<Postagem> pesquisarPorUsuario(int codigoUsuario);
	List<Postagem> pesquisarTodos();
}
