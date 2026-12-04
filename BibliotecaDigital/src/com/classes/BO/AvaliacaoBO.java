package com.classes.BO;

import java.util.List;
import com.classes.DTO.Avaliacao;
import com.interfaces.IPersistenciaAvaliacao;

public class AvaliacaoBO implements IPersistenciaAvaliacao {

	private IPersistenciaAvaliacao p;

	public AvaliacaoBO(IPersistenciaAvaliacao p) {
		this.p = p;
	}

	@Override
	public boolean inserir(Avaliacao avaliacao) {
		if (avaliacao.getNota() < 1 || avaliacao.getNota() > 5) {
			return false;
		}
		// Cada usuario tem uma avaliacao por livro: a nova substitui a antiga
		if (existe(avaliacao)) {
			for (Avaliacao a : p.pesquisarPorUsuario(avaliacao.getCodigoUsuario())) {
				if (a.getCodigoLivro() == avaliacao.getCodigoLivro()) {
					avaliacao.setCodigo(a.getCodigo());
					return p.alterar(avaliacao);
				}
			}
		}
		return p.inserir(avaliacao);
	}

	@Override
	public boolean alterar(Avaliacao avaliacao) {
		return p.alterar(avaliacao);
	}

	@Override
	public boolean excluir(Avaliacao avaliacao) {
		return p.excluir(avaliacao);
	}

	@Override
	public Avaliacao procurarPorCodigo(Avaliacao avaliacao) {
		return p.procurarPorCodigo(avaliacao);
	}

	public Avaliacao procurarPorCodigo(int codigo) {
		return p.procurarPorCodigo(new Avaliacao(codigo));
	}

	@Override
	public boolean existe(Avaliacao avaliacao) {
		return p.existe(avaliacao);
	}

	@Override
	public List<Avaliacao> pesquisarPorLivro(int codigoLivro) {
		return p.pesquisarPorLivro(codigoLivro);
	}

	@Override
	public List<Avaliacao> pesquisarPorUsuario(int codigoUsuario) {
		return p.pesquisarPorUsuario(codigoUsuario);
	}

	@Override
	public List<Avaliacao> pesquisarTodos() {
		return p.pesquisarTodos();
	}

	public float media(int codigoLivro) {
		List<Avaliacao> lista = p.pesquisarPorLivro(codigoLivro);
		int soma = 0;
		for (Avaliacao a : lista) {
			soma += a.getNota();
		}
		if (lista.size() == 0) {
			return 0;
		}
		return soma / (float) lista.size();
	}
}
