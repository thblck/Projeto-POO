package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.Conexao;
import com.classes.DTO.Usuario;
import com.classes.DTO.Administrador;
import com.classes.DTO.Leitor;
import com.classes.Enums.Papel;
import com.interfaces.IPersistenciaUsuario;

public class UsuarioDAOMySQL implements IPersistenciaUsuario {

	final String NOMEDATABELA = "usuario";

	@Override
	public boolean inserir(Usuario usuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "INSERT INTO " + NOMEDATABELA + " (nome, login, senha, bio, papel, dataCadastro) VALUES (?, ?, ?, ?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, usuario.getNome());
			ps.setString(2, usuario.getLogin());
			ps.setString(3, usuario.getSenha());
			ps.setString(4, usuario.getBio());
			ps.setString(5, usuario.getPapel().name());
			if (usuario.getDataCadastro() == null)
				ps.setNull(6, Types.TIMESTAMP);
			else
				ps.setTimestamp(6, Timestamp.valueOf(usuario.getDataCadastro()));
			ps.executeUpdate();
			ps.close();
			conn.close();
			return true;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean alterar(Usuario usuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "UPDATE " + NOMEDATABELA + " SET nome = ?, login = ?, senha = ?, bio = ?, papel = ?, dataCadastro = ? WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, usuario.getNome());
			ps.setString(2, usuario.getLogin());
			ps.setString(3, usuario.getSenha());
			ps.setString(4, usuario.getBio());
			ps.setString(5, usuario.getPapel().name());
			if (usuario.getDataCadastro() == null)
				ps.setNull(6, Types.TIMESTAMP);
			else
				ps.setTimestamp(6, Timestamp.valueOf(usuario.getDataCadastro()));
			ps.setInt(7, usuario.getCodigo());
			ps.executeUpdate();
			ps.close();
			conn.close();
			return true;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean excluir(Usuario usuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, usuario.getCodigo());
			ps.executeUpdate();
			ps.close();
			conn.close();
			return true;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Usuario procurarPorCodigo(Usuario usuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, usuario.getCodigo());
			ResultSet rs = ps.executeQuery();
			Usuario obj = null;
			if (rs.next()) {
				obj = montarObjeto(rs);
			}
			rs.close();
			ps.close();
			conn.close();
			return obj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public boolean existe(Usuario usuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE login = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, usuario.getLogin());
			ResultSet rs = ps.executeQuery();
			boolean achou = rs.next();
			rs.close();
			ps.close();
			conn.close();
			return achou;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public Usuario procurarPorLogin(String login) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE login = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, login);
			ResultSet rs = ps.executeQuery();
			Usuario obj = null;
			if (rs.next()) {
				obj = montarObjeto(rs);
			}
			rs.close();
			ps.close();
			conn.close();
			return obj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return null;
		}
	}

	@Override
	public List<Usuario> pesquisarTodos() {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			List<Usuario> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Usuario>();
		}
	}

	public List<Usuario> montarLista(ResultSet rs) throws Exception {
		List<Usuario> listObj = new ArrayList<Usuario>();
		while (rs.next()) {
			listObj.add(montarObjeto(rs));
		}
		return listObj;
	}

	private Usuario montarObjeto(ResultSet rs) throws Exception {
		Usuario obj;
		// A coluna papel define qual subclasse criar
		if (rs.getString("papel").equals(Papel.ADMINISTRADOR.name())) {
			obj = new Administrador();
		} else {
			obj = new Leitor();
		}
		obj.setCodigo(rs.getInt("codigo"));
		obj.setNome(rs.getString("nome"));
		obj.setLogin(rs.getString("login"));
		obj.setSenha(rs.getString("senha"));
		obj.setBio(rs.getString("bio"));
		for (Papel item : Papel.values()) {
			if (item.name().equals(rs.getString("papel"))) {
				obj.setPapel(item);
			}
		}
		{
			Timestamp ts = rs.getTimestamp("dataCadastro");
			if (ts != null) {
				obj.setDataCadastro(ts.toLocalDateTime());
			}
		}
		return obj;
	}
}
