package com.classes.BO;

import java.util.List;
import com.classes.DTO.Leitura;
import com.interfaces.IPersistenciaLeitura;
import java.util.ArrayList;
import com.classes.util.Formatador;

public class LeituraBO implements IPersistenciaLeitura {

	private IPersistenciaLeitura p;

	public LeituraBO(IPersistenciaLeitura p) {
		this.p = p;
	}

	@Override
	public boolean inserir(Leitura leitura) {
		return p.inserir(leitura);
	}

	@Override
	public boolean alterar(Leitura leitura) {
		return p.alterar(leitura);
	}

	@Override
	public boolean excluir(Leitura leitura) {
		return p.excluir(leitura);
	}

	@Override
	public Leitura procurarPorCodigo(Leitura leitura) {
		return p.procurarPorCodigo(leitura);
	}

	public Leitura procurarPorCodigo(int codigo) {
		return p.procurarPorCodigo(new Leitura(codigo));
	}

	@Override
	public List<Leitura> pesquisarPorUsuario(int codigoUsuario) {
		return p.pesquisarPorUsuario(codigoUsuario);
	}

	@Override
	public List<Leitura> pesquisarPorLivro(int codigoLivro) {
		return p.pesquisarPorLivro(codigoLivro);
	}

	@Override
	public List<Leitura> pesquisarTodos() {
		return p.pesquisarTodos();
	}

	// Capitulo em que o usuario parou (1 se nunca leu ou se ja terminou o livro)
	public int capituloParaContinuar(int codigoUsuario, int codigoLivro) {
		int capitulo = 1;
		for (Leitura l : p.pesquisarPorUsuario(codigoUsuario)) {
			if (l.getCodigoLivro() == codigoLivro) {
				if (l.getConcluiu() == 1)
					capitulo = 1;
				else
					capitulo = l.getUltimoCapitulo();
			}
		}
		return capitulo;
	}

	// Quantidade de livros diferentes concluidos. mes = 0 significa o ano inteiro
	public int contarLivrosLidos(int codigoUsuario, int ano, int mes) {
		List<Integer> livros = new ArrayList<Integer>();
		for (Leitura l : p.pesquisarPorUsuario(codigoUsuario)) {
			if (l.getConcluiu() == 1 && Formatador.noPeriodo(l.getFim(), ano, mes)
					&& !livros.contains(l.getCodigoLivro())) {
				livros.add(l.getCodigoLivro());
			}
		}
		return livros.size();
	}
}
