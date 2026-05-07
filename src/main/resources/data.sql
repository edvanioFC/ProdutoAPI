--*CREATE TABLE produto(
    --id not null primary key,
    --nome varchar(255) not null,
    --descricao varchar(300),
  --  preco numeric(10, 2) not null
--)

CREATE TABLE produto (
    id BIGINT NOT NULL PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    descricao VARCHAR(300),
    preco NUMERIC(10, 2) NOT NULL
);

