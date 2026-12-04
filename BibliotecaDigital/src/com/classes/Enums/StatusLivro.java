package com.classes.Enums;

public enum StatusLivro {
	RASCUNHO("Rascunho"), PUBLICADO("Publicado");

	private final String rotulo;

	StatusLivro(String rotulo) {
		this.rotulo = rotulo;
	}

	public String getRotulo() {
		return rotulo;
	}
}
