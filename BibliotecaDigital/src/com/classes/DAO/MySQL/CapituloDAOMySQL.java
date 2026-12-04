package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.Conexao;
import com.classes.DTO.Capitulo;
import com.interfaces.IPersistenciaCapitulo;

public class CapituloDAOMySQL implements IPersistenciaCapitulo {

	final String NOMEDATABELA = "capitulo";

	@Override
	public boolean inserir(Capitulo capitulo) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "INSERT INTO " + NOMEDATABELA + " (codigoLivro, numero, titulo, texto) VALUES (?, ?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, capitulo.getCodigoLivro());
			ps.setInt(2, capitulo.getNumero());
			ps.setString(3, capitulo.getTitulo());
			ps.setString(4, capitulo.getTexto());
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
	public boolean alterar(Capitulo capitulo) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "UPDATE " + NOMEDATABELA + " SET codigoLivro = ?, numero = ?, titulo = ?, texto = ? WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, capitulo.getCodigoLivro());
			ps.setInt(2, capitulo.getNumero());
			ps.setString(3, capitulo.getTitulo());
			ps.setString(4, capitulo.getTexto());
			ps.setInt(5, capitulo.getCodigo());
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
	public boolean excluir(Capitulo capitulo) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, capitulo.getCodigo());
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
	public Capitulo procurarPorCodigo(Capitulo capitulo) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, capitulo.getCodigo());
			ResultSet rs = ps.executeQuery();
			Capitulo obj = null;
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
	public boolean existe(Capitulo capitulo) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoLivro = ? AND numero = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, capitulo.getCodigoLivro());
			ps.setInt(2, capitulo.getNumero());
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
	public List<Capitulo> pesquisarPorLivro(int codigoLivro) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoLivro = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoLivro);
			ResultSet rs = ps.executeQuery();
			List<Capitulo> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Capitulo>();
		}
	}

	@Override
	public List<Capitulo> pesquisarTodos() {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			List<Capitulo> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Capitulo>();
		}
	}

	public List<Capitulo> montarLista(ResultSet rs) throws Exception {
		List<Capitulo> listObj = new ArrayList<Capitulo>();
		while (rs.next()) {
			listObj.add(montarObjeto(rs));
		}
		return listObj;
	}

	private Capitulo montarObjeto(ResultSet rs) throws Exception {
		Capitulo obj = new Capitulo();
		obj.setCodigo(rs.getInt("codigo"));
		obj.setCodigoLivro(rs.getInt("codigoLivro"));
		obj.setNumero(rs.getInt("numero"));
		obj.setTitulo(rs.getString("titulo"));
		obj.setTexto(rs.getString("texto"));
		return obj;
	}
}
