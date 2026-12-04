package com.classes.DTO;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;
import com.classes.Enums.Genero;
import com.classes.Enums.StatusLivro;
import com.interfaces.IExibivel;
import com.classes.util.Formatador;

public class Livro implements IExibivel {

	private int codigo;
	private int codigoAutor;
	private String titulo;
	private Genero genero;
	private String descricao;
	private StatusLivro status;
	private LocalDateTime dataPublicacao;
	// Composicao: o capitulo so existe dentro de um livro
	private List<Capitulo> capitulos = new ArrayList<Capitulo>();

	public Livro() {

	}

	public Livro(int codigo) {
		setCodigo(codigo);
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public int getCodigoAutor() {
		return codigoAutor;
	}

	public void setCodigoAutor(int codigoAutor) {
		this.codigoAutor = codigoAutor;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public Genero getGenero() {
		return genero;
	}

	public void setGenero(Genero genero) {
		this.genero = genero;
	}

	public String getDescricao() {
		return descricao;
	}

	public void setDescricao(String descricao) {
		this.descricao = descricao;
	}

	public StatusLivro getStatus() {
		return status;
	}

	public void setStatus(StatusLivro status) {
		this.status = status;
	}

	public LocalDateTime getDataPublicacao() {
		return dataPublicacao;
	}

	public void setDataPublicacao(LocalDateTime dataPublicacao) {
		this.dataPublicacao = dataPublicacao;
	}

	public List<Capitulo> getCapitulos() {
		return capitulos;
	}

	public void setCapitulos(List<Capitulo> capitulos) {
		this.capitulos = capitulos;
	}

	@Override
	public String toString() {
		return "Livro [codigo=" + codigo + ", codigoAutor=" + codigoAutor + ", titulo=" + titulo + ", genero=" + genero + ", descricao=" + descricao + ", status=" + status + ", dataPublicacao=" + dataPublicacao + "]";
	}

	@Override
	public String exibir() {
		return "[" + codigo + "] " + titulo + " | " + genero.getRotulo() + " | " + status.getRotulo();
	}
}
