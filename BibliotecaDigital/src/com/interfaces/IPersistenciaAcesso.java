package com.interfaces;

import java.util.List;
import com.classes.DTO.Acesso;

public interface IPersistenciaAcesso {
	boolean inserir(Acesso acesso);
	boolean alterar(Acesso acesso);
	boolean excluir(Acesso acesso);
	Acesso procurarPorCodigo(Acesso acesso);
	List<Acesso> pesquisarPorUsuario(int codigoUsuario);
	List<Acesso> pesquisarTodos();
}
