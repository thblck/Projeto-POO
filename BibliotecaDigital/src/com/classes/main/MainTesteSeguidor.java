package com.classes.main;

import com.classes.BO.SeguidorBO;
import com.classes.DAO.MySQL.SeguidorDAOMySQL;
import com.classes.DTO.Seguidor;
import com.classes.DTO.Usuario;
import com.classes.util.DadosDeTeste;
import java.time.LocalDateTime;
import java.util.List;

// Teste de Seguidor: inserir, pesquisar, alterar, procurar por codigo e excluir
public class MainTesteSeguidor {
	public static void main(String[] args) {
		Usuario autor = DadosDeTeste.criarUsuario("seguidor");
		Usuario outro = DadosDeTeste.criarUsuario("seguido");
		SeguidorDAOMySQL dao = new SeguidorDAOMySQL();
		SeguidorBO seguidorBO = new SeguidorBO(dao);
		int antes = seguidorBO.pesquisarTodos().size();

		Seguidor seguidor = new Seguidor();
		seguidor.setCodigoSeguidor(autor.getCodigo());
		seguidor.setCodigoSeguido(outro.getCodigo());
		seguidor.setDataHora(LocalDateTime.now());
		if (seguidorBO.inserir(seguidor))
			System.out.println("Inserido com Sucesso");
		else
			System.out.println("Erro ao Inserir");
		System.out.println("Existe? " + seguidorBO.existe(seguidor));

		List<Seguidor> lista = seguidorBO.pesquisarTodos();
		System.out.println("Registros: " + antes + " -> " + lista.size());
		Seguidor ultimo = lista.get(lista.size() - 1);
		System.out.println(ultimo);

		ultimo.setDataHora(LocalDateTime.now().plusMinutes(1));
		seguidorBO.alterar(ultimo);
		System.out.println("Depois de alterar: " + seguidorBO.procurarPorCodigo(ultimo));

		if (seguidorBO.excluir(ultimo))
			System.out.println("Excluido com Sucesso");
		else
			System.out.println("Erro ao Excluir");
		System.out.println("Registros no fim: " + seguidorBO.pesquisarTodos().size());
		DadosDeTeste.limpar(autor);
		DadosDeTeste.limpar(outro);
	}
}
