package com.classes;

import com.classes.BO.UsuarioBO;
import com.classes.DAO.MySQL.UsuarioDAOMySQL;
import com.classes.BO.LivroBO;
import com.classes.DAO.MySQL.LivroDAOMySQL;
import com.classes.BO.CapituloBO;
import com.classes.DAO.MySQL.CapituloDAOMySQL;
import com.classes.BO.LeituraBO;
import com.classes.DAO.MySQL.LeituraDAOMySQL;
import com.classes.BO.AvaliacaoBO;
import com.classes.DAO.MySQL.AvaliacaoDAOMySQL;
import com.classes.BO.PostagemBO;
import com.classes.DAO.MySQL.PostagemDAOMySQL;
import com.classes.BO.ComentarioBO;
import com.classes.DAO.MySQL.ComentarioDAOMySQL;
import com.classes.BO.CurtidaBO;
import com.classes.DAO.MySQL.CurtidaDAOMySQL;
import com.classes.BO.SeguidorBO;
import com.classes.DAO.MySQL.SeguidorDAOMySQL;
import com.classes.BO.AcessoBO;
import com.classes.DAO.MySQL.AcessoDAOMySQL;

// Fabrica de objetos (padrao Factory citado na aula de MVC): e o unico lugar que escolhe
// qual persistencia (MySQL, XML, JSON...) cada BO vai usar.
public class Fabrica {

	public static UsuarioBO usuarioBO() {
		return new UsuarioBO(new UsuarioDAOMySQL());
	}

	public static LivroBO livroBO() {
		return new LivroBO(new LivroDAOMySQL());
	}

	public static CapituloBO capituloBO() {
		return new CapituloBO(new CapituloDAOMySQL());
	}

	public static LeituraBO leituraBO() {
		return new LeituraBO(new LeituraDAOMySQL());
	}

	public static AvaliacaoBO avaliacaoBO() {
		return new AvaliacaoBO(new AvaliacaoDAOMySQL());
	}

	public static PostagemBO postagemBO() {
		return new PostagemBO(new PostagemDAOMySQL());
	}

	public static ComentarioBO comentarioBO() {
		return new ComentarioBO(new ComentarioDAOMySQL());
	}

	public static CurtidaBO curtidaBO() {
		return new CurtidaBO(new CurtidaDAOMySQL());
	}

	public static SeguidorBO seguidorBO() {
		return new SeguidorBO(new SeguidorDAOMySQL());
	}

	public static AcessoBO acessoBO() {
		return new AcessoBO(new AcessoDAOMySQL());
	}
}
