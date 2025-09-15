-- Tabela: grupo_acesso
CREATE TABLE IF NOT EXISTS grupo_acesso (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

-- Tabela: permissao
CREATE TABLE IF NOT EXISTS permissao (
    id BIGSERIAL PRIMARY KEY,
    grupo_acesso_id BIGINT REFERENCES grupo_acesso(id) ON DELETE CASCADE,
    componente VARCHAR(100) NOT NULL,
    criar BOOLEAN NOT NULL DEFAULT FALSE,
    atualizar BOOLEAN NOT NULL DEFAULT FALSE,
    ver BOOLEAN NOT NULL DEFAULT FALSE,
    excluir BOOLEAN NOT NULL DEFAULT FALSE
);

-- Tabela: usuario
CREATE TABLE IF NOT EXISTS usuario (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE NOT NULL,
    grupo_acesso_id BIGINT REFERENCES grupo_acesso(id),
    ativo BOOLEAN NOT NULL DEFAULT TRUE,
    criado_em TIMESTAMPTZ DEFAULT now(),
    sobrenome VARCHAR(255),
    nome_social VARCHAR(255),
    data_cancelamento TIMESTAMPTZ
);

-- Tabela: categoria_tarefa
CREATE TABLE IF NOT EXISTS categoria_tarefa (
    id BIGSERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

-- Enum manual: status_tarefa
-- (Caso esteja usando como texto em vez de enum real no banco)
-- Valores possíveis: PENDENTE, EM_ANDAMENTO, CONCLUIDA, ATRASADA
DO $$
BEGIN
    IF NOT EXISTS (SELECT 1 FROM pg_type WHERE typname = 'status_tarefa') THEN
        CREATE TYPE status_tarefa AS ENUM ('PENDENTE', 'EM_ANDAMENTO', 'CONCLUIDA', 'ATRASADA');
    END IF;
END$$;

-- Tabela: tarefa
CREATE TABLE IF NOT EXISTS tarefa (
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    descricao TEXT,
    categoria_id BIGINT REFERENCES categoria_tarefa(id),
    criador_id BIGINT REFERENCES usuario(id),
    responsavel_id BIGINT REFERENCES usuario(id),
    visibilidade VARCHAR(50) NOT NULL, -- (ATRIBUIDO, CRIADOR, TODOS, GRUPO, CRIADOR_RESPONSAVEL)
    status_tarefa VARCHAR(30) NOT NULL DEFAULT 'PENDENTE',
    criado_em TIMESTAMPTZ NOT NULL DEFAULT now(),
    atualizado_em TIMESTAMPTZ,
    ativo BOOLEAN NOT NULL DEFAULT TRUE
);

-- Tabela: empresa (vinculada à conta do admin)
CREATE TABLE IF NOT EXISTS empresa (
    id BIGINT PRIMARY KEY, -- sempre 1 por schema
    nome VARCHAR(150) NOT NULL,
    email VARCHAR(150),
    criado_em TIMESTAMPTZ DEFAULT now()
);

-- Tabela: auditoria
CREATE TABLE IF NOT EXISTS auditoria (
    id BIGSERIAL PRIMARY KEY,
    entidade VARCHAR(255) NOT NULL,
    registro_id VARCHAR(255) NOT NULL,
    operacao VARCHAR(10) NOT NULL,
    usuario VARCHAR(255),
    data_hora TIMESTAMPTZ NOT NULL DEFAULT now(),
    dados TEXT
);

CREATE TABLE IF NOT EXISTS menus (
    id BIGINT PRIMARY KEY,
    admin BOOLEAN,
    icon VARCHAR(255),
    name VARCHAR(255),
    nome VARCHAR(255),
    route VARCHAR(255),
    type VARCHAR(255),
    menu_pai BIGINT
);

-- --------------------------------------------------------
-- --------------------------------------------------------

CREATE TABLE IF NOT EXISTS grupo_permissao (
    grupo_id BIGINT REFERENCES grupo_acesso(id) ON DELETE CASCADE,
    permissao_id BIGINT REFERENCES permissao(id) ON DELETE CASCADE,
    PRIMARY KEY (grupo_id, permissao_id)
);

-- --------------------------------------------------------
-- --------------------------------------------------------
DROP VIEW IF EXISTS menu_permissao;
CREATE VIEW menu_permissao
AS
SELECT m.id menus_id, p.id permissao_id FROM menus m
LEFT JOIN permissao p ON p.componente = m.name 
WHERE p.ver IS TRUE;
ALTER TABLE menu_permissao OWNER TO postgres;
-- --------------------------------------------------------
-- --------------------------------------------------------

INSERT INTO grupo_acesso(id, nome) VALUES (1, 'Admin'), (2, 'Gerente') ON CONFLICT (id) DO NOTHING;

INSERT INTO menus(id, admin, icon, name, nome, route, type) VALUES (1,false, 'dashboard', 'dashboard', 'Dashboard', 'dashboard', 'link') ON CONFLICT (id) DO NOTHING;
INSERT INTO menus(id, admin, icon, name, nome, route, type) VALUES (2,false, 'format_indent_increase', 'tarefas', 'Tarefas', 'conta/tarefas', 'link') ON CONFLICT (id) DO NOTHING;
INSERT INTO menus(id, admin, icon, name, nome, route, type) VALUES (3,false, 'format_strikethrough', 'categoria_tarefas', 'Categoria tarefas', 'conta/tarefas/categoria', 'link') ON CONFLICT (id) DO NOTHING;
INSERT INTO menus(id, admin, icon, name, nome, route, type) VALUES (4,false, 'group_add', 'grupos', 'Grupos', 'conta/grupos', 'link') ON CONFLICT (id) DO NOTHING;
INSERT INTO menus(id, admin, icon, name, nome, route, type) VALUES (5,false, 'business', 'empresa', 'Empresa', 'conta/empresa', 'link') ON CONFLICT (id) DO NOTHING;
INSERT INTO menus(id, admin, icon, name, nome, route, type) VALUES (6,false, 'face', 'usuarios', 'Usuario', 'conta/usuarios', 'link') ON CONFLICT (id) DO NOTHING;

INSERT INTO permissao(id, grupo_acesso_id, componente, criar, atualizar, ver, excluir) VALUES (1, 1, 'tarefas', true, true, true, true) ON CONFLICT (id) DO NOTHING;
INSERT INTO permissao(id, grupo_acesso_id, componente, criar, atualizar, ver, excluir) VALUES (2, 1, 'categoria_tarefas', true, true, true, true) ON CONFLICT (id) DO NOTHING;
INSERT INTO permissao(id, grupo_acesso_id, componente, criar, atualizar, ver, excluir) VALUES (3, 1, 'usuarios', true, true, true, true) ON CONFLICT (id) DO NOTHING;
INSERT INTO permissao(id, grupo_acesso_id, componente, criar, atualizar, ver, excluir) VALUES (4, 1, 'grupo-acesso', true, true, true, true) ON CONFLICT (id) DO NOTHING;
INSERT INTO permissao(id, grupo_acesso_id, componente, criar, atualizar, ver, excluir) VALUES (5, 1, 'empresa', true, true, true, true) ON CONFLICT (id) DO NOTHING;
INSERT INTO permissao(id, grupo_acesso_id, componente, criar, atualizar, ver, excluir) VALUES (6, 1, 'dashboard', true, true, true, true) ON CONFLICT (id) DO NOTHING;
INSERT INTO permissao(id, grupo_acesso_id, componente, criar, atualizar, ver, excluir) VALUES (7 ,1, 'usuarios_inativos', true, true, true, true) ON CONFLICT (id) DO NOTHING;

INSERT INTO grupo_permissao (grupo_id, permissao_id) SELECT grupo_acesso_id, id FROM permissao ON CONFLICT (grupo_id, permissao_id) DO NOTHING;