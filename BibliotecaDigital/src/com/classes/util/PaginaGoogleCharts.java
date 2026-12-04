package com.classes.util;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

// Monta uma pagina HTML que usa o Google Charts (precisa de internet ao abrir a pagina)
public class PaginaGoogleCharts {

	private String titulo;
	private String subtitulo;
	private StringBuilder indicadores = new StringBuilder();
	private StringBuilder corpo = new StringBuilder();
	private StringBuilder script = new StringBuilder();
	private boolean gradeAberta = false;
	private int contador = 0;

	public PaginaGoogleCharts(String titulo, String subtitulo) {
		this.titulo = titulo;
		this.subtitulo = subtitulo;
	}

	public void addIndicador(String rotulo, String valor) {
		indicadores.append("<div class=\"indicador\"><span>").append(escapaHtml(rotulo)).append("</span><b>")
				.append(escapaHtml(valor)).append("</b></div>\n");
	}

	public void addSecao(String nome) {
		fechaGrade();
		corpo.append("<h2>").append(escapaHtml(nome)).append("</h2>\n<div class=\"grade\">\n");
		gradeAberta = true;
	}

	// tipo: ColumnChart, BarChart, LineChart, PieChart ou Table
	public void addGrafico(String tipo, String nome, String[] cabecalho, List<Object[]> linhas) {
		if (!gradeAberta) {
			addSecao("Dados");
		}
		if (linhas.size() == 0) {
			corpo.append("<div class=\"cartao\"><h3>").append(escapaHtml(nome)).append("</h3><p>Sem dados no periodo.</p></div>\n");
			return;
		}
		contador++;
		String id = "g" + contador;
		corpo.append("<div class=\"cartao").append(tipo.equals("Table") ? " larga" : "").append("\"><div id=\"")
				.append(id).append("\"></div></div>\n");
		StringBuilder dados = new StringBuilder("[");
		dados.append(valores(cabecalho));
		for (Object[] linha : linhas) {
			dados.append(",").append(valores(linha));
		}
		dados.append("]");
		String opcoes = "title:" + texto(nome) + ",legend:{position:'bottom'},colors:CORES,height:300";
		if (tipo.equals("PieChart")) {
			opcoes += ",pieHole:0.4";
		} else if (tipo.equals("Table")) {
			opcoes = "width:'100%',allowHtml:false";
		} else {
			opcoes += ",vAxis:{minValue:0},hAxis:{minValue:0}";
		}
		script.append("var d").append(contador).append(" = google.visualization.arrayToDataTable(").append(dados)
				.append(");\n");
		if (tipo.equals("Table")) {
			script.append("document.getElementById('").append(id).append("').innerHTML = '<h3>")
					.append(escapaJs(escapaHtml(nome))).append("</h3><div id=\"t").append(contador).append("\"></div>';\n");
			id = "t" + contador;
		}
		script.append("new google.visualization.").append(tipo).append("(document.getElementById('").append(id)
				.append("')).draw(d").append(contador).append(", {").append(opcoes).append("});\n");
	}

	public void salvar(String caminho) {
		fechaGrade();
		File arquivo = new File(caminho);
		if (arquivo.getParentFile() != null) {
			arquivo.getParentFile().mkdirs();
		}
		try {
			Writer w = new OutputStreamWriter(new FileOutputStream(arquivo), "UTF-8");
			w.write("<!DOCTYPE html>\n<html lang=\"pt-BR\">\n<head>\n<meta charset=\"utf-8\">\n");
			w.write("<meta name=\"viewport\" content=\"width=device-width, initial-scale=1\">\n");
			w.write("<title>" + escapaHtml(titulo) + "</title>\n<style>\n" + ESTILO + "</style>\n");
			w.write("<script src=\"https://www.gstatic.com/charts/loader.js\"></script>\n<script>\n");
			w.write("var CORES = ['#2f6fed','#f59e0b','#10b981','#ef4444','#8b5cf6','#06b6d4','#84cc16','#ec4899'];\n");
			w.write("google.charts.load('current', {packages: ['corechart', 'table']});\n");
			w.write("google.charts.setOnLoadCallback(desenhar);\n");
			w.write("function desenhar() {\n" + script + "}\n</script>\n</head>\n<body>\n<main>\n");
			w.write("<header><h1>" + escapaHtml(titulo) + "</h1><p>" + escapaHtml(subtitulo) + "</p></header>\n");
			if (indicadores.length() > 0) {
				w.write("<section class=\"indicadores\">\n" + indicadores + "</section>\n");
			}
			w.write(corpo.toString());
			w.write("</main>\n</body>\n</html>\n");
			w.close();
		} catch (Exception e) {
			System.err.println("Erro: " + e.toString());
			e.printStackTrace();
		}
	}

	// ---------- auxiliares para montar as linhas dos graficos
	public static List<Object[]> serieMensal(int[]... series) {
		List<Object[]> linhas = new ArrayList<Object[]>();
		for (int m = 0; m < 12; m++) {
			Object[] linha = new Object[series.length + 1];
			linha[0] = Formatador.MESES[m];
			for (int s = 0; s < series.length; s++) {
				linha[s + 1] = series[s][m];
			}
			linhas.add(linha);
		}
		return linhas;
	}

	public static int[] acumular(int[] v) {
		int[] r = new int[v.length];
		int soma = 0;
		for (int i = 0; i < v.length; i++) {
			soma += v[i];
			r[i] = soma;
		}
		return r;
	}

	private void fechaGrade() {
		if (gradeAberta) {
			corpo.append("</div>\n");
			gradeAberta = false;
		}
	}

	private String valores(Object[] itens) {
		StringBuilder s = new StringBuilder("[");
		for (int i = 0; i < itens.length; i++) {
			if (i > 0) {
				s.append(",");
			}
			if (itens[i] instanceof String)
				s.append(texto((String) itens[i]));
			else if (itens[i] instanceof Float || itens[i] instanceof Double)
				s.append(String.format(java.util.Locale.US, "%.2f", ((Number) itens[i]).doubleValue()));
			else
				s.append(String.valueOf(itens[i]));
		}
		return s.append("]").toString();
	}

	private String texto(String t) {
		return "'" + escapaJs(t) + "'";
	}

	private String escapaJs(String t) {
		return t.replace("\\", "\\\\").replace("'", "\\'").replace("\n", " ").replace("\r", " ").replace("</", "<\\/");
	}

	private String escapaHtml(String t) {
		return t.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
	}

	private static final String ESTILO = "body{margin:0;font-family:Segoe UI,Arial,sans-serif;background:#f4f6fa;color:#1f2937}\n"
			+ "main{max-width:1180px;margin:0 auto;padding:24px 16px 48px}\n"
			+ "header h1{margin:0 0 4px;font-size:28px}header p{margin:0 0 20px;color:#6b7280}\n"
			+ "h2{margin:32px 0 12px;font-size:20px;border-left:4px solid #2f6fed;padding-left:10px}\n"
			+ ".indicadores{display:grid;grid-template-columns:repeat(auto-fit,minmax(150px,1fr));gap:12px}\n"
			+ ".indicador{background:#fff;border-radius:10px;padding:14px;box-shadow:0 1px 3px rgba(0,0,0,.08)}\n"
			+ ".indicador span{display:block;font-size:13px;color:#6b7280}.indicador b{font-size:24px}\n"
			+ ".grade{display:grid;grid-template-columns:repeat(auto-fit,minmax(360px,1fr));gap:16px}\n"
			+ ".cartao{background:#fff;border-radius:10px;padding:10px;box-shadow:0 1px 3px rgba(0,0,0,.08);overflow:auto}\n"
			+ ".cartao.larga{grid-column:1/-1}.cartao h3{margin:4px 8px 10px;font-size:16px}\n"
			+ "@media(max-width:480px){.grade{grid-template-columns:1fr}}\n";
}
