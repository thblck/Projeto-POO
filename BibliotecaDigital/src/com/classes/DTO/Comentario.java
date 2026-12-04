package com.classes.DTO;

import java.time.LocalDateTime;
import com.interfaces.IExibivel;
import com.classes.util.Formatador;

public class Comentario implements IExibivel {

	private int codigo;
	private int codigoUsuario;
	private int codigoLivro;
	private String texto;
	private LocalDateTime dataHora;

	public Comentario() {

	}

	public Comentario(int codigo) {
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

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	@Override
	public String toString() {
		return "Comentario [codigo=" + codigo + ", codigoUsuario=" + codigoUsuario + ", codigoLivro=" + codigoLivro + ", texto=" + texto + ", dataHora=" + dataHora + "]";
	}

	@Override
	public String exibir() {
		return texto + "  - " + Formatador.data(dataHora);
	}
}
