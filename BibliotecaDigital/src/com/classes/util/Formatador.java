package com.classes.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class Formatador {

	public static final String FORMATO = "dd/MM/yyyy HH:mm";
	public static final String[] MESES = { "Jan", "Fev", "Mar", "Abr", "Mai", "Jun", "Jul", "Ago", "Set", "Out", "Nov", "Dez" };

	public static String data(LocalDateTime dt) {
		if (dt == null) {
			return "";
		}
		return dt.format(DateTimeFormatter.ofPattern(FORMATO));
	}

	// mes = 0 significa o ano inteiro
	public static boolean noPeriodo(LocalDateTime dt, int ano, int mes) {
		if (dt == null) {
			return false;
		}
		return dt.getYear() == ano && (mes == 0 || dt.getMonthValue() == mes);
	}
}
