package com.classes.relatorio;

import java.util.ArrayList;
import java.util.List;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;

// Pagina inicial com links para todos os relatorios gerados
public class RelatorioIndice {

	public static String gerar(List<String> arquivos) {
		String caminho = "relatorios/index.html";
		try {
			new File("relatorios").mkdirs();
			Writer w = new OutputStreamWriter(new FileOutputStream(caminho), "UTF-8");
			w.write("<!DOCTYPE html><html lang=\"pt-BR\"><head><meta charset=\"utf-8\"><title>Relatorios</title>");
			w.write("<style>body{font-family:Segoe UI,Arial,sans-serif;max-width:720px;margin:32px auto;padding:0 16px}li{margin:6px 0}</style></head><body>");
			w.write("<h1>Biblioteca Digital - Relatorios</h1><ul>");
			for (String a : arquivos) {
				String nome = a.substring(a.indexOf('/') + 1);
				w.write("<li><a href=\"" + nome + "\">" + nome + "</a></li>");
			}
			w.write("</ul></body></html>");
			w.close();
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
		}
		return caminho;
	}
}
