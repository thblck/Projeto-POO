package com.classes.main;

import java.util.ArrayList;
import java.util.List;
import com.classes.relatorio.RelatorioAdmin;
import com.classes.relatorio.RelatorioEngajamento;
import com.classes.relatorio.RelatorioIndice;
import com.classes.relatorio.RelatorioLivros;
import com.classes.relatorio.RelatorioRetrospectiva;

// Gera todos os relatorios na pasta relatorios/ e uma pagina index.html com os links
public class MainGerarTodosRelatorios {
	public static void main(String[] args) {
		List<String> arquivos = new ArrayList<String>();
		arquivos.add(RelatorioAdmin.gerar(2026));
		arquivos.add(RelatorioLivros.gerar());
		arquivos.add(RelatorioEngajamento.gerar(2026));
		arquivos.addAll(RelatorioRetrospectiva.gerarParaTodos(2026, 11));
		for (String a : arquivos) {
			System.out.println("Gerado: " + a);
		}
		System.out.println("Abra: " + RelatorioIndice.gerar(arquivos));
	}
}
