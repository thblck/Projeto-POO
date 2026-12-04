package com.interfaces;

import java.util.List;
import com.classes.DTO.Capitulo;

public interface IPersistenciaCapitulo {
	boolean inserir(Capitulo capitulo);
	boolean alterar(Capitulo capitulo);
	boolean excluir(Capitulo capitulo);
	Capitulo procurarPorCodigo(Capitulo capitulo);
	boolean existe(Capitulo capitulo);
	List<Capitulo> pesquisarPorLivro(int codigoLivro);
	List<Capitulo> pesquisarTodos();
}
