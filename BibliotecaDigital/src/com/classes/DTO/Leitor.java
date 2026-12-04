package com.classes.DTO;

import com.classes.Enums.Papel;

public class Leitor extends Usuario {

	public Leitor() {
		super();
		setPapel(Papel.LEITOR);
		setBio("");
	}

	public Leitor(int codigo) {
		this();
		setCodigo(codigo);
	}

	@Override
	public boolean podeVerPainel() {
		return false;
	}
}
