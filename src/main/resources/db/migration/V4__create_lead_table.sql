CREATE TABLE leads (
    id UUID PRIMARY KEY,
    imovel_id UUID NOT NULL,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    telefone VARCHAR(20),
    mensagem TEXT,
    data_criacao TIMESTAMP NOT NULL,
    FOREIGN KEY (imovel_id) REFERENCES imoveis(id)
);
