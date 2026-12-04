package com.classes.DTO;

import java.time.LocalDateTime;
import com.classes.Enums.Papel;

public abstract class Usuario {

	private int codigo;
	private String nome;
	private String login;
	private String senha;
	private String bio;
	private Papel papel;
	private LocalDateTime dataCadastro;

	public Usuario() {

	}

	public Usuario(int codigo) {
		setCodigo(codigo);
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getLogin() {
		return login;
	}

	public void setLogin(String login) {
		this.login = login;
	}

	public String getSenha() {
		return senha;
	}

	public void setSenha(String senha) {
		this.senha = senha;
	}

	public String getBio() {
		return bio;
	}

	public void setBio(String bio) {
		this.bio = bio;
	}

	public Papel getPapel() {
		return papel;
	}

	public void setPapel(Papel papel) {
		this.papel = papel;
	}

	public LocalDateTime getDataCadastro() {
		return dataCadastro;
	}

	public void setDataCadastro(LocalDateTime dataCadastro) {
		this.dataCadastro = dataCadastro;
	}

	// Cada subclasse responde de um jeito (polimorfismo)
	public abstract boolean podeVerPainel();

	@Override
	public String toString() {
		return "[" + codigo + "] " + nome + " (@" + login + ")";
	}
}
