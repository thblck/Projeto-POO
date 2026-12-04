package com.classes.BO;

import java.util.List;
import com.classes.DTO.Postagem;
import com.interfaces.IPersistenciaPostagem;
import com.classes.Fabrica;
import java.util.ArrayList;
import com.classes.DTO.Curtida;

public class PostagemBO implements IPersistenciaPostagem {

	private IPersistenciaPostagem p;

	public PostagemBO(IPersistenciaPostagem p) {
		this.p = p;
	}

	@Override
	public boolean inserir(Postagem postagem) {
		if (postagem.getTexto().equals("")) {
			return false;
		}
		return p.inserir(postagem);
	}

	@Override
	public boolean alterar(Postagem postagem) {
		return p.alterar(postagem);
	}

	@Override
	public boolean excluir(Postagem postagem) {
		// Apaga as respostas (e as respostas das respostas) e as curtidas
		for (Postagem resposta : p.pesquisarPorPai(postagem.getCodigo())) {
			excluir(resposta);
		}
		CurtidaBO curtidaBO = Fabrica.curtidaBO();
		for (Curtida c : curtidaBO.pesquisarPorPostagem(postagem.getCodigo())) {
			curtidaBO.excluir(c);
		}
		return p.excluir(postagem);
	}

	@Override
	public Postagem procurarPorCodigo(Postagem postagem) {
		return p.procurarPorCodigo(postagem);
	}

	public Postagem procurarPorCodigo(int codigo) {
		return p.procurarPorCodigo(new Postagem(codigo));
	}

	@Override
	public List<Postagem> pesquisarPorPai(int codigoPai) {
		return p.pesquisarPorPai(codigoPai);
	}

	@Override
	public List<Postagem> pesquisarPorUsuario(int codigoUsuario) {
		return p.pesquisarPorUsuario(codigoUsuario);
	}

	@Override
	public List<Postagem> pesquisarTodos() {
		return p.pesquisarTodos();
	}

	// Postagens que nao sao respostas (as "raizes" do feed)
	public List<Postagem> pesquisarRaizes() {
		List<Postagem> lista = new ArrayList<Postagem>();
		for (Postagem x : p.pesquisarTodos()) {
			if (x.getCodigoPai() == null) {
				lista.add(x);
			}
		}
		return lista;
	}
}
