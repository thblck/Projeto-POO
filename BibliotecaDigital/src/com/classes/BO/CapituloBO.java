package com.classes.BO;

import java.util.List;
import com.classes.DTO.Capitulo;
import com.interfaces.IPersistenciaCapitulo;

public class CapituloBO implements IPersistenciaCapitulo {

	private IPersistenciaCapitulo p;

	public CapituloBO(IPersistenciaCapitulo p) {
		this.p = p;
	}

	@Override
	public boolean inserir(Capitulo capitulo) {
		if (existe(capitulo)) {
			return false;
		}
		return p.inserir(capitulo);
	}

	@Override
	public boolean alterar(Capitulo capitulo) {
		return p.alterar(capitulo);
	}

	@Override
	public boolean excluir(Capitulo capitulo) {
		return p.excluir(capitulo);
	}

	@Override
	public Capitulo procurarPorCodigo(Capitulo capitulo) {
		return p.procurarPorCodigo(capitulo);
	}

	public Capitulo procurarPorCodigo(int codigo) {
		return p.procurarPorCodigo(new Capitulo(codigo));
	}

	@Override
	public boolean existe(Capitulo capitulo) {
		return p.existe(capitulo);
	}

	@Override
	public List<Capitulo> pesquisarPorLivro(int codigoLivro) {
		return p.pesquisarPorLivro(codigoLivro);
	}

	@Override
	public List<Capitulo> pesquisarTodos() {
		return p.pesquisarTodos();
	}

	public int proximoNumero(int codigoLivro) {
		int maior = 0;
		for (Capitulo c : p.pesquisarPorLivro(codigoLivro)) {
			if (c.getNumero() > maior) {
				maior = c.getNumero();
			}
		}
		return maior + 1;
	}
}
