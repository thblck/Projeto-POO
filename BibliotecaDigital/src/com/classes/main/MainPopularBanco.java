package com.classes.main;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import com.classes.Fabrica;
import com.classes.BO.AvaliacaoBO;
import com.classes.DTO.Acesso;
import com.classes.DTO.Administrador;
import com.classes.DTO.Avaliacao;
import com.classes.DTO.Capitulo;
import com.classes.DTO.Comentario;
import com.classes.DTO.Curtida;
import com.classes.DTO.Leitor;
import com.classes.DTO.Leitura;
import com.classes.DTO.Livro;
import com.classes.DTO.Postagem;
import com.classes.DTO.Seguidor;
import com.classes.DTO.Usuario;
import com.classes.Enums.Genero;
import com.classes.Enums.StatusLivro;
import com.classes.Enums.TipoPostagem;

// Popula o banco com dados de exemplo de 2026 (sem numeros aleatorios: sempre gera os mesmos dados).
// Execute depois de criar as tabelas com src/bd/script.sql.
public class MainPopularBanco {

	static final String[] LOGINS = {
			"marina",
			"carlos",
			"rafa",
			"ju",
			"camila",
			"lucas",
			"fer",
			"thiago",
			"lari",
			"pedro",
			"bia"
		};
	static final String[] NOMES = {
			"Marina Alves",
			"Carlos Mendes",
			"Rafael Lima",
			"Juliana Costa",
			"Camila Rocha",
			"Lucas Ferreira",
			"Fernanda Dias",
			"Thiago Martins",
			"Larissa Gomes",
			"Pedro Santos",
			"Beatriz Souza"
		};
	static final String[] BIOS = {
			"Escritora de fantasia e romance. Leitora compulsiva de contos.",
			"Engenheiro de software que escreve ficção científica nas horas vagas.",
			"Apaixonado por histórias de terror e bibliotecas antigas.",
			"Poeta e cozinheira. Escrevo sobre memória e afeto.",
			"Fantasia, ficção científica e muito café.",
			"Professor de programação. Gosto de explicar tecnologia com calma.",
			"Leio romances e escrevo cartas que nunca envio.",
			"Fã de histórias de assombração.",
			"Poemas curtos e fim de tarde.",
			"Leitor curioso. Ainda escrevendo o primeiro livro.",
			"Estudante de letras e leitora de tudo um pouco."
		};
	static final int[] MES_CADASTRO = { 1, 1, 2, 2, 3, 1, 5, 6, 8, 4, 7 };
	// quanto cada usuario usa o sistema (multiplica o tempo das sessoes)
	static final int[] FATOR_DE_USO = { 3, 2, 4, 2, 3, 2, 1, 2, 1, 1, 2 };

	static final String[] TITULOS = {
			"A Cidade dos Relógios Parados",
			"Cartas para Ninguém",
			"O Último Satélite",
			"Código e Café",
			"Sombras na Biblioteca",
			"Versos de Maré Baixa",
			"Memórias de uma Cozinheira",
			"O Reino de Vidro",
			"Órbitas Esquecidas",
			"Algoritmos para Iniciantes",
			"Coração de Papel",
			"A Casa do Fim da Rua",
			"Diário de um Programador",
			"Poemas do Entardecer",
			"O Navegante",
			"Notas de Campo"
		};
	static final String[] DESCRICOES = {
			"Em Horalva todos os relógios pararam às três da tarde. Uma relojoeira promete fazer o tempo andar outra vez.",
			"Helena escreve cartas para um endereço que não existe, até que uma delas recebe resposta.",
			"Uma estação espacial perde o contato com a Terra e recebe um sinal que parece vir de dentro da própria tripulação.",
			"Crônicas leves sobre aprender a programar, errar, consertar e tomar muito café no caminho.",
			"Um livro sem título volta sozinho para a estante toda madrugada, e a bibliotecária decide descobrir por quê.",
			"Poemas sobre saudade, sal e a vontade de voltar para casa.",
			"A vida de Dona Ofélia contada através das receitas que nunca foram escritas.",
			"Em um reino feito de vidro, uma princesa descobre que a fragilidade pode ser a maior força.",
			"Uma nave à deriva encontra os registros de uma humanidade que nunca existiu.",
			"Uma introdução calma à lógica de programação: decisões, repetições e métodos.",
			"Clara dobra papéis e guarda pedidos. Davi pede livros emprestados só para ter assunto.",
			"Ninguém quer alugar a casa do número treze, onde as luzes acendem sozinhas depois da meia-noite.",
			"O relato honesto de quem aprendeu a programar do zero, com erros, dúvidas e pequenas vitórias.",
			"Pequenos poemas escritos olhando a rua na hora em que as luzes se acendem.",
			"Rascunho de uma aventura marítima ainda sem final.",
			"Anotações soltas feitas em campo, ainda sem ordem."
		};
	static final int[] AUTOR = { 0, 0, 1, 1, 2, 3, 3, 4, 4, 5, 6, 7, 5, 8, 0, 9 };
	static final int[] GENERO = { 1, 0, 2, 6, 3, 4, 5, 1, 2, 6, 0, 3, 6, 4, 1, 7 };
	static final int[] MES_PUBLICACAO = { 1, 3, 2, 4, 5, 3, 6, 4, 7, 2, 8, 9, 10, 10, 0, 0 };
	static final String[][] CAPITULOS = {
		{ "O primeiro badalar", "A relojoeira cega", "Cinco para as três" },
		{ "A primeira carta", "A resposta", "O carteiro" },
		{ "Contagem regressiva", "Silêncio de rádio", "O sinal" },
		{ "O primeiro bug", "Versionando a vida", "Deploy numa sexta-feira" },
		{ "O livro que ninguém devolveu", "Corredor sete", "Empréstimo vencido" },
		{ "Maré baixa", "Sal", "Maré cheia" },
		{ "O cheiro da cozinha", "Receitas sem medida", "A mesa grande" },
		{ "A espada de cristal", "Rachaduras", "O estilhaço" },
		{ "Perdidos em Kuiper", "Fragmentos de uma civilização", "Retorno" },
		{ "O que é um algoritmo", "Decisões e repetições", "Organizando em métodos" },
		{ "Origami", "O garoto da biblioteca", "Papel não rasga fácil" },
		{ "Número treze", "O porão", "Aluguel pago" },
		{ "Hello, World!", "A mensagem de erro", "Meu primeiro projeto" },
		{ "Fim de tarde", "Janelas acesas", "Entardecer" },
		{ "Partida" },
		{ "Primeiras anotações" }
	};
	static final String[][] TEXTOS = {
		{ 
			"Em Horalva, todos os relógios pararam às três da tarde, e ninguém se lembrava de quem os havia consertado pela última vez.",
			"Dona Aurélia afirmava ouvir o tempo respirar dentro das engrenagens e prometeu a Iara que o faria andar outra vez.",
			"Quando o último ponteiro se moveu, a cidade descobriu o que tinha esquecido de viver nos anos em que nada mudava." },
		{ 
			"Helena escreveu para um endereço que não existia, apenas para dizer em voz alta o que sentia.",
			"Numa manhã de chuva, uma carta sem remetente apareceu na caixa de correio com uma única pergunta.",
			"O carteiro confessou que respondia todas as cartas perdidas da cidade, mas só uma tinha mudado a vida dele." },
		{ 
			"A estação Kepler perdeu o contato com a Terra no mesmo dia em que o último satélite de comunicação saiu de órbita.",
			"Sem notícias, a tripulação precisou decidir se voltava para casa ou seguia o sinal estranho que captaram.",
			"O sinal era a própria voz deles, gravada anos antes, avisando que a escolha já havia sido feita." },
		{ 
			"Todo programa começa com uma ideia simples e termina com uma xícara de café esfriando ao lado do teclado.",
			"Aprender a guardar cada mudança em um repositório ensina também a perdoar os próprios erros.",
			"Nenhuma regra de ouro sobrevive à vontade de ver o sistema no ar antes do fim de semana." },
		{ 
			"A bibliotecária notou que um volume sem título voltava sozinho para a estante toda madrugada.",
			"Quem passava pelo sétimo corredor depois das dez ouvia páginas sendo viradas por mãos que não estavam lá.",
			"O último leitor percebeu tarde demais que o prazo de devolução era a própria vida dele." },
		{ 
			"O mar recua e deixa à mostra tudo o que a gente preferia manter coberto de água e silêncio.",
			"Escrevo com o gosto de sal na boca, porque toda saudade tem a mesma salinidade das lágrimas.",
			"Voltar é aceitar que o mar sempre devolve, só não devolve do mesmo jeito." },
		{ 
			"Dona Ofélia aprendeu a cozinhar observando a avó mexer o feijão em silêncio por horas.",
			"Nenhuma receita da família tinha quantidades, apenas instruções como \"até ficar com cara de pronto\".",
			"No fim da vida, ela entendeu que alimentava as pessoas para ter motivo de reuni-las em volta da mesa." },
		{ 
			"Na ponta do reino de Lúmen, tudo era feito de vidro, e por isso ninguém se atrevia a correr.",
			"Quando a primeira muralha trincou, a princesa Mira descobriu que a fragilidade era o segredo do reino.",
			"Para salvar o povo, ela teve de quebrar o que mais amava e reconstruí-lo com as próprias mãos." },
		{ 
			"A nave Alvorada ficou à deriva depois de um salto mal calculado além da órbita de Netuno.",
			"Entre os destroços de uma estação antiga, a equipe encontrou registros de uma humanidade que nunca existiu.",
			"Voltar para casa significava aceitar que a casa também havia mudado durante a ausência." },
		{ 
			"Um algoritmo é só uma receita: passos claros, em ordem, para resolver um problema sem depender de adivinhação.",
			"Com um if e um laço for já é possível construir quase tudo, desde que se pense com calma.",
			"Dividir o programa em pequenos métodos faz o código ficar mais fácil de ler, testar e reaproveitar." },
		{ 
			"Clara dobrava papéis desde pequena e acreditava que cada dobra guardava um pedido silencioso.",
			"Foi entre as prateleiras que ela conheceu Davi, que pedia livros emprestados só para ter assunto.",
			"Depois da briga, os dois entenderam que o coração de papel aguenta bastante dobra antes de se desfazer." },
		{ 
			"Ninguém queria alugar a casa do fim da rua, porque as luzes acendiam sozinhas depois da meia-noite.",
			"Tiago desceu para consertar o disjuntor e encontrou as marcas de altura de crianças que nunca moraram ali.",
			"Na manhã seguinte, o recibo estava assinado por um nome que ele reconheceu da lápide do cemitério." },
		{ 
			"Meu primeiro programa imprimiu uma frase na tela, e eu me senti dono do mundo por uns quinze minutos.",
			"Aprendi que ler o erro com atenção resolve metade do problema, e a outra metade se resolve com café.",
			"Terminei meu primeiro sistema completo sem saber que o mais difícil seria mantê-lo funcionando." },
		{ 
			"O sol desce devagar sobre a rua como quem pede licença para terminar o dia.",
			"Cada luz que se acende é uma história que começa quando a minha termina.",
			"Há paz em aceitar que nem tudo precisa de explicação para ser bonito." },
		{ 
			"O navegante deixou o porto sem mapa, levando apenas a certeza de que o horizonte sempre se afastava." },
		{ 
			"Registro aqui observações soltas feitas em campo, ainda sem ordem nem conclusão." }
	};
	static final String[] RESENHAS_NOTA2 = {
			"Achei a história fraca e o final apressado.",
			"Esperava mais, o ritmo cai bastante no meio."
		};
	static final String[] RESENHAS_NOTA3 = {
			"Boa leitura, mas alguns trechos ficam arrastados.",
			"Interessante, porém previsível em vários momentos."
		};
	static final String[] RESENHAS_NOTA4 = {
			"Muito bom! Personagens bem construídos e final satisfatório.",
			"Gostei bastante, li em poucos dias."
		};
	static final String[] RESENHAS_NOTA5 = {
			"Obra excelente, já recomendei para todos os meus amigos!",
			"Impossível parar de ler, vale cada capítulo."
		};
	static final String[] COMENTARIOS = {
			"Que capítulo final!",
			"Alguém mais ficou emocionado no segundo capítulo?",
			"Parabéns ao autor, a escrita está muito fluida.",
			"Vou reler com calma depois.",
			"A descrição dos cenários é o ponto alto.",
			"Gostaria de uma continuação.",
			"Recomendo para quem gosta do gênero.",
			"O começo é lento, mas compensa."
		};
	static final String[] INFORMACOES = {
			"Dica: leio sempre uns vinte minutos antes de dormir e já terminei três livros neste mês.",
			"Acabei de publicar um novo capítulo no meu livro, passem por lá!",
			"Lembrete: avalie os livros que você termina, isso ajuda os autores.",
			"Descobri que ler em voz alta ajuda a perceber falhas no texto.",
			"Meta do mês: terminar dois livros do acervo.",
			"Encontrei um livro de poesia incrível na biblioteca esta semana."
		};
	static final String[] PERGUNTAS = {
			"Alguém tem indicação de fantasia com bom desenvolvimento de personagens?",
			"Como vocês organizam o tempo de leitura durante a semana?",
			"Qual livro de terror vocês recomendam para quem está começando?",
			"Vale a pena publicar um livro ainda em rascunho para receber feedback?",
			"Como escrever capítulos mais curtos sem perder o ritmo?",
			"Alguém já leu ficção científica daqui que não seja muito técnica?"
		};
	static final String[] RESPOSTAS = {
			"Concordo totalmente com você!",
			"Eu recomendo ler os livros do acervo, tem ótimas opções.",
			"Boa pergunta, também estou curioso.",
			"Funciona para mim: separo trinta minutos por dia.",
			"Obrigado pela dica, vou testar.",
			"Já li e gostei bastante, recomendo."
		};

	static final int ANO = 2026;
	static final int ULTIMO_MES = 11;

	static LocalDateTime data(int mes, int dia, int hora, int minuto) {
		return LocalDateTime.of(ANO, mes, dia, hora, minuto);
	}

	public static void main(String[] args) {
		if (Fabrica.usuarioBO().procurarPorLogin("admin") != null) {
			System.out.println("O banco ja esta populado (o usuario admin existe).");
			return;
		}
		int n = LOGINS.length;

		// ---------- usuarios
		Administrador admin = new Administrador();
		admin.setNome("Administrador");
		admin.setLogin("admin");
		admin.setSenha("admin");
		admin.setBio("Conta administrativa do sistema.");
		admin.setDataCadastro(data(1, 1, 8, 0));
		Fabrica.usuarioBO().inserir(admin);
		int[] usuario = new int[n];
		for (int i = 0; i < n; i++) {
			Usuario u = new Leitor();
			u.setNome(NOMES[i]);
			u.setLogin(LOGINS[i]);
			u.setSenha("senha123");
			u.setBio(BIOS[i]);
			u.setDataCadastro(data(MES_CADASTRO[i], 1 + (i * 5) % 27, 9 + i % 8, (i * 13) % 60));
			Fabrica.usuarioBO().inserir(u);
			usuario[i] = Fabrica.usuarioBO().procurarPorLogin(LOGINS[i]).getCodigo();
		}

		// ---------- livros e capitulos
		int b = TITULOS.length;
		int[] livro = new int[b];
		for (int j = 0; j < b; j++) {
			Livro l = new Livro();
			l.setCodigoAutor(usuario[AUTOR[j]]);
			l.setTitulo(TITULOS[j]);
			l.setGenero(Genero.values()[GENERO[j]]);
			l.setDescricao(DESCRICOES[j]);
			if (MES_PUBLICACAO[j] == 0) {
				l.setStatus(StatusLivro.RASCUNHO);
			} else {
				l.setStatus(StatusLivro.PUBLICADO);
				l.setDataPublicacao(data(MES_PUBLICACAO[j], 2 + (j * 3) % 25, 10, 0));
			}
			Fabrica.livroBO().inserir(l);
			for (Livro achado : Fabrica.livroBO().pesquisarPorAutor(usuario[AUTOR[j]])) {
				if (achado.getTitulo().equals(TITULOS[j])) {
					livro[j] = achado.getCodigo();
				}
			}
			for (int c = 0; c < CAPITULOS[j].length; c++) {
				Capitulo cap = new Capitulo();
				cap.setCodigoLivro(livro[j]);
				cap.setNumero(c + 1);
				cap.setTitulo(CAPITULOS[j][c]);
				cap.setTexto(TEXTOS[j][c]);
				Fabrica.capituloBO().inserir(cap);
			}
		}

		// ---------- acessos (tempo de uso do sistema)
		for (int i = 0; i < n; i++) {
			for (int mes = MES_CADASTRO[i]; mes <= ULTIMO_MES; mes++) {
				int sessoes = 1 + (i + mes) % 3;
				for (int s = 0; s < sessoes; s++) {
					int minutos = (15 + (i * 13 + mes * 7 + s * 11) % 45) * FATOR_DE_USO[i] / 2;
					LocalDateTime inicio = data(mes, 1 + (i * 3 + mes * 5 + s * 7) % 27, 8 + (i + s * 5) % 13, (s * 17 + i) % 60);
					Acesso a = new Acesso();
					a.setCodigoUsuario(usuario[i]);
					a.setInicio(inicio);
					a.setFim(inicio.plusMinutes(minutos));
					Fabrica.acessoBO().inserir(a);
				}
			}
		}

		// ---------- leituras, avaliacoes e comentarios
		AvaliacaoBO avaliacaoBO = Fabrica.avaliacaoBO();
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < b; j++) {
				if (MES_PUBLICACAO[j] == 0 || AUTOR[j] == i || (i * 5 + j * 3) % 4 == 0) {
					continue;
				}
				int mes = MES_PUBLICACAO[j] + (i + j) % 3;
				if (mes < MES_CADASTRO[i]) {
					mes = MES_CADASTRO[i];
				}
				if (mes > ULTIMO_MES) {
					mes = ULTIMO_MES;
				}
				int numCapitulos = CAPITULOS[j].length;
				boolean concluiu = (i + 2 * j) % 3 != 0;
				LocalDateTime inicio = data(mes, 1 + (i * 7 + j * 11) % 27, 19 + i % 4, (i * 7 + j) % 60);
				LocalDateTime fim = inicio.plusMinutes(40 + (i * 17 + j * 5) % 80);
				Leitura l = new Leitura();
				l.setCodigoUsuario(usuario[i]);
				l.setCodigoLivro(livro[j]);
				l.setInicio(inicio);
				l.setFim(fim);
				l.setConcluiu(concluiu ? 1 : 0);
				l.setUltimoCapitulo(concluiu ? numCapitulos : 1 + (i + j) % (numCapitulos - 1));
				Fabrica.leituraBO().inserir(l);

				// alguns leitores releem o livro no mes seguinte
				if ((i + j) % 5 == 0) {
					int mesReleitura = mes < ULTIMO_MES ? mes + 1 : mes;
					Leitura releitura = new Leitura();
					releitura.setCodigoUsuario(usuario[i]);
					releitura.setCodigoLivro(livro[j]);
					releitura.setInicio(data(mesReleitura, 2 + (i + j) % 25, 21, 0));
					releitura.setFim(data(mesReleitura, 2 + (i + j) % 25, 22, 10 + (i * 3) % 40));
					releitura.setConcluiu(1);
					releitura.setUltimoCapitulo(numCapitulos);
					Fabrica.leituraBO().inserir(releitura);
					concluiu = true;
				}
				if (!concluiu) {
					continue;
				}
				int nota = 3 + (i * j + i + j) % 3;
				if ((i + j) % 7 == 0) {
					nota = 2;
				}
				String[] opcoes = RESENHAS_NOTA5;
				if (nota == 2)
					opcoes = RESENHAS_NOTA2;
				else if (nota == 3)
					opcoes = RESENHAS_NOTA3;
				else if (nota == 4)
					opcoes = RESENHAS_NOTA4;
				Avaliacao a = new Avaliacao();
				a.setCodigoUsuario(usuario[i]);
				a.setCodigoLivro(livro[j]);
				a.setNota(nota);
				a.setResenha(opcoes[(i + j) % opcoes.length]);
				a.setDataHora(fim.plusHours(1));
				avaliacaoBO.inserir(a);
				if ((i + j) % 2 == 0) {
					Comentario c = new Comentario();
					c.setCodigoUsuario(usuario[i]);
					c.setCodigoLivro(livro[j]);
					c.setTexto(COMENTARIOS[(i * 3 + j) % COMENTARIOS.length]);
					c.setDataHora(fim.plusDays(1));
					Fabrica.comentarioBO().inserir(c);
				}
			}
		}

		// ---------- postagens (feed)
		for (int i = 0; i < n; i++) {
			int quantas = 2 + i % 3;
			for (int k = 0; k < quantas; k++) {
				int mes = MES_CADASTRO[i] + (k * 2 + i) % (12 - MES_CADASTRO[i]);
				Postagem p = new Postagem();
				p.setCodigoUsuario(usuario[i]);
				if ((k + i) % 2 == 0) {
					p.setTipo(TipoPostagem.INFORMACAO);
					p.setTexto(INFORMACOES[(i * 3 + k) % INFORMACOES.length]);
				} else {
					p.setTipo(TipoPostagem.PERGUNTA);
					p.setTexto(PERGUNTAS[(i * 3 + k) % PERGUNTAS.length]);
				}
				p.setDataHora(data(mes, 1 + (i * 4 + k * 9) % 27, 10 + (i + k) % 10, (i * 11 + k * 7) % 60));
				Fabrica.postagemBO().inserir(p);
			}
		}
		List<Postagem> raizes = Fabrica.postagemBO().pesquisarRaizes();
		for (int q = 0; q < raizes.size(); q++) {
			Postagem raiz = raizes.get(q);
			int autor = indiceDoUsuario(usuario, raiz.getCodigoUsuario());
			for (int t = 0; t < q % 4; t++) {
				int quem = (q + t + 1) % n;
				if (quem == autor) {
					quem = (quem + 1) % n;
				}
				Postagem r = new Postagem();
				r.setCodigoUsuario(usuario[quem]);
				r.setCodigoPai(raiz.getCodigo());
				r.setTipo(TipoPostagem.RESPOSTA);
				r.setTexto(RESPOSTAS[(q + t) % RESPOSTAS.length]);
				r.setDataHora(raiz.getDataHora().plusHours(2 + t * 5));
				Fabrica.postagemBO().inserir(r);
			}
		}
		// o autor agradece algumas respostas (resposta de resposta)
		List<Postagem> todas = Fabrica.postagemBO().pesquisarTodos();
		List<Postagem> respostas = new ArrayList<Postagem>();
		for (Postagem p : todas) {
			if (p.getCodigoPai() != null) {
				respostas.add(p);
			}
		}
		for (int x = 0; x < respostas.size(); x += 6) {
			Postagem r = respostas.get(x);
			Postagem raiz = Fabrica.postagemBO().procurarPorCodigo(r.getCodigoPai());
			Postagem agradecimento = new Postagem();
			agradecimento.setCodigoUsuario(raiz.getCodigoUsuario());
			agradecimento.setCodigoPai(r.getCodigo());
			agradecimento.setTipo(TipoPostagem.RESPOSTA);
			agradecimento.setTexto("Obrigado pela resposta!");
			agradecimento.setDataHora(r.getDataHora().plusHours(3));
			Fabrica.postagemBO().inserir(agradecimento);
		}

		// ---------- curtidas
		todas = Fabrica.postagemBO().pesquisarTodos();
		for (int x = 0; x < todas.size(); x++) {
			Postagem p = todas.get(x);
			int autor = indiceDoUsuario(usuario, p.getCodigoUsuario());
			for (int t = 0; t <= x % 5; t++) {
				int quem = (x + t * 2 + 1) % n;
				if (quem == autor) {
					continue;
				}
				Curtida c = new Curtida();
				c.setCodigoUsuario(usuario[quem]);
				c.setCodigoPostagem(p.getCodigo());
				c.setDataHora(p.getDataHora().plusHours(1 + t));
				Fabrica.curtidaBO().inserir(c);
			}
		}

		// ---------- seguidores
		for (int i = 0; i < n; i++) {
			int quantos = 3 + i % 3;
			for (int k = 1; k <= quantos; k++) {
				int alvo = (i + k * 2 + 1) % n;
				Seguidor s = new Seguidor();
				s.setCodigoSeguidor(usuario[i]);
				s.setCodigoSeguido(usuario[alvo]);
				int mes = Math.max(MES_CADASTRO[i], MES_CADASTRO[alvo]);
				s.setDataHora(data(mes, 5 + (i + k) % 20, 15, 0));
				Fabrica.seguidorBO().inserir(s);
			}
		}

		System.out.println("Banco populado:");
		System.out.println("  Usuarios: " + Fabrica.usuarioBO().pesquisarTodos().size());
		System.out.println("  Livros: " + Fabrica.livroBO().pesquisarTodos().size());
		System.out.println("  Capitulos: " + Fabrica.capituloBO().pesquisarTodos().size());
		System.out.println("  Acessos: " + Fabrica.acessoBO().pesquisarTodos().size());
		System.out.println("  Leituras: " + Fabrica.leituraBO().pesquisarTodos().size());
		System.out.println("  Avaliacoes: " + Fabrica.avaliacaoBO().pesquisarTodos().size());
		System.out.println("  Comentarios: " + Fabrica.comentarioBO().pesquisarTodos().size());
		System.out.println("  Postagens e respostas: " + Fabrica.postagemBO().pesquisarTodos().size());
		System.out.println("  Curtidas: " + Fabrica.curtidaBO().pesquisarTodos().size());
		System.out.println("  Seguidores: " + Fabrica.seguidorBO().pesquisarTodos().size());
		System.out.println("Logins: admin / admin  e  " + LOGINS[0] + " (e demais) / senha123");
	}

	static int indiceDoUsuario(int[] usuario, int codigo) {
		for (int i = 0; i < usuario.length; i++) {
			if (usuario[i] == codigo) {
				return i;
			}
		}
		return -1;
	}
}
