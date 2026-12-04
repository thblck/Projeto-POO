package com.classes.view;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Teclado {

	private static final Scanner entrada = new Scanner(System.in);

	public static String lerTexto(String pergunta) {
		System.out.print(pergunta);
		return entrada.nextLine();
	}

	// Repete a pergunta ate o usuario digitar um numero inteiro
	public static int lerInteiro(String pergunta) {
		while (true) {
			System.out.print(pergunta);
			try {
				int numero = entrada.nextInt();
				entrada.nextLine();
				return numero;
			} catch (InputMismatchException e) {
				entrada.nextLine();
				System.out.println("Digite um numero inteiro.");
			}
		}
	}

	// Le varias linhas ate o usuario digitar FIM
	public static String lerVariasLinhas(String pergunta) {
		System.out.println(pergunta + " (digite FIM em uma linha para terminar)");
		String texto = "";
		String linha = entrada.nextLine();
		while (!linha.equals("FIM")) {
			texto = texto + linha + "\n";
			linha = entrada.nextLine();
		}
		return texto;
	}
}
