package com.interfaces;

import java.util.List;
import com.classes.DTO.Avaliacao;

public interface IPersistenciaAvaliacao {
	boolean inserir(Avaliacao avaliacao);
	boolean alterar(Avaliacao avaliacao);
	boolean excluir(Avaliacao avaliacao);
	Avaliacao procurarPorCodigo(Avaliacao avaliacao);
	boolean existe(Avaliacao avaliacao);
	List<Avaliacao> pesquisarPorLivro(int codigoLivro);
	List<Avaliacao> pesquisarPorUsuario(int codigoUsuario);
	List<Avaliacao> pesquisarTodos();
}
