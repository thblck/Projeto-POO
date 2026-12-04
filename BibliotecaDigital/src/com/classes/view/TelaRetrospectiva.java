package com.classes.view;

import java.time.LocalDate;
import com.classes.BO.RetrospectivaBO;
import com.classes.DTO.Livro;
import com.classes.DTO.Retrospectiva;
import com.classes.DTO.Usuario;
import com.classes.relatorio.RelatorioRetrospectiva;

public class TelaRetrospectiva {

	public static void mostrar(Usuario usuario) {
		int tipo = Teclado.lerInteiro("1 - Mensal | 2 - Anual: ");
		int ano = Teclado.lerInteiro("Ano (0 = atual): ");
		if (ano == 0) {
			ano = LocalDate.now().getYear();
		}
		int mes = 0;
		if (tipo == 1) {
			do {
				mes = Teclado.lerInteiro("Mes (1 a 12): ");
			} while (mes < 1 || mes > 12);
			System.out.println("\n===== RETROSPECTIVA " + mes + "/" + ano + " =====");
		} else {
			System.out.println("\n===== RETROSPECTIVA " + ano + " =====");
		}
		Retrospectiva r = new RetrospectivaBO().gerar(usuario, ano, mes);
		System.out.println("Tempo usando o sistema: " + r.getMinutosDeUso() + " minutos");
		System.out.println("Livros concluidos: " + r.getLivrosLidos());
		if (r.getLivroMaisLido() == null)
			System.out.println("Livro mais lido: nenhuma leitura no periodo");
		else
			System.out.println("Livro mais lido: " + r.getLivroMaisLido().getTitulo() + " (" + r.getSessoesDoMaisLido() + " sessoes)");
		System.out.println("\nComparacao com outros leitores:");
		if (r.getTotalOutrosLeitores() == 0) {
			System.out.println("  Ainda nao ha outros leitores.");
		} else {
			System.out.println("  Media de livros concluidos: " + r.getMediaLivrosOutros());
			System.out.println("  Media de minutos de uso: " + r.getMediaMinutosOutros());
			System.out.println("  Voce leu mais livros que " + r.getLeitoresSuperados() + " de " + r.getTotalOutrosLeitores() + " leitores.");
		}
		System.out.println("\nRecomendacoes: " + r.getCriterioRecomendacao());
		for (Livro l : r.getRecomendados()) {
			System.out.println("  " + l.exibir());
		}
		if (Teclado.lerInteiro("\n1 - Gerar pagina HTML com graficos | 0 - Voltar: ") == 1) {
			System.out.println("Gerado: " + RelatorioRetrospectiva.gerar(r));
		}
	}
}
