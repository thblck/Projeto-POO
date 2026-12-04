package com.classes.BO;

import java.util.List;
import com.classes.DTO.Acesso;
import com.interfaces.IPersistenciaAcesso;
import java.time.Duration;
import com.classes.util.Formatador;

public class AcessoBO implements IPersistenciaAcesso {

	private IPersistenciaAcesso p;

	public AcessoBO(IPersistenciaAcesso p) {
		this.p = p;
	}

	@Override
	public boolean inserir(Acesso acesso) {
		return p.inserir(acesso);
	}

	@Override
	public boolean alterar(Acesso acesso) {
		return p.alterar(acesso);
	}

	@Override
	public boolean excluir(Acesso acesso) {
		return p.excluir(acesso);
	}

	@Override
	public Acesso procurarPorCodigo(Acesso acesso) {
		return p.procurarPorCodigo(acesso);
	}

	public Acesso procurarPorCodigo(int codigo) {
		return p.procurarPorCodigo(new Acesso(codigo));
	}

	@Override
	public List<Acesso> pesquisarPorUsuario(int codigoUsuario) {
		return p.pesquisarPorUsuario(codigoUsuario);
	}

	@Override
	public List<Acesso> pesquisarTodos() {
		return p.pesquisarTodos();
	}

	// Soma o tempo de uso do usuario no periodo, em minutos (mes = 0: ano inteiro)
	public long minutosDeUso(int codigoUsuario, int ano, int mes) {
		Duration total = Duration.ZERO;
		for (Acesso a : p.pesquisarPorUsuario(codigoUsuario)) {
			if (Formatador.noPeriodo(a.getInicio(), ano, mes)) {
				total = total.plus(Duration.between(a.getInicio(), a.getFim()));
			}
		}
		return total.toMinutes();
	}
}
