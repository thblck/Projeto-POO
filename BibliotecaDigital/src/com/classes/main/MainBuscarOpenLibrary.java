package com.classes.main;

import java.util.List;
import com.classes.api.LivroExterno;
import com.classes.api.OpenLibrary;
import com.classes.view.Teclado;

// Aplicacao que consulta a API publica Open Library e lista os livros encontrados
public class MainBuscarOpenLibrary {
	public static void main(String[] args) {
		String termo = Teclado.lerTexto("Buscar livro (titulo ou autor): ");
		List<LivroExterno> livros = OpenLibrary.buscar(termo, 5);
		if (livros.isEmpty()) {
			System.out.println("Nenhum livro encontrado (ou sem acesso a internet).");
			return;
		}
		for (int i = 0; i < livros.size(); i++) {
			System.out.println((i + 1) + " - " + livros.get(i));
		}
	}
}