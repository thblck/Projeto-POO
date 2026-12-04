package com.classes.main;

import com.classes.BO.UsuarioBO;
import com.classes.DAO.MySQL.UsuarioDAOMySQL;
import com.classes.DTO.Leitor;
import com.classes.DTO.Usuario;
import java.time.LocalDateTime;
import java.util.List;

// Teste de Usuario: inserir, pesquisar, alterar, procurar por codigo e excluir
public class MainTesteUsuario {
	public static void main(String[] args) {
		UsuarioDAOMySQL dao = new UsuarioDAOMySQL();
		UsuarioBO usuarioBO = new UsuarioBO(dao);
		int antes = usuarioBO.pesquisarTodos().size();

		Usuario usuario = new Leitor();
		usuario.setNome("Usuario de teste");
		usuario.setLogin("teste" + System.nanoTime());
		usuario.setSenha("teste");
		usuario.setBio("Bio original");
		if (usuarioBO.inserir(usuario))
			System.out.println("Inserido com Sucesso");
		else
			System.out.println("Erro ao Inserir");
		System.out.println("Existe? " + usuarioBO.existe(usuario));

		List<Usuario> lista = usuarioBO.pesquisarTodos();
		System.out.println("Registros: " + antes + " -> " + lista.size());
		Usuario ultimo = lista.get(lista.size() - 1);
		System.out.println(ultimo);

		ultimo.setBio("Bio alterada pelo teste");
		usuarioBO.alterar(ultimo);
		System.out.println("Depois de alterar: " + usuarioBO.procurarPorCodigo(ultimo));

		if (usuarioBO.excluir(ultimo))
			System.out.println("Excluido com Sucesso");
		else
			System.out.println("Erro ao Excluir");
		System.out.println("Registros no fim: " + usuarioBO.pesquisarTodos().size());
	}
}
