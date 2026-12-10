
-- BANCO ORIGEM

CREATE SCHEMA BANCO_ORIGEM;

SET SCHEMA BANCO_ORIGEM;

CREATE TABLE funcionarios(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL UNIQUE,
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    created_at NOT NULL TIMESTAMP DEFAULT NOW(),
    update_at NOT NULL TIMESTAMP DEFAULT NOW()
)

CREATE TABLE clientes(
    id BIGSERIAL PRIMARY KEY,
    nome NOT NULL VARCHAR (100),
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    documento NOT NULL VARCHAR(20),
    created_at NOT NULL TIMESTAMP DEFAULT NOW(),
    update_at NOT NULL TIMESTAMP DEFAULT NOW()
)

CREATE TABLE bombas(
    id BIGSERIAL PRIMARY KEY,
    identificador NOT NULL VARCHAR(50), -- se é gasosa liquida etc..
    tipo_combustivel NOT NULL VARCHAR(50), -- asolina etanol
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    created_at NOT NULL TIMESTAMP DEFAULT NOW(),
    update_at NOT NULL TIMESTAMP DEFAULT NOW()
)

CREATE TABLE abastecimentos(
    id BIGSERIAL PRIMARY KEY,
    litros NUMERIC(10,3),
    valor_total NUMERIC(10,2),
    data_hora CURRENT_DATE,
    created_at NOT NULL DEFAULT NOW(),
    update_at NOT NULL DEFAULT NOW()
)

)

    ALTER TABLE bombas
         ADD CONSTRAINT fk_bombas FOREIGN KEY (id)
         REFERENCES bombas(id);

    ALTER TABLE abastecimentos
        ADD CONSTRAINT fk_funcionario FOREIGN KEY (id)
        REFERENCES funcionario(id);

    ALTER TABLE abastecimentos
        ADD CONSTRAINT fk_abasteciemnto FOREIGN KEY (id)
        REFERENCES bombas(id);

    ALTER TABLE clientes
          ADD CONSTRAINT fk_cliente FOREIGN KEY (id)
          REFERENCES clientes(id);


--BANCO DESTINO

CREATE SCHEMA BANCO_DESTINO;

SET SCHEMA BANCO_DESTINO;

CREATE TABLE funcionarios(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14) NOT NULL,
    created_at NOT NULL DEFAULT NOW(),
    update_at NOT NULL DEFAULT NOW()
)

CREATE TABLE clientes(
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(150),
    cpf VARCHAR(14),
    ativo BOOLEAN DEFAULT TRUE,
    created_at NOT NULL DEFAULT NOW(),
    update_at NOT NULL DEFAULT NOW()
)

CREATE TABLE clientes(
    id BIGSERIAL PRIMARY KEY,
    nome NOT NULL VARCHAR (100),
    documento NOT NULL VARCHAR(20),
    created_at NOT NULL DEFAULT NOW(),
    update_at NOT NULL DEFAULT NOW()
)

CREATE TABLE bombas(
    id BIGSERIAL PRIMARY KEY,
    identificador VARCHAR(50), -- se é gasosa liquida etc..
    tipo_combustivel VARCHAR(50),
    ativo BOOLEAN DEFAULT TRUE,
    created_at NOT NULL DEFAULT NOW(),
    update_at NOT NULL DEFAULT NOW()
)

CREATE TABLE abastecimentos(
    id BIGSERIAL PRIMARY KEY,
    litros NUMERIC(10,3),
    valor_total NUMERIC(10,2),
    data_hora CURRENT_DATE,
    created_at NOT NULL DEFAULT NOW(),
    update_at NOT NULL DEFAULT NOW()
)

    ALTER TABLE bombas
         ADD CONSTRAINT fk_bombas FOREIGN KEY (id)
         REFERENCES bombas(id);

    ALTER TABLE abastecimentos
        ADD CONSTRAINT fk_funcionario FOREIGN KEY (id)
        REFERENCES funcionario(id);

    ALTER TABLE abastecimentos
        ADD CONSTRAINT fk_abasteciemnto FOREIGN KEY (id)
        REFERENCES bombas(id);

    ALTER TABLE clientes
          ADD CONSTRAINT fk_cliente FOREIGN KEY (id)
          REFERENCES clientes(id);



--Banco Controle

----> replicacao_processo (defini osprocessos)
--parcial (apenas dadods alterados)
-- completo (todos os dados)

--replicacao_tabela_processo (tabelas que irão ser replicadas )

CREATE SCHEMA BANCO_CONTROLE;

SET SCHEMA BANCO_CONTROLE;


CREATE TABLE replicacao_processo(
    id BIGSERIAL PRIMARY KEY,
    processo NOT NULL VARCHAR(100), -- completo, parcial , exclusão ?
    descricao NOT NULL VARCHAR(300),
    habilitado NOT NULL DEFAULT TRUE, -- se ta habilitado para rodar na aplicação ou não
)

--vai que eu troque o nome da tabela
CREATE TABLE replicacao_processo_tabela(
    id BIGSERIAL PRIMARY KEY,
    tabela_origem VARCHAR(150),
    tabela_destino VARCHAR(150),
    ordem INTEGER, --primeiro funcionario clientes bomba etc..
    habilitado BOOLEAN DEFAULT TRUE,
    ds_where VARCHAR(500) NOT NULL
)

--Origem funcionario , destino funcionarios , ordem 1 a ordem que preciso trazer

    ALTER TABLE replicacao_processo_tabela
        ADD CONSTRAINT id_replicao_processo FOREIGN KEY
        REFERENCES replicacao_processo (id);


    CREATE TABLE replicacao_direcao(
        direcao_origem VARCHAR(150),
        direcao_destino VARCHAR(150),
        usuario_origem VARCHAR(45),
        usuario_destino VARCHAR(45),
        senha_origem
        senha_destino
        habilitado BOOLEAN DEFAULT TRUE,
        ds_where VARCHAR(500)
)


ALTER TABLE replicacao_direcao
        ADD CONSTRAINT id_replicacao_tabela_processo FOREIGN KEY
        REFERENCES replicacao_processo (id);


