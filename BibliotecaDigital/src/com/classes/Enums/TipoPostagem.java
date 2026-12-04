package com.classes.Enums;

public enum TipoPostagem {
	INFORMACAO("Informação"), PERGUNTA("Pergunta"), RESPOSTA("Resposta");

	private final String rotulo;

	TipoPostagem(String rotulo) {
		this.rotulo = rotulo;
	}

	public String getRotulo() {
		return rotulo;
	}
}
