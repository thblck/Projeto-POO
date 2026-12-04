package com.classes.BO;

import java.util.List;
import com.classes.DTO.Usuario;
import com.interfaces.IPersistenciaUsuario;
import java.time.LocalDateTime;
import com.classes.DTO.Leitor;

public class UsuarioBO implements IPersistenciaUsuario {

	private IPersistenciaUsuario p;

	public UsuarioBO(IPersistenciaUsuario p) {
		this.p = p;
	}

	@Override
	public boolean inserir(Usuario usuario) {
		// Regra de negocio: login e senha obrigatorios e login sem repeticao
		if (usuario.getLogin().equals("") || usuario.getSenha().equals("")) {
			return false;
		}
		if (existe(usuario)) {
			return false;
		}
		if (usuario.getDataCadastro() == null) {
			usuario.setDataCadastro(LocalDateTime.now());
		}
		return p.inserir(usuario);
	}

	@Override
	public boolean alterar(Usuario usuario) {
		return p.alterar(usuario);
	}

	@Override
	public boolean excluir(Usuario usuario) {
		return p.excluir(usuario);
	}

	@Override
	public Usuario procurarPorCodigo(Usuario usuario) {
		return p.procurarPorCodigo(usuario);
	}

	public Usuario procurarPorCodigo(int codigo) {
		return p.procurarPorCodigo(new Leitor(codigo));
	}

	@Override
	public boolean existe(Usuario usuario) {
		return p.existe(usuario);
	}

	@Override
	public Usuario procurarPorLogin(String login) {
		return p.procurarPorLogin(login);
	}

	@Override
	public List<Usuario> pesquisarTodos() {
		return p.pesquisarTodos();
	}

	public Usuario autenticar(String login, String senha) {
		Usuario u = procurarPorLogin(login);
		if (u != null && u.getSenha().equals(senha)) {
			return u;
		}
		return null;
	}
}
