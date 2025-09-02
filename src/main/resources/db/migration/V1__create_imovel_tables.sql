CREATE TABLE imoveis (
    id UUID PRIMARY KEY,
    codigo_referencia VARCHAR(255),
    tipo VARCHAR(255),
    status VARCHAR(255),
    descricao TEXT,
    dormitorios INTEGER,
    banheiros INTEGER,
    area NUMERIC(10, 2),
    data_criacao TIMESTAMP,
    data_atualizacao TIMESTAMP,

    -- Campos do Endereco Embutido
    logradouro VARCHAR(255) NOT NULL,
    numero VARCHAR(255),
    complemento VARCHAR(255),
    bairro VARCHAR(255) NOT NULL,
    cidade VARCHAR(255) NOT NULL,
    estado VARCHAR(255) NOT NULL,
    cep VARCHAR(255) NOT NULL,

    -- Campo do Preco Embutido
    preco NUMERIC(19, 2)
);

-- Tabela para a lista de características
CREATE TABLE imovel_caracteristicas (
    imovel_id UUID NOT NULL,
    caracteristica VARCHAR(255),
    FOREIGN KEY (imovel_id) REFERENCES imoveis(id)
);

-- Tabela para a lista de fotos
CREATE TABLE imovel_fotos (
    imovel_id UUID NOT NULL,
    foto_url VARCHAR(255),
    FOREIGN KEY (imovel_id) REFERENCES imoveis(id)
);
