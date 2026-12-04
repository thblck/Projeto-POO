package com.classes.view;

import java.time.LocalDate;
import com.classes.BO.EstatisticaBO;
import com.classes.relatorio.RelatorioAdmin;
import com.classes.relatorio.RelatorioEngajamento;
import com.classes.relatorio.RelatorioLivros;
import com.classes.util.Formatador;

public class TelaAdmin {

	public static void mostrar() {
		EstatisticaBO e = new EstatisticaBO();
		int ano = LocalDate.now().getYear();

		System.out.println("\n===== PAINEL ADMINISTRATIVO =====");
		System.out.println("Total de usuarios: " + e.totalUsuarios() + " (" + e.totalLeitores() + " leitores)");
		System.out.println("Total de livros: " + e.totalLivros());
		System.out.println("  Publicados: " + e.totalPublicados());
		System.out.println("  Rascunhos: " + e.totalRascunhos());
		System.out.println("Total de capitulos: " + e.totalCapitulos());

		// Desenvolvimento da biblioteca: vetor com os livros publicados por mes
		int[] porMes = e.livrosPublicadosPorMes(ano);
		System.out.println("\nLivros publicados por mes em " + ano + ":");
		for (int i = 0; i < porMes.length; i++) {
			System.out.print("  " + Formatador.MESES[i] + ": ");
			for (int j = 0; j < porMes[i]; j++) {
				System.out.print("*");
			}
			System.out.println(" " + porMes[i]);
		}

		System.out.println("\nAvaliacoes: " + e.totalAvaliacoes() + " | nota media geral: " + e.notaMedia());
		System.out.println("\nEngajamento:");
		System.out.println("  Postagens: " + e.totalPostagens() + " | respostas: " + e.totalRespostas());
		System.out.println("  Comentarios em livros: " + e.totalComentarios());
		System.out.println("  Curtidas: " + e.totalCurtidas());
		System.out.println("  Conexoes de seguidores: " + e.totalSeguidores());
		System.out.println("  Sessoes de leitura: " + e.totalSessoesLeitura());
		System.out.println("  Horas de uso: " + e.totalMinutosDeUso() / 60);

		if (Teclado.lerInteiro("\n1 - Gerar relatorios em HTML (Google Charts) | 0 - Voltar: ") == 1) {
			System.out.println("Gerado: " + RelatorioAdmin.gerar(ano));
			System.out.println("Gerado: " + RelatorioLivros.gerar());
			System.out.println("Gerado: " + RelatorioEngajamento.gerar(ano));
		}
	}
}
