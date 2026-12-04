package com.classes.main;

import java.util.List;
import com.classes.relatorio.RelatorioRetrospectiva;

// Gera a retrospectiva anual e a de novembro para todos os leitores
public class MainRelatorioRetrospectiva {
	public static void main(String[] args) {
		List<String> arquivos = RelatorioRetrospectiva.gerarParaTodos(2026, 11);
		for (String a : arquivos) {
			System.out.println("Gerado: " + a);
		}
	}
}
