package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.Conexao;
import com.classes.DTO.Postagem;
import com.classes.Enums.TipoPostagem;
import com.interfaces.IPersistenciaPostagem;

public class PostagemDAOMySQL implements IPersistenciaPostagem {

	final String NOMEDATABELA = "postagem";

	@Override
	public boolean inserir(Postagem postagem) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "INSERT INTO " + NOMEDATABELA + " (codigoUsuario, codigoPai, tipo, texto, dataHora) VALUES (?, ?, ?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, postagem.getCodigoUsuario());
			if (postagem.getCodigoPai() == null)
				ps.setNull(2, Types.INTEGER);
			else
				ps.setInt(2, postagem.getCodigoPai());
			ps.setString(3, postagem.getTipo().name());
			ps.setString(4, postagem.getTexto());
			if (postagem.getDataHora() == null)
				ps.setNull(5, Types.TIMESTAMP);
			else
				ps.setTimestamp(5, Timestamp.valueOf(postagem.getDataHora()));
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
	public boolean alterar(Postagem postagem) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "UPDATE " + NOMEDATABELA + " SET codigoUsuario = ?, codigoPai = ?, tipo = ?, texto = ?, dataHora = ? WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, postagem.getCodigoUsuario());
			if (postagem.getCodigoPai() == null)
				ps.setNull(2, Types.INTEGER);
			else
				ps.setInt(2, postagem.getCodigoPai());
			ps.setString(3, postagem.getTipo().name());
			ps.setString(4, postagem.getTexto());
			if (postagem.getDataHora() == null)
				ps.setNull(5, Types.TIMESTAMP);
			else
				ps.setTimestamp(5, Timestamp.valueOf(postagem.getDataHora()));
			ps.setInt(6, postagem.getCodigo());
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
	public boolean excluir(Postagem postagem) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, postagem.getCodigo());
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
	public Postagem procurarPorCodigo(Postagem postagem) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, postagem.getCodigo());
			ResultSet rs = ps.executeQuery();
			Postagem obj = null;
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
	public List<Postagem> pesquisarPorPai(int codigoPai) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoPai = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoPai);
			ResultSet rs = ps.executeQuery();
			List<Postagem> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Postagem>();
		}
	}

	@Override
	public List<Postagem> pesquisarPorUsuario(int codigoUsuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoUsuario = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoUsuario);
			ResultSet rs = ps.executeQuery();
			List<Postagem> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Postagem>();
		}
	}

	@Override
	public List<Postagem> pesquisarTodos() {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			List<Postagem> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Postagem>();
		}
	}

	public List<Postagem> montarLista(ResultSet rs) throws Exception {
		List<Postagem> listObj = new ArrayList<Postagem>();
		while (rs.next()) {
			listObj.add(montarObjeto(rs));
		}
		return listObj;
	}

	private Postagem montarObjeto(ResultSet rs) throws Exception {
		Postagem obj = new Postagem();
		obj.setCodigo(rs.getInt("codigo"));
		obj.setCodigoUsuario(rs.getInt("codigoUsuario"));
		{
			int valor = rs.getInt("codigoPai");
			obj.setCodigoPai(rs.wasNull() ? null : valor);
		}
		for (TipoPostagem item : TipoPostagem.values()) {
			if (item.name().equals(rs.getString("tipo"))) {
				obj.setTipo(item);
			}
		}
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
