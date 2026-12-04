package com.classes.DTO;

import java.util.ArrayList;
import java.util.List;
import com.classes.Enums.Genero;

// DTO que leva os numeros da retrospectiva de uma camada para outra (mes = 0: retrospectiva anual)
public class Retrospectiva {

	private Usuario usuario;
	private int ano;
	private int mes;
	private long minutosDeUso;
	private int livrosLidos;
	private Livro livroMaisLido;
	private int sessoesDoMaisLido;
	private Genero generoPreferido;
	private float mediaLivrosOutros;
	private float mediaMinutosOutros;
	private int leitoresSuperados;
	private int totalOutrosLeitores;
	private int posicao;
	private int[] livrosPorMes = new int[12];
	private int[] minutosPorMes = new int[12];
	private int[] sessoesPorGenero;
	private List<Livro> recomendados = new ArrayList<Livro>();
	private String criterioRecomendacao;

	public Usuario getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}

	public int getAno() {
		return ano;
	}

	public void setAno(int ano) {
		this.ano = ano;
	}

	public int getMes() {
		return mes;
	}

	public void setMes(int mes) {
		this.mes = mes;
	}

	public long getMinutosDeUso() {
		return minutosDeUso;
	}

	public void setMinutosDeUso(long minutosDeUso) {
		this.minutosDeUso = minutosDeUso;
	}

	public int getLivrosLidos() {
		return livrosLidos;
	}

	public void setLivrosLidos(int livrosLidos) {
		this.livrosLidos = livrosLidos;
	}

	public Livro getLivroMaisLido() {
		return livroMaisLido;
	}

	public void setLivroMaisLido(Livro livroMaisLido) {
		this.livroMaisLido = livroMaisLido;
	}

	public int getSessoesDoMaisLido() {
		return sessoesDoMaisLido;
	}

	public void setSessoesDoMaisLido(int sessoesDoMaisLido) {
		this.sessoesDoMaisLido = sessoesDoMaisLido;
	}

	public Genero getGeneroPreferido() {
		return generoPreferido;
	}

	public void setGeneroPreferido(Genero generoPreferido) {
		this.generoPreferido = generoPreferido;
	}

	public float getMediaLivrosOutros() {
		return mediaLivrosOutros;
	}

	public void setMediaLivrosOutros(float mediaLivrosOutros) {
		this.mediaLivrosOutros = mediaLivrosOutros;
	}

	public float getMediaMinutosOutros() {
		return mediaMinutosOutros;
	}

	public void setMediaMinutosOutros(float mediaMinutosOutros) {
		this.mediaMinutosOutros = mediaMinutosOutros;
	}

	public int getLeitoresSuperados() {
		return leitoresSuperados;
	}

	public void setLeitoresSuperados(int leitoresSuperados) {
		this.leitoresSuperados = leitoresSuperados;
	}

	public int getTotalOutrosLeitores() {
		return totalOutrosLeitores;
	}

	public void setTotalOutrosLeitores(int totalOutrosLeitores) {
		this.totalOutrosLeitores = totalOutrosLeitores;
	}

	public int getPosicao() {
		return posicao;
	}

	public void setPosicao(int posicao) {
		this.posicao = posicao;
	}

	public int[] getLivrosPorMes() {
		return livrosPorMes;
	}

	public void setLivrosPorMes(int[] livrosPorMes) {
		this.livrosPorMes = livrosPorMes;
	}

	public int[] getMinutosPorMes() {
		return minutosPorMes;
	}

	public void setMinutosPorMes(int[] minutosPorMes) {
		this.minutosPorMes = minutosPorMes;
	}

	public int[] getSessoesPorGenero() {
		return sessoesPorGenero;
	}

	public void setSessoesPorGenero(int[] sessoesPorGenero) {
		this.sessoesPorGenero = sessoesPorGenero;
	}

	public List<Livro> getRecomendados() {
		return recomendados;
	}

	public void setRecomendados(List<Livro> recomendados) {
		this.recomendados = recomendados;
	}

	public String getCriterioRecomendacao() {
		return criterioRecomendacao;
	}

	public void setCriterioRecomendacao(String criterioRecomendacao) {
		this.criterioRecomendacao = criterioRecomendacao;
	}
}
