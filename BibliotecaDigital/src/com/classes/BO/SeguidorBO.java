package com.classes.BO;

import java.util.List;
import com.classes.DTO.Seguidor;
import com.interfaces.IPersistenciaSeguidor;
import java.time.LocalDateTime;

public class SeguidorBO implements IPersistenciaSeguidor {

	private IPersistenciaSeguidor p;

	public SeguidorBO(IPersistenciaSeguidor p) {
		this.p = p;
	}

	@Override
	public boolean inserir(Seguidor seguidor) {
		if (seguidor.getCodigoSeguidor() == seguidor.getCodigoSeguido() || existe(seguidor)) {
			return false;
		}
		return p.inserir(seguidor);
	}

	@Override
	public boolean alterar(Seguidor seguidor) {
		return p.alterar(seguidor);
	}

	@Override
	public boolean excluir(Seguidor seguidor) {
		return p.excluir(seguidor);
	}

	@Override
	public Seguidor procurarPorCodigo(Seguidor seguidor) {
		return p.procurarPorCodigo(seguidor);
	}

	public Seguidor procurarPorCodigo(int codigo) {
		return p.procurarPorCodigo(new Seguidor(codigo));
	}

	@Override
	public boolean existe(Seguidor seguidor) {
		return p.existe(seguidor);
	}

	@Override
	public List<Seguidor> pesquisarPorSeguido(int codigoSeguido) {
		return p.pesquisarPorSeguido(codigoSeguido);
	}

	@Override
	public List<Seguidor> pesquisarPorSeguidor(int codigoSeguidor) {
		return p.pesquisarPorSeguidor(codigoSeguidor);
	}

	@Override
	public List<Seguidor> pesquisarTodos() {
		return p.pesquisarTodos();
	}

	// Segue, ou deixa de seguir. Retorna true se passou a seguir
	public boolean alternar(int codigoSeguidor, int codigoSeguido) {
		for (Seguidor s : p.pesquisarPorSeguidor(codigoSeguidor)) {
			if (s.getCodigoSeguido() == codigoSeguido) {
				excluir(s);
				return false;
			}
		}
		Seguidor novo = new Seguidor();
		novo.setCodigoSeguidor(codigoSeguidor);
		novo.setCodigoSeguido(codigoSeguido);
		novo.setDataHora(LocalDateTime.now());
		return inserir(novo);
	}

	public int contarSeguidores(int codigoUsuario) {
		return p.pesquisarPorSeguido(codigoUsuario).size();
	}

	public int contarSeguindo(int codigoUsuario) {
		return p.pesquisarPorSeguidor(codigoUsuario).size();
	}
}
