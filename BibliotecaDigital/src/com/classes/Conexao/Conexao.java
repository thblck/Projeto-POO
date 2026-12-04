package com.classes.Conexao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {

	final static String NOME_DO_BANCO = "bibliotecadigital";
	final static String USUARIO = "root";
	final static String SENHA = ""; // coloque aqui a senha do seu MySQL

	public static Connection conectar() {
		try {
			Class.forName("com.mysql.jdbc.Driver");
			String url = "jdbc:mysql://localhost/" + NOME_DO_BANCO
			        + "?useUnicode=true&characterEncoding=UTF-8&useServerPrepStmts=false&serverTimezone=UTC";
			return DriverManager.getConnection(url, USUARIO, SENHA);
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return null;
		}
	}
}
