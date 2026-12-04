package com.classes.DTO;

import com.classes.Enums.Papel;

public class Administrador extends Usuario {

	public Administrador() {
		super();
		setPapel(Papel.ADMINISTRADOR);
		setBio("");
	}

	public Administrador(int codigo) {
		this();
		setCodigo(codigo);
	}

	@Override
	public boolean podeVerPainel() {
		return true;
	}
}
