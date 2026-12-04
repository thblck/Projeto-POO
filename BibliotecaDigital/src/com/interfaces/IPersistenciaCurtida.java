package com.interfaces;

import java.util.List;
import com.classes.DTO.Curtida;

public interface IPersistenciaCurtida {
	boolean inserir(Curtida curtida);
	boolean alterar(Curtida curtida);
	boolean excluir(Curtida curtida);
	Curtida procurarPorCodigo(Curtida curtida);
	boolean existe(Curtida curtida);
	List<Curtida> pesquisarPorPostagem(int codigoPostagem);
	List<Curtida> pesquisarPorUsuario(int codigoUsuario);
	List<Curtida> pesquisarTodos();
}
