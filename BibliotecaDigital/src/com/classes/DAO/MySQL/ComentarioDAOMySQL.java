package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.Conexao;
import com.classes.DTO.Comentario;
import com.interfaces.IPersistenciaComentario;

public class ComentarioDAOMySQL implements IPersistenciaComentario {

	final String NOMEDATABELA = "comentario";

	@Override
	public boolean inserir(Comentario comentario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "INSERT INTO " + NOMEDATABELA + " (codigoUsuario, codigoLivro, texto, dataHora) VALUES (?, ?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, comentario.getCodigoUsuario());
			ps.setInt(2, comentario.getCodigoLivro());
			ps.setString(3, comentario.getTexto());
			if (comentario.getDataHora() == null)
				ps.setNull(4, Types.TIMESTAMP);
			else
				ps.setTimestamp(4, Timestamp.valueOf(comentario.getDataHora()));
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
	public boolean alterar(Comentario comentario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "UPDATE " + NOMEDATABELA + " SET codigoUsuario = ?, codigoLivro = ?, texto = ?, dataHora = ? WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, comentario.getCodigoUsuario());
			ps.setInt(2, comentario.getCodigoLivro());
			ps.setString(3, comentario.getTexto());
			if (comentario.getDataHora() == null)
				ps.setNull(4, Types.TIMESTAMP);
			else
				ps.setTimestamp(4, Timestamp.valueOf(comentario.getDataHora()));
			ps.setInt(5, comentario.getCodigo());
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
	public boolean excluir(Comentario comentario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, comentario.getCodigo());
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
	public Comentario procurarPorCodigo(Comentario comentario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, comentario.getCodigo());
			ResultSet rs = ps.executeQuery();
			Comentario obj = null;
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
	public List<Comentario> pesquisarPorLivro(int codigoLivro) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoLivro = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoLivro);
			ResultSet rs = ps.executeQuery();
			List<Comentario> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Comentario>();
		}
	}

	@Override
	public List<Comentario> pesquisarPorUsuario(int codigoUsuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoUsuario = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoUsuario);
			ResultSet rs = ps.executeQuery();
			List<Comentario> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Comentario>();
		}
	}

	@Override
	public List<Comentario> pesquisarTodos() {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			List<Comentario> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Comentario>();
		}
	}

	public List<Comentario> montarLista(ResultSet rs) throws Exception {
		List<Comentario> listObj = new ArrayList<Comentario>();
		while (rs.next()) {
			listObj.add(montarObjeto(rs));
		}
		return listObj;
	}

	private Comentario montarObjeto(ResultSet rs) throws Exception {
		Comentario obj = new Comentario();
		obj.setCodigo(rs.getInt("codigo"));
		obj.setCodigoUsuario(rs.getInt("codigoUsuario"));
		obj.setCodigoLivro(rs.getInt("codigoLivro"));
		obj.setTexto(rs.getString("texto"));
		{
			Timestamp ts = rs.getTimestamp("dataHora");
			if (ts != null) {
				obj.setDataHora(ts.toLocalDateTime());
			}
		}
		return obj;
	}
}
