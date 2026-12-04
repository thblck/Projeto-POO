package com.classes.DTO;

import java.time.LocalDateTime;

public class Acesso {

	private int codigo;
	private int codigoUsuario;
	private LocalDateTime inicio;
	private LocalDateTime fim;

	public Acesso() {

	}

	public Acesso(int codigo) {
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

	public LocalDateTime getInicio() {
		return inicio;
	}

	public void setInicio(LocalDateTime inicio) {
		this.inicio = inicio;
	}

	public LocalDateTime getFim() {
		return fim;
	}

	public void setFim(LocalDateTime fim) {
		this.fim = fim;
	}

	@Override
	public String toString() {
		return "Acesso [codigo=" + codigo + ", codigoUsuario=" + codigoUsuario + ", inicio=" + inicio + ", fim=" + fim + "]";
	}
}
