Schema do banco: 
CREATE DATABASE usuarios;

USE usuarios;

CREATE TABLE t_usuarios (
  id INT PRIMARY KEY AUTO_INCREMENT,
  nome VARCHAR(100) NOT NULL,
  login VARCHAR(100) NOT NULL UNIQUE,
  senha VARCHAR(50) NOT NULL
);
