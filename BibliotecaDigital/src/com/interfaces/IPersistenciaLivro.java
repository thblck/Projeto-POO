package com.interfaces;

import java.util.List;
import com.classes.DTO.Livro;
import com.classes.Enums.StatusLivro;

public interface IPersistenciaLivro {
	boolean inserir(Livro livro);
	boolean alterar(Livro livro);
	boolean excluir(Livro livro);
	Livro procurarPorCodigo(Livro livro);
	boolean existe(Livro livro);
	List<Livro> pesquisarPorAutor(int codigoAutor);
	List<Livro> pesquisarPorStatus(StatusLivro status);
	List<Livro> pesquisarTodos();
}
