package com.classes.Enums;

public enum Papel {
	LEITOR("Leitor"), ADMINISTRADOR("Administrador");

	private final String rotulo;

	Papel(String rotulo) {
		this.rotulo = rotulo;
	}

	public String getRotulo() {
		return rotulo;
	}
}
