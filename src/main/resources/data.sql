INSERT INTO autor (nome) VALUES ('Machado de Assis'), ('George Orwell'), ('Clarice Lispector');
INSERT INTO categoria (nome) VALUES ('Romance'), ('Ficção'), ('Literatura brasileira');
INSERT INTO usuario (nome, email) VALUES ('Lucas Martins', 'lucas@example.com'), ('Fernanda Reis', 'fernanda@example.com');
INSERT INTO livro (titulo, ano_publicacao, isbn, disponivel, autor_id, categoria_id) VALUES
    ('Dom Casmurro', 1899, '9788535910663', TRUE, 1, 1),
    ('1984', 1949, '9788535914849', FALSE, 2, 2),
    ('A Hora da Estrela', 1977, '9788532508126', TRUE, 3, 3);
INSERT INTO emprestimo (livro_id, usuario_id, data_emprestimo, data_devolucao, status) VALUES
    (2, 1, '2026-06-10', NULL, 'ATIVO');

