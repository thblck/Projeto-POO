package com.classes.Enums;

public enum Genero {
	ROMANCE("Romance"), FANTASIA("Fantasia"), FICCAO_CIENTIFICA("Ficção científica"), TERROR("Terror"), POESIA("Poesia"), BIOGRAFIA("Biografia"), TECNOLOGIA("Tecnologia"), OUTRO("Outro");

	private final String rotulo;

	Genero(String rotulo) {
		this.rotulo = rotulo;
	}

	public String getRotulo() {
		return rotulo;
	}
}
