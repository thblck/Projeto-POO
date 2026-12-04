package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.Conexao;
import com.classes.DTO.Livro;
import com.classes.Enums.Genero;
import com.classes.Enums.StatusLivro;
import com.interfaces.IPersistenciaLivro;

public class LivroDAOMySQL implements IPersistenciaLivro {

	final String NOMEDATABELA = "livro";

	@Override
	public boolean inserir(Livro livro) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "INSERT INTO " + NOMEDATABELA + " (codigoAutor, titulo, genero, descricao, status, dataPublicacao) VALUES (?, ?, ?, ?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, livro.getCodigoAutor());
			ps.setString(2, livro.getTitulo());
			ps.setString(3, livro.getGenero().name());
			ps.setString(4, livro.getDescricao());
			ps.setString(5, livro.getStatus().name());
			if (livro.getDataPublicacao() == null)
				ps.setNull(6, Types.TIMESTAMP);
			else
				ps.setTimestamp(6, Timestamp.valueOf(livro.getDataPublicacao()));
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
	public boolean alterar(Livro livro) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "UPDATE " + NOMEDATABELA + " SET codigoAutor = ?, titulo = ?, genero = ?, descricao = ?, status = ?, dataPublicacao = ? WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, livro.getCodigoAutor());
			ps.setString(2, livro.getTitulo());
			ps.setString(3, livro.getGenero().name());
			ps.setString(4, livro.getDescricao());
			ps.setString(5, livro.getStatus().name());
			if (livro.getDataPublicacao() == null)
				ps.setNull(6, Types.TIMESTAMP);
			else
				ps.setTimestamp(6, Timestamp.valueOf(livro.getDataPublicacao()));
			ps.setInt(7, livro.getCodigo());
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
	public boolean excluir(Livro livro) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, livro.getCodigo());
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
	public Livro procurarPorCodigo(Livro livro) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, livro.getCodigo());
			ResultSet rs = ps.executeQuery();
			Livro obj = null;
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
	public boolean existe(Livro livro) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoAutor = ? AND titulo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, livro.getCodigoAutor());
			ps.setString(2, livro.getTitulo());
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
	public List<Livro> pesquisarPorAutor(int codigoAutor) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoAutor = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoAutor);
			ResultSet rs = ps.executeQuery();
			List<Livro> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Livro>();
		}
	}

	@Override
	public List<Livro> pesquisarPorStatus(StatusLivro status) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE status = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setString(1, status.name());
			ResultSet rs = ps.executeQuery();
			List<Livro> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Livro>();
		}
	}

	@Override
	public List<Livro> pesquisarTodos() {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			List<Livro> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Livro>();
		}
	}

	public List<Livro> montarLista(ResultSet rs) throws Exception {
		List<Livro> listObj = new ArrayList<Livro>();
		while (rs.next()) {
			listObj.add(montarObjeto(rs));
		}
		return listObj;
	}

	private Livro montarObjeto(ResultSet rs) throws Exception {
		Livro obj = new Livro();
		obj.setCodigo(rs.getInt("codigo"));
		obj.setCodigoAutor(rs.getInt("codigoAutor"));
		obj.setTitulo(rs.getString("titulo"));
		for (Genero item : Genero.values()) {
			if (item.name().equals(rs.getString("genero"))) {
				obj.setGenero(item);
			}
		}
		obj.setDescricao(rs.getString("descricao"));
		for (StatusLivro item : StatusLivro.values()) {
			if (item.name().equals(rs.getString("status"))) {
				obj.setStatus(item);
			}
		}
		{
			Timestamp ts = rs.getTimestamp("dataPublicacao");
			if (ts != null) {
				obj.setDataPublicacao(ts.toLocalDateTime());
			}
		}
		return obj;
	}
}
