-- Biblioteca Digital - estrutura do banco (MySQL)
CREATE DATABASE IF NOT EXISTS bibliotecadigital DEFAULT CHARACTER SET utf8mb4;
USE bibliotecadigital;

CREATE TABLE IF NOT EXISTS usuario (
  codigo INT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(150) NOT NULL,
  login VARCHAR(40) NOT NULL,
  senha VARCHAR(60) NOT NULL,
  bio TEXT NOT NULL,
  papel VARCHAR(30) NOT NULL,
  dataCadastro DATETIME NOT NULL,
  PRIMARY KEY (codigo),
  UNIQUE KEY uk_usuario_login (login)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS livro (
  codigo INT NOT NULL AUTO_INCREMENT,
  codigoAutor INT NOT NULL,
  titulo VARCHAR(150) NOT NULL,
  genero VARCHAR(30) NOT NULL,
  descricao TEXT NOT NULL,
  status VARCHAR(30) NOT NULL,
  dataPublicacao DATETIME NULL,
  PRIMARY KEY (codigo),
  CONSTRAINT fk_livro_codigoAutor FOREIGN KEY (codigoAutor) REFERENCES usuario (codigo) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS capitulo (
  codigo INT NOT NULL AUTO_INCREMENT,
  codigoLivro INT NOT NULL,
  numero INT NOT NULL,
  titulo VARCHAR(150) NOT NULL,
  texto TEXT NOT NULL,
  PRIMARY KEY (codigo),
  UNIQUE KEY uk_capitulo_codigoLivro_numero (codigoLivro, numero),
  CONSTRAINT fk_capitulo_codigoLivro FOREIGN KEY (codigoLivro) REFERENCES livro (codigo) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS leitura (
  codigo INT NOT NULL AUTO_INCREMENT,
  codigoUsuario INT NOT NULL,
  codigoLivro INT NOT NULL,
  inicio DATETIME NOT NULL,
  fim DATETIME NOT NULL,
  ultimoCapitulo INT NOT NULL,
  concluiu INT NOT NULL,
  PRIMARY KEY (codigo),
  CONSTRAINT fk_leitura_codigoUsuario FOREIGN KEY (codigoUsuario) REFERENCES usuario (codigo) ON DELETE CASCADE,
  CONSTRAINT fk_leitura_codigoLivro FOREIGN KEY (codigoLivro) REFERENCES livro (codigo) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS avaliacao (
  codigo INT NOT NULL AUTO_INCREMENT,
  codigoUsuario INT NOT NULL,
  codigoLivro INT NOT NULL,
  nota INT NOT NULL,
  resenha TEXT NOT NULL,
  dataHora DATETIME NOT NULL,
  PRIMARY KEY (codigo),
  UNIQUE KEY uk_avaliacao_codigoUsuario_codigoLivro (codigoUsuario, codigoLivro),
  CONSTRAINT fk_avaliacao_codigoUsuario FOREIGN KEY (codigoUsuario) REFERENCES usuario (codigo) ON DELETE CASCADE,
  CONSTRAINT fk_avaliacao_codigoLivro FOREIGN KEY (codigoLivro) REFERENCES livro (codigo) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS postagem (
  codigo INT NOT NULL AUTO_INCREMENT,
  codigoUsuario INT NOT NULL,
  codigoPai INT NULL,
  tipo VARCHAR(30) NOT NULL,
  texto TEXT NOT NULL,
  dataHora DATETIME NOT NULL,
  PRIMARY KEY (codigo),
  CONSTRAINT fk_postagem_codigoUsuario FOREIGN KEY (codigoUsuario) REFERENCES usuario (codigo) ON DELETE CASCADE,
  CONSTRAINT fk_postagem_codigoPai FOREIGN KEY (codigoPai) REFERENCES postagem (codigo) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS comentario (
  codigo INT NOT NULL AUTO_INCREMENT,
  codigoUsuario INT NOT NULL,
  codigoLivro INT NOT NULL,
  texto TEXT NOT NULL,
  dataHora DATETIME NOT NULL,
  PRIMARY KEY (codigo),
  CONSTRAINT fk_comentario_codigoUsuario FOREIGN KEY (codigoUsuario) REFERENCES usuario (codigo) ON DELETE CASCADE,
  CONSTRAINT fk_comentario_codigoLivro FOREIGN KEY (codigoLivro) REFERENCES livro (codigo) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS curtida (
  codigo INT NOT NULL AUTO_INCREMENT,
  codigoUsuario INT NOT NULL,
  codigoPostagem INT NOT NULL,
  dataHora DATETIME NOT NULL,
  PRIMARY KEY (codigo),
  UNIQUE KEY uk_curtida_codigoUsuario_codigoPostagem (codigoUsuario, codigoPostagem),
  CONSTRAINT fk_curtida_codigoUsuario FOREIGN KEY (codigoUsuario) REFERENCES usuario (codigo) ON DELETE CASCADE,
  CONSTRAINT fk_curtida_codigoPostagem FOREIGN KEY (codigoPostagem) REFERENCES postagem (codigo) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS seguidor (
  codigo INT NOT NULL AUTO_INCREMENT,
  codigoSeguidor INT NOT NULL,
  codigoSeguido INT NOT NULL,
  dataHora DATETIME NOT NULL,
  PRIMARY KEY (codigo),
  UNIQUE KEY uk_seguidor_codigoSeguidor_codigoSeguido (codigoSeguidor, codigoSeguido),
  CONSTRAINT fk_seguidor_codigoSeguidor FOREIGN KEY (codigoSeguidor) REFERENCES usuario (codigo) ON DELETE CASCADE,
  CONSTRAINT fk_seguidor_codigoSeguido FOREIGN KEY (codigoSeguido) REFERENCES usuario (codigo) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;

CREATE TABLE IF NOT EXISTS acesso (
  codigo INT NOT NULL AUTO_INCREMENT,
  codigoUsuario INT NOT NULL,
  inicio DATETIME NOT NULL,
  fim DATETIME NOT NULL,
  PRIMARY KEY (codigo),
  CONSTRAINT fk_acesso_codigoUsuario FOREIGN KEY (codigoUsuario) REFERENCES usuario (codigo) ON DELETE CASCADE
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4;
