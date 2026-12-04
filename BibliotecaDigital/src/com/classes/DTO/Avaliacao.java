package com.classes.DTO;

import java.time.LocalDateTime;
import com.interfaces.IExibivel;
import com.classes.util.Formatador;

public class Avaliacao implements IExibivel {

	private int codigo;
	private int codigoUsuario;
	private int codigoLivro;
	private int nota;
	private String resenha;
	private LocalDateTime dataHora;

	public Avaliacao() {

	}

	public Avaliacao(int codigo) {
		setCodigo(codigo);
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public int getCodigoUsuario() {
		return codigoUsuario;
	}

	public void setCodigoUsuario(int codigoUsuario) {
		this.codigoUsuario = codigoUsuario;
	}

	public int getCodigoLivro() {
		return codigoLivro;
	}

	public void setCodigoLivro(int codigoLivro) {
		this.codigoLivro = codigoLivro;
	}

	public int getNota() {
		return nota;
	}

	public void setNota(int nota) {
		this.nota = nota;
	}

	public String getResenha() {
		return resenha;
	}

	public void setResenha(String resenha) {
		this.resenha = resenha;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	@Override
	public String toString() {
		return "Avaliacao [codigo=" + codigo + ", codigoUsuario=" + codigoUsuario + ", codigoLivro=" + codigoLivro + ", nota=" + nota + ", resenha=" + resenha + ", dataHora=" + dataHora + "]";
	}

	@Override
	public String exibir() {
		return "Nota " + nota + "/5: " + resenha + "  - " + Formatador.data(dataHora);
	}
}
