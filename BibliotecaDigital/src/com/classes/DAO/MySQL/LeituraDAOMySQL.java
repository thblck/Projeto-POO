package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.Conexao;
import com.classes.DTO.Leitura;
import com.interfaces.IPersistenciaLeitura;

public class LeituraDAOMySQL implements IPersistenciaLeitura {

	final String NOMEDATABELA = "leitura";

	@Override
	public boolean inserir(Leitura leitura) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "INSERT INTO " + NOMEDATABELA + " (codigoUsuario, codigoLivro, inicio, fim, ultimoCapitulo, concluiu) VALUES (?, ?, ?, ?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, leitura.getCodigoUsuario());
			ps.setInt(2, leitura.getCodigoLivro());
			if (leitura.getInicio() == null)
				ps.setNull(3, Types.TIMESTAMP);
			else
				ps.setTimestamp(3, Timestamp.valueOf(leitura.getInicio()));
			if (leitura.getFim() == null)
				ps.setNull(4, Types.TIMESTAMP);
			else
				ps.setTimestamp(4, Timestamp.valueOf(leitura.getFim()));
			ps.setInt(5, leitura.getUltimoCapitulo());
			ps.setInt(6, leitura.getConcluiu());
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
	public boolean alterar(Leitura leitura) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "UPDATE " + NOMEDATABELA + " SET codigoUsuario = ?, codigoLivro = ?, inicio = ?, fim = ?, ultimoCapitulo = ?, concluiu = ? WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, leitura.getCodigoUsuario());
			ps.setInt(2, leitura.getCodigoLivro());
			if (leitura.getInicio() == null)
				ps.setNull(3, Types.TIMESTAMP);
			else
				ps.setTimestamp(3, Timestamp.valueOf(leitura.getInicio()));
			if (leitura.getFim() == null)
				ps.setNull(4, Types.TIMESTAMP);
			else
				ps.setTimestamp(4, Timestamp.valueOf(leitura.getFim()));
			ps.setInt(5, leitura.getUltimoCapitulo());
			ps.setInt(6, leitura.getConcluiu());
			ps.setInt(7, leitura.getCodigo());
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
	public boolean excluir(Leitura leitura) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, leitura.getCodigo());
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
	public Leitura procurarPorCodigo(Leitura leitura) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, leitura.getCodigo());
			ResultSet rs = ps.executeQuery();
			Leitura obj = null;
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
	public List<Leitura> pesquisarPorUsuario(int codigoUsuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoUsuario = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoUsuario);
			ResultSet rs = ps.executeQuery();
			List<Leitura> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Leitura>();
		}
	}

	@Override
	public List<Leitura> pesquisarPorLivro(int codigoLivro) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoLivro = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoLivro);
			ResultSet rs = ps.executeQuery();
			List<Leitura> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Leitura>();
		}
	}

	@Override
	public List<Leitura> pesquisarTodos() {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			List<Leitura> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Leitura>();
		}
	}

	public List<Leitura> montarLista(ResultSet rs) throws Exception {
		List<Leitura> listObj = new ArrayList<Leitura>();
		while (rs.next()) {
			listObj.add(montarObjeto(rs));
		}
		return listObj;
	}

	private Leitura montarObjeto(ResultSet rs) throws Exception {
		Leitura obj = new Leitura();
		obj.setCodigo(rs.getInt("codigo"));
		obj.setCodigoUsuario(rs.getInt("codigoUsuario"));
		obj.setCodigoLivro(rs.getInt("codigoLivro"));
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
		obj.setUltimoCapitulo(rs.getInt("ultimoCapitulo"));
		obj.setConcluiu(rs.getInt("concluiu"));
		return obj;
	}
}
