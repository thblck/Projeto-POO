package com.classes.DTO;

import java.time.LocalDateTime;

public class Leitura {

	private int codigo;
	private int codigoUsuario;
	private int codigoLivro;
	private LocalDateTime inicio;
	private LocalDateTime fim;
	private int ultimoCapitulo;
	private int concluiu;

	public Leitura() {

	}

	public Leitura(int codigo) {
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

	public int getUltimoCapitulo() {
		return ultimoCapitulo;
	}

	public void setUltimoCapitulo(int ultimoCapitulo) {
		this.ultimoCapitulo = ultimoCapitulo;
	}

	public int getConcluiu() {
		return concluiu;
	}

	public void setConcluiu(int concluiu) {
		this.concluiu = concluiu;
	}

	@Override
	public String toString() {
		return "Leitura [codigo=" + codigo + ", codigoUsuario=" + codigoUsuario + ", codigoLivro=" + codigoLivro + ", inicio=" + inicio + ", fim=" + fim + ", ultimoCapitulo=" + ultimoCapitulo + ", concluiu=" + concluiu + "]";
	}
}
