package com.classes.DTO;

import com.interfaces.IExibivel;
import com.classes.util.Formatador;

public class Capitulo implements IExibivel {

	private int codigo;
	private int codigoLivro;
	private int numero;
	private String titulo;
	private String texto;

	public Capitulo() {

	}

	public Capitulo(int codigo) {
		setCodigo(codigo);
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public int getCodigoLivro() {
		return codigoLivro;
	}

	public void setCodigoLivro(int codigoLivro) {
		this.codigoLivro = codigoLivro;
	}

	public int getNumero() {
		return numero;
	}

	public void setNumero(int numero) {
		this.numero = numero;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	@Override
	public String toString() {
		return "Capitulo [codigo=" + codigo + ", codigoLivro=" + codigoLivro + ", numero=" + numero + ", titulo=" + titulo + ", texto=" + texto + "]";
	}

	@Override
	public String exibir() {
		return "Capitulo " + numero + ": " + titulo;
	}
}
