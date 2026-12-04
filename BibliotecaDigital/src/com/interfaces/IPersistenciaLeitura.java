package com.interfaces;

import java.util.List;
import com.classes.DTO.Leitura;

public interface IPersistenciaLeitura {
	boolean inserir(Leitura leitura);
	boolean alterar(Leitura leitura);
	boolean excluir(Leitura leitura);
	Leitura procurarPorCodigo(Leitura leitura);
	List<Leitura> pesquisarPorUsuario(int codigoUsuario);
	List<Leitura> pesquisarPorLivro(int codigoLivro);
	List<Leitura> pesquisarTodos();
}
