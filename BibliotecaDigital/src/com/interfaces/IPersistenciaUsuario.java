package com.interfaces;

import java.util.List;
import com.classes.DTO.Usuario;

public interface IPersistenciaUsuario {
	boolean inserir(Usuario usuario);
	boolean alterar(Usuario usuario);
	boolean excluir(Usuario usuario);
	Usuario procurarPorCodigo(Usuario usuario);
	boolean existe(Usuario usuario);
	Usuario procurarPorLogin(String login);
	List<Usuario> pesquisarTodos();
}
