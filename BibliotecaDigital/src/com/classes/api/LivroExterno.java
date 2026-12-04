package com.classes.api;

// Dados de um livro vindos da API publica Open Library
public class LivroExterno {

	private String titulo;
	private String autor;
	private int anoPublicacao;

	public LivroExterno() {
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getAutor() {
		return autor;
	}

	public void setAutor(String autor) {
		this.autor = autor;
	}

	public int getAnoPublicacao() {
		return anoPublicacao;
	}

	public void setAnoPublicacao(int anoPublicacao) {
		this.anoPublicacao = anoPublicacao;
	}

	@Override
	public String toString() {
		String s = titulo + " - " + autor;
		if (anoPublicacao > 0)
			s += " (" + anoPublicacao + ")";
		return s;
	}
}