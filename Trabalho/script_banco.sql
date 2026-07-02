-- Script atualizado para n repetir ninjas
DROP VIEW IF EXISTS vw_ninja_missoes, vw_total_ninjas_por_vila, vw_missoes_sem_ninjas;
DROP TABLE IF EXISTS tb_totalizador_ninja, ninja_missao, missao, ninja;

CREATE TABLE ninja (
   id_ninja SERIAL PRIMARY KEY,
   nome VARCHAR(100) NOT NULL UNIQUE,
   cla VARCHAR(50),
   rank_ninja VARCHAR(30) NOT NULL,
   vila VARCHAR(50) NOT NULL,
   natureza_chakra VARCHAR(50),
   status VARCHAR(20) DEFAULT 'Ativo'
);

select * from ninja;
CREATE TABLE missao (
    id_missao SERIAL PRIMARY KEY,
    titulo VARCHAR(100) NOT NULL,
    descricao TEXT,
    rank_missao VARCHAR(10) NOT NULL CHECK (rank_missao IN ('D', 'C', 'B', 'A', 'S')),
    vila_origem VARCHAR(50) NOT NULL,
    status VARCHAR(20) DEFAULT 'Aberta'
);

CREATE TABLE ninja_missao (
    id SERIAL PRIMARY KEY,
    id_ninja INT REFERENCES ninja(id_ninja) ON DELETE CASCADE,
    id_missao INT REFERENCES missao(id_missao) ON DELETE CASCADE,
    funcao VARCHAR(50) NOT NULL,
    data_participacao DATE DEFAULT CURRENT_DATE,
    CONSTRAINT unique_ninja_missao UNIQUE (id_ninja, id_missao)
);

CREATE TABLE tb_totalizador_ninja(
    id SERIAL PRIMARY KEY,
    descricao VARCHAR(255) NOT NULL,
    quantidade INT NOT NULL,
    data_geracao TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE OR REPLACE VIEW vw_ninja_missoes AS
SELECT
    n.nome AS nome_ninja,
    n.vila,
    n.cla,
    n.rank_ninja,
    m.titulo AS titulo_missao,
    m.rank_missao,
    nm.funcao,
    m.status AS status_missao
FROM ninja_missao nm
         JOIN ninja n ON nm.id_ninja = n.id_ninja
         JOIN missao m ON nm.id_missao = m.id_missao;

CREATE OR REPLACE VIEW vw_total_ninjas_por_vila AS
SELECT
    vila,
    COUNT(*) AS quantidade_ninjas
FROM ninja
GROUP BY vila;

CREATE OR REPLACE VIEW vw_missoes_sem_ninjas AS
SELECT
    m.id_missao,
    m.titulo,
    m.rank_missao,
    m.vila_origem,
    m.status
FROM missao m
         LEFT JOIN ninja_missao nm ON m.id_missao = nm.id_missao
WHERE nm.id_missao IS NULL;

--INSERTS:
INSERT INTO ninja (nome, vila, cla, rank_ninja, natureza_chakra, status) VALUES
    ('Naruto', 'Konoha', 'Uzumaki', 'Genin', 'Vento', 'Ativo'),
    ('Sasuke', 'Konoha', 'Uchiha', 'Genin', 'Raio', 'Ativo'),
    ('Sakura', 'Konoha', 'Haruno', 'Chunin', 'Terra', 'Ativo'),
    ('Kakashi', 'Konoha', 'Hatake', 'Jounin', 'Raio', 'Ativo'),
    ('Gaara', 'Suna', 'Kazekage', 'Kage', 'Areia', 'Ativo');

INSERT INTO missao (titulo, descricao, rank_missao, vila_origem, status) VALUES
    ('Capturar gato perdido', 'Missão simples de resgate de animal na vila.', 'D', 'Konoha', 'Aberta'),
    ('Escolta de comerciante', 'Proteger o comerciante de bandidos durante a viagem.', 'C', 'Konoha', 'Aberta'),
    ('Defender a fronteira', 'Manter a vigília e impedir invasores na fronteira.', 'B', 'Suna', 'Aberta'),
    ('Investigar Akatsuki', 'Coletar informações sobre a movimentação da organização.', 'A', 'Konoha', 'Aberta'),
    ('Proteger o Kazekage', 'Fazer a guarda pessoal do Kage durante a cúpula.', 'S', 'Suna', 'Aberta');


