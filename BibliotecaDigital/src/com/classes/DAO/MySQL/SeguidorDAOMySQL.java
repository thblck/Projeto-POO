package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.Conexao;
import com.classes.DTO.Seguidor;
import com.interfaces.IPersistenciaSeguidor;

public class SeguidorDAOMySQL implements IPersistenciaSeguidor {

	final String NOMEDATABELA = "seguidor";

	@Override
	public boolean inserir(Seguidor seguidor) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "INSERT INTO " + NOMEDATABELA + " (codigoSeguidor, codigoSeguido, dataHora) VALUES (?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, seguidor.getCodigoSeguidor());
			ps.setInt(2, seguidor.getCodigoSeguido());
			if (seguidor.getDataHora() == null)
				ps.setNull(3, Types.TIMESTAMP);
			else
				ps.setTimestamp(3, Timestamp.valueOf(seguidor.getDataHora()));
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
	public boolean alterar(Seguidor seguidor) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "UPDATE " + NOMEDATABELA + " SET codigoSeguidor = ?, codigoSeguido = ?, dataHora = ? WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, seguidor.getCodigoSeguidor());
			ps.setInt(2, seguidor.getCodigoSeguido());
			if (seguidor.getDataHora() == null)
				ps.setNull(3, Types.TIMESTAMP);
			else
				ps.setTimestamp(3, Timestamp.valueOf(seguidor.getDataHora()));
			ps.setInt(4, seguidor.getCodigo());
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
	public boolean excluir(Seguidor seguidor) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, seguidor.getCodigo());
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
	public Seguidor procurarPorCodigo(Seguidor seguidor) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, seguidor.getCodigo());
			ResultSet rs = ps.executeQuery();
			Seguidor obj = null;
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
	public boolean existe(Seguidor seguidor) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoSeguidor = ? AND codigoSeguido = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, seguidor.getCodigoSeguidor());
			ps.setInt(2, seguidor.getCodigoSeguido());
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
	public List<Seguidor> pesquisarPorSeguido(int codigoSeguido) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoSeguido = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoSeguido);
			ResultSet rs = ps.executeQuery();
			List<Seguidor> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Seguidor>();
		}
	}

	@Override
	public List<Seguidor> pesquisarPorSeguidor(int codigoSeguidor) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoSeguidor = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoSeguidor);
			ResultSet rs = ps.executeQuery();
			List<Seguidor> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Seguidor>();
		}
	}

	@Override
	public List<Seguidor> pesquisarTodos() {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			List<Seguidor> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Seguidor>();
		}
	}

	public List<Seguidor> montarLista(ResultSet rs) throws Exception {
		List<Seguidor> listObj = new ArrayList<Seguidor>();
		while (rs.next()) {
			listObj.add(montarObjeto(rs));
		}
		return listObj;
	}

	private Seguidor montarObjeto(ResultSet rs) throws Exception {
		Seguidor obj = new Seguidor();
		obj.setCodigo(rs.getInt("codigo"));
		obj.setCodigoSeguidor(rs.getInt("codigoSeguidor"));
		obj.setCodigoSeguido(rs.getInt("codigoSeguido"));
		{
			Timestamp ts = rs.getTimestamp("dataHora");
			if (ts != null) {
				obj.setDataHora(ts.toLocalDateTime());
			}
		}
		return obj;
	}
}
