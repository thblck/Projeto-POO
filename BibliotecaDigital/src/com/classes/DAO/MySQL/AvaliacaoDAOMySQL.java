package com.classes.DAO.MySQL;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import com.classes.Conexao.Conexao;
import com.classes.DTO.Avaliacao;
import com.interfaces.IPersistenciaAvaliacao;

public class AvaliacaoDAOMySQL implements IPersistenciaAvaliacao {

	final String NOMEDATABELA = "avaliacao";

	@Override
	public boolean inserir(Avaliacao avaliacao) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "INSERT INTO " + NOMEDATABELA + " (codigoUsuario, codigoLivro, nota, resenha, dataHora) VALUES (?, ?, ?, ?, ?);";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, avaliacao.getCodigoUsuario());
			ps.setInt(2, avaliacao.getCodigoLivro());
			ps.setInt(3, avaliacao.getNota());
			ps.setString(4, avaliacao.getResenha());
			if (avaliacao.getDataHora() == null)
				ps.setNull(5, Types.TIMESTAMP);
			else
				ps.setTimestamp(5, Timestamp.valueOf(avaliacao.getDataHora()));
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
	public boolean alterar(Avaliacao avaliacao) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "UPDATE " + NOMEDATABELA + " SET codigoUsuario = ?, codigoLivro = ?, nota = ?, resenha = ?, dataHora = ? WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, avaliacao.getCodigoUsuario());
			ps.setInt(2, avaliacao.getCodigoLivro());
			ps.setInt(3, avaliacao.getNota());
			ps.setString(4, avaliacao.getResenha());
			if (avaliacao.getDataHora() == null)
				ps.setNull(5, Types.TIMESTAMP);
			else
				ps.setTimestamp(5, Timestamp.valueOf(avaliacao.getDataHora()));
			ps.setInt(6, avaliacao.getCodigo());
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
	public boolean excluir(Avaliacao avaliacao) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, avaliacao.getCodigo());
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
	public Avaliacao procurarPorCodigo(Avaliacao avaliacao) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigo = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, avaliacao.getCodigo());
			ResultSet rs = ps.executeQuery();
			Avaliacao obj = null;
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
	public boolean existe(Avaliacao avaliacao) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoUsuario = ? AND codigoLivro = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, avaliacao.getCodigoUsuario());
			ps.setInt(2, avaliacao.getCodigoLivro());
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
	public List<Avaliacao> pesquisarPorLivro(int codigoLivro) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoLivro = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoLivro);
			ResultSet rs = ps.executeQuery();
			List<Avaliacao> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Avaliacao>();
		}
	}

	@Override
	public List<Avaliacao> pesquisarPorUsuario(int codigoUsuario) {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " WHERE codigoUsuario = ?;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ps.setInt(1, codigoUsuario);
			ResultSet rs = ps.executeQuery();
			List<Avaliacao> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Avaliacao>();
		}
	}

	@Override
	public List<Avaliacao> pesquisarTodos() {
		try {
			Connection conn = Conexao.conectar();
			String sql = "SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo;";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			List<Avaliacao> listObj = montarLista(rs);
			rs.close();
			ps.close();
			conn.close();
			return listObj;
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
			return new ArrayList<Avaliacao>();
		}
	}

	public List<Avaliacao> montarLista(ResultSet rs) throws Exception {
		List<Avaliacao> listObj = new ArrayList<Avaliacao>();
		while (rs.next()) {
			listObj.add(montarObjeto(rs));
		}
		return listObj;
	}

	private Avaliacao montarObjeto(ResultSet rs) throws Exception {
		Avaliacao obj = new Avaliacao();
		obj.setCodigo(rs.getInt("codigo"));
		obj.setCodigoUsuario(rs.getInt("codigoUsuario"));
		obj.setCodigoLivro(rs.getInt("codigoLivro"));
		obj.setNota(rs.getInt("nota"));
		obj.setResenha(rs.getString("resenha"));
		{
			Timestamp ts = rs.getTimestamp("dataHora");
			if (ts != null) {
				obj.setDataHora(ts.toLocalDateTime());
			}
		}
		return obj;
	}
}
