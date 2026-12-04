package com.interfaces;

import java.util.List;
import com.classes.DTO.Seguidor;

public interface IPersistenciaSeguidor {
	boolean inserir(Seguidor seguidor);
	boolean alterar(Seguidor seguidor);
	boolean excluir(Seguidor seguidor);
	Seguidor procurarPorCodigo(Seguidor seguidor);
	boolean existe(Seguidor seguidor);
	List<Seguidor> pesquisarPorSeguido(int codigoSeguido);
	List<Seguidor> pesquisarPorSeguidor(int codigoSeguidor);
	List<Seguidor> pesquisarTodos();
}
