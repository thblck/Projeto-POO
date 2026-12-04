package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.Conexao;
import com.classes.DTO.Curtida;
import com.interfaces.IPersistenciaCurtida;

public class CurtidaDAOMySQL implements IPersistenciaCurtida {

	final String NOMEDATABELA = "curtida";

	@Override
	public boolean inserir(Curtida curtida) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "INSERT INTO " + NOMEDATABELA + " (codigoUsuario, codigoPostagem, dataHora) VALUES (?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, curtida.getCodigoUsuario());
			ps.setInt(2, curtida.getCodigoPostagem());
			if (curtida.getDataHora() == null)
				ps.setNull(3, Types.TIMESTAMP);
			else
				ps.setTimestamp(3, Timestamp.valueOf(curtida.getDataHora()));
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
	public boolean alterar(Curtida curtida) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "UPDATE " + NOMEDATABELA + " SET codigoUsuario = ?, codigoPostagem = ?, dataHora = ? WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, curtida.getCodigoUsuario());
			ps.setInt(2, curtida.getCodigoPostagem());
			if (curtida.getDataHora() == null)
				ps.setNull(3, Types.TIMESTAMP);
			else
				ps.setTimestamp(3, Timestamp.valueOf(curtida.getDataHora()));
			ps.setInt(4, curtida.getCodigo());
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
	public boolean excluir(Curtida curtida) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, curtida.getCodigo());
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
	public Curtida procurarPorCodigo(Curtida curtida) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, curtida.getCodigo());
			ResultSet rs = ps.executeQuery();
			Curtida obj = null;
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
	public boolean existe(Curtida curtida) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoUsuario = ? AND codigoPostagem = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, curtida.getCodigoUsuario());
			ps.setInt(2, curtida.getCodigoPostagem());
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
	public List<Curtida> pesquisarPorPostagem(int codigoPostagem) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoPostagem = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoPostagem);
			ResultSet rs = ps.executeQuery();
			List<Curtida> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Curtida>();
		}
	}

	@Override
	public List<Curtida> pesquisarPorUsuario(int codigoUsuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoUsuario = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoUsuario);
			ResultSet rs = ps.executeQuery();
			List<Curtida> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Curtida>();
		}
	}

	@Override
	public List<Curtida> pesquisarTodos() {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			List<Curtida> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Curtida>();
		}
	}

	public List<Curtida> montarLista(ResultSet rs) throws Exception {
		List<Curtida> listObj = new ArrayList<Curtida>();
		while (rs.next()) {
			listObj.add(montarObjeto(rs));
		}
		return listObj;
	}

	private Curtida montarObjeto(ResultSet rs) throws Exception {
		Curtida obj = new Curtida();
		obj.setCodigo(rs.getInt("codigo"));
		obj.setCodigoUsuario(rs.getInt("codigoUsuario"));
		obj.setCodigoPostagem(rs.getInt("codigoPostagem"));
		{
			Timestamp ts = rs.getTimestamp("dataHora");
			if (ts != null) {
				obj.setDataHora(ts.toLocalDateTime());
			}
		}
		return obj;
	}
}
