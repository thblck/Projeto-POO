package com.classes.api;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

// Consulta a API publica Open Library (https://openlibrary.org/dev/docs/api/search).
// Nao precisa de chave. Exemplo: https://openlibrary.org/search.json?q=dom+casmurro&limit=5
public class OpenLibrary {

	static final String URL_BASE = "https://openlibrary.org/search.json";

	// Busca livros pelo termo (titulo, autor...). Se estiver sem internet, devolve lista vazia.
	public static List<LivroExterno> buscar(String termo, int limite) {
		try {
			String endereco = URL_BASE + "?q=" + URLEncoder.encode(termo, "UTF-8") + "&limit=" + limite
					+ "&fields=title,author_name,first_publish_year";
			HttpURLConnection conexao = (HttpURLConnection) new URL(endereco).openConnection();
			conexao.setRequestMethod("GET");
			conexao.setConnectTimeout(8000);
			conexao.setReadTimeout(8000);
			conexao.setRequestProperty("User-Agent", "BibliotecaDigital/1.0 (trabalho de POO)");
			if (conexao.getResponseCode() != 200) {
				System.err.println("Erro: Open Library respondeu " + conexao.getResponseCode());
				return new ArrayList<LivroExterno>();
			}
			BufferedReader leitor = new BufferedReader(new InputStreamReader(conexao.getInputStream(), "UTF-8"));
			StringBuilder json = new StringBuilder();
			String linha;
			while ((linha = leitor.readLine()) != null) {
				json.append(linha);
			}
			leitor.close();
			conexao.disconnect();
			return interpretar(json.toString());
		} catch (Exception e) {
			System.err.println("Erro: nao foi possivel consultar a Open Library: " + e.toString());
			return new ArrayList<LivroExterno>();
		}
	}

	// Le o JSON {"numFound":..,"docs":[{"title":"..","author_name":["..",".."],"first_publish_year":1899},...]}
	// Cada item de "docs" e um objeto simples (sem objetos dentro), entao da para separar por "},{"
	public static List<LivroExterno> interpretar(String json) {
		List<LivroExterno> lista = new ArrayList<LivroExterno>();
		int inicio = json.indexOf("\"docs\"");
		if (inicio < 0)
			return lista;
		inicio = json.indexOf('[', inicio);
		int fim = json.lastIndexOf(']');
		if (inicio < 0 || fim <= inicio)
			return lista;
		String docs = json.substring(inicio + 1, fim).trim();
		if (docs.equals(""))
			return lista;
		String[] itens = docs.split("\\},\\s*\\{");
		for (String item : itens) {
			String titulo = texto(item, "title");
			if (titulo == null)
				continue;
			LivroExterno livro = new LivroExterno();
			livro.setTitulo(titulo);
			String autor = texto(item, "author_name");
			livro.setAutor(autor == null ? "Autor desconhecido" : autor);
			livro.setAnoPublicacao(numero(item, "first_publish_year"));
			lista.add(livro);
		}
		return lista;
	}

	// Valor de texto do campo; se for lista, devolve o primeiro elemento
	private static String texto(String item, String campo) {
		int pos = item.indexOf("\"" + campo + "\"");
		if (pos < 0)
			return null;
		pos = item.indexOf(':', pos) + 1;
		while (pos < item.length() && (item.charAt(pos) == ' ' || item.charAt(pos) == '['))
			pos++;
		if (pos >= item.length() || item.charAt(pos) != '"')
			return null;
		StringBuilder sb = new StringBuilder();
		for (int i = pos + 1; i < item.length(); i++) {
			char c = item.charAt(i);
			if (c == '"')
				break;
			if (c == '\\' && i + 1 < item.length()) {
				char n = item.charAt(++i);
				if (n == 'u' && i + 4 < item.length()) {
					sb.append((char) Integer.parseInt(item.substring(i + 1, i + 5), 16));
					i += 4;
				} else if (n == 'n') {
					sb.append(' ');
				} else {
					sb.append(n);
				}
			} else {
				sb.append(c);
			}
		}
		return sb.toString();
	}

	private static int numero(String item, String campo) {
		int pos = item.indexOf("\"" + campo + "\"");
		if (pos < 0)
			return 0;
		pos = item.indexOf(':', pos) + 1;
		int fim = pos;
		while (fim < item.length() && (Character.isDigit(item.charAt(fim)) || item.charAt(fim) == ' '))
			fim++;
		try {
			return Integer.parseInt(item.substring(pos, fim).trim());
		} catch (NumberFormatException e) {
			return 0;
		}
	}
}