package com.classes.DTO;

import java.time.LocalDateTime;
import com.classes.Enums.TipoPostagem;
import com.interfaces.IExibivel;
import com.classes.util.Formatador;

public class Postagem implements IExibivel {

	private int codigo;
	private int codigoUsuario;
	private Integer codigoPai;
	private TipoPostagem tipo;
	private String texto;
	private LocalDateTime dataHora;

	public Postagem() {

	}

	public Postagem(int codigo) {
		setCodigo(codigo);
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public int getCodigoUsuario() {
		return codigoUsuario;
	}

	public void setCodigoUsuario(int codigoUsuario) {
		this.codigoUsuario = codigoUsuario;
	}

	public Integer getCodigoPai() {
		return codigoPai;
	}

	public void setCodigoPai(Integer codigoPai) {
		this.codigoPai = codigoPai;
	}

	public TipoPostagem getTipo() {
		return tipo;
	}

	public void setTipo(TipoPostagem tipo) {
		this.tipo = tipo;
	}

	public String getTexto() {
		return texto;
	}

	public void setTexto(String texto) {
		this.texto = texto;
	}

	public LocalDateTime getDataHora() {
		return dataHora;
	}

	public void setDataHora(LocalDateTime dataHora) {
		this.dataHora = dataHora;
	}

	@Override
	public String toString() {
		return "Postagem [codigo=" + codigo + ", codigoUsuario=" + codigoUsuario + ", codigoPai=" + codigoPai + ", tipo=" + tipo + ", texto=" + texto + ", dataHora=" + dataHora + "]";
	}

	@Override
	public String exibir() {
		return "[" + codigo + "] (" + tipo.getRotulo() + ") " + texto + "  - " + Formatador.data(dataHora);
	}
}
