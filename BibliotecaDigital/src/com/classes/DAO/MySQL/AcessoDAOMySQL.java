package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.Conexao;
import com.classes.DTO.Acesso;
import com.interfaces.IPersistenciaAcesso;

public class AcessoDAOMySQL implements IPersistenciaAcesso {

	final String NOMEDATABELA = "acesso";

	@Override
	public boolean inserir(Acesso acesso) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "INSERT INTO " + NOMEDATABELA + " (codigoUsuario, inicio, fim) VALUES (?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, acesso.getCodigoUsuario());
			if (acesso.getInicio() == null)
				ps.setNull(2, Types.TIMESTAMP);
			else
				ps.setTimestamp(2, Timestamp.valueOf(acesso.getInicio()));
			if (acesso.getFim() == null)
				ps.setNull(3, Types.TIMESTAMP);
			else
				ps.setTimestamp(3, Timestamp.valueOf(acesso.getFim()));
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
	public boolean alterar(Acesso acesso) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "UPDATE " + NOMEDATABELA + " SET codigoUsuario = ?, inicio = ?, fim = ? WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, acesso.getCodigoUsuario());
			if (acesso.getInicio() == null)
				ps.setNull(2, Types.TIMESTAMP);
			else
				ps.setTimestamp(2, Timestamp.valueOf(acesso.getInicio()));
			if (acesso.getFim() == null)
				ps.setNull(3, Types.TIMESTAMP);
			else
				ps.setTimestamp(3, Timestamp.valueOf(acesso.getFim()));
			ps.setInt(4, acesso.getCodigo());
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
	public boolean excluir(Acesso acesso) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, acesso.getCodigo());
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
	public Acesso procurarPorCodigo(Acesso acesso) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, acesso.getCodigo());
			ResultSet rs = ps.executeQuery();
			Acesso obj = null;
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
	public List<Acesso> pesquisarPorUsuario(int codigoUsuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoUsuario = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoUsuario);
			ResultSet rs = ps.executeQuery();
			List<Acesso> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Acesso>();
		}
	}

	@Override
	public List<Acesso> pesquisarTodos() {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			List<Acesso> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Acesso>();
		}
	}

	public List<Acesso> montarLista(ResultSet rs) throws Exception {
		List<Acesso> listObj = new ArrayList<Acesso>();
		while (rs.next()) {
			listObj.add(montarObjeto(rs));
		}
		return listObj;
	}

	private Acesso montarObjeto(ResultSet rs) throws Exception {
		Acesso obj = new Acesso();
		obj.setCodigo(rs.getInt("codigo"));
		obj.setCodigoUsuario(rs.getInt("codigoUsuario"));
		{
			Timestamp ts = rs.getTimestamp("inicio");
			if (ts != null) {
				obj.setInicio(ts.toLocalDateTime());
			}
		}
		{
			Timestamp ts = rs.getTimestamp("fim");
			if (ts != null) {
				obj.setFim(ts.toLocalDateTime());
			}
		}
		return obj;
	}
}
