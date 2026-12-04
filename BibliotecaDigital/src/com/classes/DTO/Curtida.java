package com.classes.DTO;

import java.time.LocalDateTime;

public class Curtida {

	private int codigo;
	private int codigoUsuario;
	private int codigoPostagem;
	private LocalDateTime dataHora;

	public Curtida() {

	}

	public Curtida(int codigo) {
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

	public int getCodigoPostagem() {
		return codigoPostagem;
	}

	public void setCodigoPostagem(int codigoPostagem) {
		this.codigoPostagem = codigoPostagem;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	@Override
	public String toString() {
		return "Curtida [codigo=" + codigo + ", codigoUsuario=" + codigoUsuario + ", codigoPostagem=" + codigoPostagem + ", dataHora=" + dataHora + "]";
	}
}
