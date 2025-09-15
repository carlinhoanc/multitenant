-- Criação do schema admin
CREATE SCHEMA IF NOT EXISTS admin;

-- ============================
-- Tabelas principais
-- ============================

CREATE TABLE IF NOT EXISTS admin.contas (
    id BIGINT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    data_ativacao TIMESTAMPTZ DEFAULT now() NOT NULL,
    data_cancelamento TIMESTAMPTZ,
    quantidade_usuarios INTEGER DEFAULT 1 NOT NULL,
    status BOOLEAN DEFAULT true NOT NULL,
    email VARCHAR(255) NOT NULL,
    logo VARCHAR(255),
    lixeira BOOLEAN,
    criado_por BIGINT
);

CREATE TABLE IF NOT EXISTS admin.grupo_acessos (
    id BIGINT PRIMARY KEY,
    tipo VARCHAR(255) NOT NULL,
    status BOOLEAN DEFAULT true NOT NULL
);

CREATE TABLE IF NOT EXISTS admin.usuarios (
    id BIGINT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    sobrenome VARCHAR(255),
    nome_social VARCHAR(255),
    email VARCHAR(255) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL,
    foto VARCHAR(255),
    administrador BOOLEAN DEFAULT false NOT NULL,
    data_ativacao TIMESTAMPTZ DEFAULT now() NOT NULL,
    data_cancelamento TIMESTAMPTZ,
    status BOOLEAN DEFAULT true NOT NULL,
    grupo_acesso_id BIGINT,
    CONSTRAINT fk_usuario_grupo FOREIGN KEY (grupo_acesso_id) REFERENCES admin.grupo_acessos (id)
);

CREATE TABLE IF NOT EXISTS admin.conta_usuario (
    id BIGINT PRIMARY KEY,
    status BOOLEAN DEFAULT true NOT NULL,
    conta_id BIGINT,
    usuario_id BIGINT,
    CONSTRAINT fk_conta_usuario_conta FOREIGN KEY (conta_id) REFERENCES admin.contas (id),
    CONSTRAINT fk_conta_usuario_usuario FOREIGN KEY (usuario_id) REFERENCES admin.usuarios (id)
);

CREATE TABLE IF NOT EXISTS admin.endereco (
    id BIGINT PRIMARY KEY,
    bairro VARCHAR(255),
    cep VARCHAR(255),
    cidade VARCHAR(255),
    estado VARCHAR(255),
    numero VARCHAR(255),
    pais VARCHAR(255),
    rua VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS admin.menus (
    id BIGINT PRIMARY KEY,
    admin BOOLEAN,
    icon VARCHAR(255),
    name VARCHAR(255),
    nome VARCHAR(255),
    permissoes VARCHAR(255),
    route VARCHAR(255),
    status BOOLEAN,
    type VARCHAR(255),
    menu_pai BIGINT,
    CONSTRAINT fk_menu_pai FOREIGN KEY (menu_pai) REFERENCES admin.menus (id)
);

CREATE TABLE IF NOT EXISTS admin.menus_permissao (
    id BIGINT PRIMARY KEY,
    menus_acesso_id BIGINT,
    menus BIGINT,
    menus_permissao_id BIGINT,
    CONSTRAINT fk_menus_permissao_menu FOREIGN KEY (menus) REFERENCES admin.menus (id)
);

CREATE TABLE IF NOT EXISTS admin.refresh_tokens (
    id UUID PRIMARY KEY,
    created_at TIMESTAMPTZ NOT NULL,
    expires_at TIMESTAMPTZ NOT NULL,
    usuario_id BIGINT NOT NULL,
    CONSTRAINT fk_refresh_usuario FOREIGN KEY (usuario_id) REFERENCES admin.usuarios (id)
);

-- ============================
-- Sequences + Defaults
-- ============================

-- Contas
CREATE SEQUENCE IF NOT EXISTS admin.contas_id_seq START WITH 1 INCREMENT BY 1;
ALTER TABLE admin.contas ALTER COLUMN id SET DEFAULT nextval('admin.contas_id_seq');
SELECT setval('admin.contas_id_seq', COALESCE((SELECT MAX(id) FROM admin.contas), 0));

-- Usuários
CREATE SEQUENCE IF NOT EXISTS admin.usuarios_id_seq START WITH 1 INCREMENT BY 1;
ALTER TABLE admin.usuarios ALTER COLUMN id SET DEFAULT nextval('admin.usuarios_id_seq');
SELECT setval('admin.usuarios_id_seq', COALESCE((SELECT MAX(id) FROM admin.usuarios), 0));

-- Conta_Usuario
CREATE SEQUENCE IF NOT EXISTS admin.conta_usuario_id_seq START WITH 1 INCREMENT BY 1;
ALTER TABLE admin.conta_usuario ALTER COLUMN id SET DEFAULT nextval('admin.conta_usuario_id_seq');
SELECT setval('admin.conta_usuario_id_seq', COALESCE((SELECT MAX(id) FROM admin.conta_usuario), 0));

-- Endereço
CREATE SEQUENCE IF NOT EXISTS admin.endereco_id_seq START WITH 1 INCREMENT BY 1;
ALTER TABLE admin.endereco ALTER COLUMN id SET DEFAULT nextval('admin.endereco_id_seq');
SELECT setval('admin.endereco_id_seq', COALESCE((SELECT MAX(id) FROM admin.endereco), 0));

-- Grupo Acessos
CREATE SEQUENCE IF NOT EXISTS admin.grupo_acessos_id_seq START WITH 1 INCREMENT BY 1;
ALTER TABLE admin.grupo_acessos ALTER COLUMN id SET DEFAULT nextval('admin.grupo_acessos_id_seq');
SELECT setval('admin.grupo_acessos_id_seq', COALESCE((SELECT MAX(id) FROM admin.grupo_acessos), 0));

-- Menus
CREATE SEQUENCE IF NOT EXISTS admin.menus_id_seq START WITH 1 INCREMENT BY 1;
ALTER TABLE admin.menus ALTER COLUMN id SET DEFAULT nextval('admin.menus_id_seq');
SELECT setval('admin.menus_id_seq', COALESCE((SELECT MAX(id) FROM admin.menus), 0));

-- Menus Permissão
CREATE SEQUENCE IF NOT EXISTS admin.menus_permissao_id_seq START WITH 1 INCREMENT BY 1;
ALTER TABLE admin.menus_permissao ALTER COLUMN id SET DEFAULT nextval('admin.menus_permissao_id_seq');
SELECT setval('admin.menus_permissao_id_seq', COALESCE((SELECT MAX(id) FROM admin.menus_permissao), 0));
