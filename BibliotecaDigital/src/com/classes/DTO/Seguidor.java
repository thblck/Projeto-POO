package com.classes.DTO;

import java.time.LocalDateTime;

public class Seguidor {

	private int codigo;
	private int codigoSeguidor;
	private int codigoSeguido;
	private LocalDateTime dataHora;

	public Seguidor() {

	}

	public Seguidor(int codigo) {
		setCodigo(codigo);
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public int getCodigoSeguidor() {
		return codigoSeguidor;
	}

	public void setCodigoSeguidor(int codigoSeguidor) {
		this.codigoSeguidor = codigoSeguidor;
	}

	public int getCodigoSeguido() {
		return codigoSeguido;
	}

	public void setCodigoSeguido(int codigoSeguido) {
		this.codigoSeguido = codigoSeguido;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	@Override
	public String toString() {
		return "Seguidor [codigo=" + codigo + ", codigoSeguidor=" + codigoSeguidor + ", codigoSeguido=" + codigoSeguido + ", dataHora=" + dataHora + "]";
	}
}
