CREATE DATABASE IF NOT EXISTS gamevault_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE gamevault_db;
CREATE TABLE IF NOT EXISTS usuario (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 nome VARCHAR(120) NOT NULL
);
CREATE TABLE IF NOT EXISTS gamevault (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 nome VARCHAR(120) NOT NULL
);
CREATE TABLE IF NOT EXISTS item_jogo (
 id BIGINT PRIMARY KEY AUTO_INCREMENT,
 gamevault_id BIGINT NOT NULL,
 tipo ENUM('FISICO','DIGITAL') NOT NULL,
 titulo VARCHAR(180) NOT NULL,
 genero VARCHAR(80) NOT NULL,
 ano_lancamento INT NOT NULL,
 usuario_id BIGINT NULL,
 plataforma VARCHAR(80) NOT NULL,
 estado_conservacao VARCHAR(60) NULL,
 tamanho_gb DECIMAL(8,2) NULL,
 CONSTRAINT fk_item_acervo FOREIGN KEY (gamevault_id) REFERENCES gamevault(id),
 CONSTRAINT fk_item_usuario FOREIGN KEY (usuario_id) REFERENCES usuario(id) ON DELETE SET NULL,
 CONSTRAINT chk_tipo_jogo CHECK (
  (tipo='FISICO' AND estado_conservacao IS NOT NULL AND tamanho_gb IS NULL) OR
  (tipo='DIGITAL' AND tamanho_gb IS NOT NULL AND estado_conservacao IS NULL)
 ),
 INDEX idx_titulo(titulo), INDEX idx_plataforma(plataforma), INDEX idx_usuario(usuario_id)
);
INSERT INTO gamevault(nome) SELECT 'GameVault Central'
WHERE NOT EXISTS (SELECT 1 FROM gamevault WHERE nome='GameVault Central');
