package com.classes.BO;

import java.util.List;
import com.classes.DTO.Curtida;
import com.interfaces.IPersistenciaCurtida;
import java.time.LocalDateTime;

public class CurtidaBO implements IPersistenciaCurtida {

	private IPersistenciaCurtida p;

	public CurtidaBO(IPersistenciaCurtida p) {
		this.p = p;
	}

	@Override
	public boolean inserir(Curtida curtida) {
		if (existe(curtida)) {
			return false;
		}
		return p.inserir(curtida);
	}

	@Override
	public boolean alterar(Curtida curtida) {
		return p.alterar(curtida);
	}

	@Override
	public boolean excluir(Curtida curtida) {
		return p.excluir(curtida);
	}

	@Override
	public Curtida procurarPorCodigo(Curtida curtida) {
		return p.procurarPorCodigo(curtida);
	}

	public Curtida procurarPorCodigo(int codigo) {
		return p.procurarPorCodigo(new Curtida(codigo));
	}

	@Override
	public boolean existe(Curtida curtida) {
		return p.existe(curtida);
	}

	@Override
	public List<Curtida> pesquisarPorPostagem(int codigoPostagem) {
		return p.pesquisarPorPostagem(codigoPostagem);
	}

	@Override
	public List<Curtida> pesquisarPorUsuario(int codigoUsuario) {
		return p.pesquisarPorUsuario(codigoUsuario);
	}

	@Override
	public List<Curtida> pesquisarTodos() {
		return p.pesquisarTodos();
	}

	// Curte, ou descurte se o usuario ja tinha curtido. Retorna true se ficou curtido
	public boolean alternar(int codigoUsuario, int codigoPostagem) {
		for (Curtida c : p.pesquisarPorPostagem(codigoPostagem)) {
			if (c.getCodigoUsuario() == codigoUsuario) {
				excluir(c);
				return false;
			}
		}
		Curtida nova = new Curtida();
		nova.setCodigoUsuario(codigoUsuario);
		nova.setCodigoPostagem(codigoPostagem);
		nova.setDataHora(LocalDateTime.now());
		return inserir(nova);
	}
}
