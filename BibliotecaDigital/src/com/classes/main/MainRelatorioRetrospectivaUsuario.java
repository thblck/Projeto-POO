package com.classes.main;

import com.classes.Fabrica;
import com.classes.BO.RetrospectivaBO;
import com.classes.DTO.Usuario;
import com.classes.relatorio.RelatorioRetrospectiva;
import com.classes.view.Teclado;

// Pergunta o login, o ano e o mes e gera a retrospectiva daquele usuario
public class MainRelatorioRetrospectivaUsuario {
	public static void main(String[] args) {
		Usuario usuario = Fabrica.usuarioBO().procurarPorLogin(Teclado.lerTexto("Login: "));
		if (usuario == null) {
			System.out.println("Usuario nao encontrado.");
			return;
		}
		int ano = Teclado.lerInteiro("Ano: ");
		int mes = Teclado.lerInteiro("Mes (1 a 12, 0 = ano inteiro): ");
		System.out.println("Gerado: " + RelatorioRetrospectiva.gerar(new RetrospectivaBO().gerar(usuario, ano, mes)));
	}
}
